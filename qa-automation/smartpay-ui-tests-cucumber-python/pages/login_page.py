from __future__ import annotations

from playwright.sync_api import Page


class LoginPage:
    def __init__(self, page: Page) -> None:
        self.page = page

    @property
    def email_field(self):
        return self.page.get_by_label("email address", exact=False)

    @property
    def password_field(self):
        return self.page.locator('input[aria-label="password"]')

    @property
    def submit_button(self):
        return self.page.get_by_role("button", name="Sign In")

    @property
    def login_error_msg(self):
        return self.page.get_by_text("Incorrect email or password", exact=False)

    def enter_email(self, email: str) -> None:
        self.email_field.fill(email)

    def enter_password(self, password: str) -> None:
        self.password_field.fill(password)

    def click_login(self) -> None:
        self.submit_button.click()

    def is_login_error_msg_displayed(self) -> bool:
        try:
            self.login_error_msg.wait_for(state="visible", timeout=10000)
            return self.login_error_msg.is_visible()
        except Exception:
            return False
