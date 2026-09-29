import argparse
import html
import json
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent


def build_default_reports() -> list[str]:
    reports_dir = ROOT / "reports"
    reports_dir.mkdir(exist_ok=True)

    return [
        "-f", "pretty", "-o", str(ROOT / "pretty.output"),
        "-f", "json.pretty", "-o", str(ROOT / "report.json"),
        "--junit", "--junit-directory", str(reports_dir),
    ]


def parse_feature_summary(report_path: Path) -> dict[str, int]:
    counts = {"passed": 0, "failed": 0, "skipped": 0, "undefined": 0, "total": 0}

    try:
        payload = json.loads(report_path.read_text(encoding="utf-8"))
    except (OSError, ValueError):
        return counts

    if not isinstance(payload, list):
        return counts

    for feature in payload:
        for element in feature.get("elements", []):
            if element.get("type") not in {"scenario", "scenario_outline"}:
                continue
            counts["total"] += 1
            status = str(element.get("status") or "unknown").lower()
            if status == "passed":
                counts["passed"] += 1
            elif status == "failed":
                counts["failed"] += 1
            elif status in {"skipped", "pending", "undefined"}:
                counts["skipped"] += 1
                if status == "undefined":
                    counts["undefined"] += 1
            else:
                counts["skipped"] += 1

    return counts


def generate_html_report(report_path: Path, html_path: Path) -> None:
    try:
        payload = json.loads(report_path.read_text(encoding="utf-8"))
    except (OSError, ValueError):
        payload = []

    features = payload if isinstance(payload, list) else []
    summary = parse_feature_summary(report_path)

    rows = []
    for feature in features:
        feature_name = feature.get("name") or feature.get("keyword") or "Unknown feature"
        for element in feature.get("elements", []):
            element_type = element.get("type")
            if element_type not in {"scenario", "scenario_outline"}:
                continue
            scenario_name = element.get("name") or "Unnamed scenario"
            status = str(element.get("status") or "unknown").lower()
            location = element.get("location") or feature.get("location") or "unknown"
            details = []
            for step in element.get("steps", []):
                step_name = step.get("name") or "Unnamed step"
                step_status = str(step.get("result", {}).get("status") or "unknown").lower()
                message = step.get("result", {}).get("error_message") or []
                error_text = "<br>".join(html.escape(str(part)) for part in message)
                details.append(
                    f"<tr><td>{html.escape(step.get('keyword',''))}</td><td>{html.escape(step_name)}</td><td>{step_status}</td><td>{error_text}</td></tr>"
                )
            rows.append(
                "<tr>"
                f"<td>{html.escape(feature_name)}</td>"
                f"<td>{html.escape(scenario_name)}</td>"
                f"<td class='status {status}'>{status}</td>"
                f"<td>{html.escape(location)}</td>"
                f"<td><table class='subtable'><tbody>{''.join(details) or '<tr><td colspan=\'4\'>No step details</td></tr>'}</tbody></table></td>"
                "</tr>"
            )

    html_doc = f"""<!DOCTYPE html>
<html lang=\"en\">
<head>
  <meta charset=\"utf-8\" />
  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\" />
  <title>SmartPay Behave Test Report</title>
  <style>
    body {{ font-family: Arial, sans-serif; margin: 24px; background: #f3f5f8; color: #1f2937; }}
    h1 {{ margin-bottom: 12px; }}
    .summary {{ display: flex; gap: 16px; flex-wrap: wrap; margin: 20px 0; }}
    .card {{ background: white; border: 1px solid #dfe5ee; border-radius: 8px; padding: 12px 18px; min-width: 120px; box-shadow: 0 1px 2px rgba(0,0,0,0.03); }}
    .card strong {{ font-size: 1.6em; display: block; margin-top: 6px; }}
    table {{ border-collapse: collapse; width: 100%; background: white; border: 1px solid #dfe5ee; }}
    th, td {{ border: 1px solid #dfe5ee; padding: 10px; text-align: left; vertical-align: top; }}
    th {{ background: #eef3f9; }}
    .status {{ text-transform: uppercase; font-weight: bold; }}
    .status.passed {{ color: #166534; }}
    .status.failed {{ color: #991b1b; }}
    .status.skipped {{ color: #92400e; }}
    .status.undefined {{ color: #4b5563; }}
    .subtable {{ width: 100%; border: none; }}
    .subtable td, .subtable th {{ border: none; border-bottom: 1px solid #eef2f7; padding: 8px; }}
  </style>
</head>
<body>
  <h1>SmartPay Behave Test Report</h1>
  <div class=\"summary\">
    <div class=\"card\">Total Scenarios<strong>{summary['total']}</strong></div>
    <div class=\"card\">Passed<strong>{summary['passed']}</strong></div>
    <div class=\"card\">Failed<strong>{summary['failed']}</strong></div>
    <div class=\"card\">Skipped<strong>{summary['skipped']}</strong></div>
  </div>
  <table>
    <thead>
      <tr>
        <th>Feature</th>
        <th>Scenario</th>
        <th>Status</th>
        <th>Location</th>
        <th>Steps</th>
      </tr>
    </thead>
    <tbody>
      {''.join(rows) if rows else '<tr><td colspan="5">No scenario data available.</td></tr>'}
    </tbody>
  </table>
</body>
</html>
"""
    html_path.write_text(html_doc, encoding="utf-8")


def main() -> None:
    parser = argparse.ArgumentParser(description="Run the SmartPay Behave test suite")
    parser.add_argument("feature", nargs="?", help="Optional feature file or folder to run")
    parser.add_argument("--format", help="Single Behave formatter override (for example: pretty or json.pretty)")
    parser.add_argument("--out", help="Single output file override for --format")
    parser.add_argument("--tags", help="Behave tag expression to filter scenarios")
    parser.add_argument("--dry-run", action="store_true", help="Print the command without executing it")
    args = parser.parse_args()

    cmd = [sys.executable, "-m", "behave"]

    if args.feature:
        cmd.append(args.feature)
    if args.tags:
        cmd.extend(["-t", args.tags])

    if args.format or args.out:
        if not args.format or not args.out:
            parser.error("--format and --out must be used together")
        cmd.extend(["-f", args.format, "-o", args.out])
    else:
        cmd.extend(build_default_reports())

    print("Running:", " ".join(cmd))

    if args.dry_run:
        raise SystemExit(0)

    exit_code = subprocess.run(cmd, cwd=str(ROOT)).returncode

    report_json = ROOT / "report.json"
    if report_json.exists():
        generate_html_report(report_json, ROOT / "report.html")
        print(f"HTML report written to: {ROOT / 'report.html'}")

    raise SystemExit(exit_code)


if __name__ == "__main__":
    main()
