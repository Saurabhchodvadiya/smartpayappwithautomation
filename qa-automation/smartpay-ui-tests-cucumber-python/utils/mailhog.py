from __future__ import annotations

import re
import time
from typing import Any

import requests


MAILHOG_API_URL = "http://localhost:8025/api/v2/search"
MAILHOG_CLEAR_URL = "http://localhost:8025/api/v1/messages"


def clear_mailhog_inbox() -> None:
    response = requests.delete(MAILHOG_CLEAR_URL, timeout=10)
    if not response.ok:
        raise RuntimeError(f"Failed to clear MailHog inbox: {response.status_code} {response.text}")


def get_latest_otp_from_email(recipient_email: str) -> str:
    last_error = None
    for attempt in range(15):
        try:
            response = requests.get(
                MAILHOG_API_URL,
                params={"kind": "to", "query": recipient_email},
                timeout=10,
            )
            if not response.ok:
                raise RuntimeError(f"Failed to query MailHog for {recipient_email}: {response.status_code} {response.text}")

            payload: dict[str, Any] = response.json()
            items = payload.get("items", [])
            if not items:
                raise RuntimeError(f"No emails found in MailHog for: {recipient_email}")

            email_body = items[0].get("Content", {}).get("Body")
            if not email_body:
                raise RuntimeError(f"MailHog returned an empty body for: {recipient_email}")

            match = re.search(r"\b\d{7}\b", email_body)
            if not match:
                raise RuntimeError("OTP code was not found in the email body text.")

            return match.group(0)
        except RuntimeError as exc:
            last_error = str(exc)
            if attempt < 14:
                time.sleep(1)
                continue
            raise RuntimeError(last_error)

    raise RuntimeError(last_error or f"Could not read OTP for {recipient_email}")
