from __future__ import annotations

from playwright.sync_api import Page


class DashboardPage:
    def __init__(self, page: Page) -> None:
        self.page = page

    @property
    def dashboard_welcome_msg(self):
        return self.page.get_by_text("Welcome", exact=False)

    def is_dashboard_welcome_msg_displayed(self) -> bool:
        try:
            self.dashboard_welcome_msg.wait_for(state="visible", timeout=15000)
            return self.dashboard_welcome_msg.is_visible()
        except Exception:
            return False
