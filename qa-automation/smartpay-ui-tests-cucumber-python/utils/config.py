from __future__ import annotations

from dataclasses import dataclass
from pathlib import Path
import os


@dataclass(frozen=True)
class TestConfig:
    browser: str
    base_url: str
    headless: bool


def _parse_properties_file(path: Path) -> dict[str, str]:
    values: dict[str, str] = {}
    if not path.exists():
        return values

    for raw_line in path.read_text(encoding="utf-8").splitlines():
        line = raw_line.strip()
        if not line or line.startswith("#") or "=" not in line:
            continue
        key, value = line.split("=", 1)
        values[key.strip()] = value.strip()
    return values


def load_config() -> TestConfig:
    root = Path(__file__).resolve().parents[1]
    values = _parse_properties_file(root / "config" / "config.properties")

    browser = os.getenv("SMARTPAY_BROWSER", values.get("browser", "Chrome"))
    base_url = os.getenv("SMARTPAY_BASE_URL", values.get("baseUrl", "http://localhost:5173/login"))
    headless_value = os.getenv("SMARTPAY_HEADLESS", values.get("headless", "true"))

    return TestConfig(
        browser=browser,
        base_url=base_url,
        headless=headless_value.strip().lower() in {"1", "true", "yes", "on"},
    )
