from __future__ import annotations

from playwright.sync_api import Page

from utils.mailhog import get_latest_otp_from_email


class OtpVerificationPage:
    def __init__(self, page: Page) -> None:
        self.page = page

    @property
    def otp_field(self):
        return self.page.get_by_label("7-digit verification code", exact=False)

    @property
    def verify_code_button(self):
        return self.page.get_by_role("button", name="Verify Code")

    def enter_otp(self, email: str) -> None:
        otp_code = get_latest_otp_from_email(email)
        self.otp_field.wait_for(state="visible", timeout=15000)
        self.otp_field.fill(otp_code)

    def click_verify_code(self) -> None:
        self.verify_code_button.wait_for(state="visible", timeout=15000)
        self.verify_code_button.click()
