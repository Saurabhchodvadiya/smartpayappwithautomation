from __future__ import annotations

import re

from playwright.sync_api import Page


class RecurringPaymentsPage:
    def __init__(self, page: Page) -> None:
        self.page = page

    @property
    def hamburger_menu(self):
        return self.page.get_by_label("menu", exact=False)

    @property
    def recurring_payments_nav_link(self):
        return self.page.get_by_test_id("nav-recurring-payments")

    @property
    def bills_tab(self):
        return self.page.get_by_role("button", name="Bills")

    @property
    def subscriptions_tab(self):
        return self.page.get_by_role("button", name="Subscriptions")

    @property
    def edit_buttons(self):
        return self.page.get_by_role("button", name="Edit")

    @property
    def cancel_buttons(self):
        return self.page.get_by_role("button", name="Cancel")

    @property
    def edit_payment_dialog_box(self):
        return self.page.get_by_role("heading", name="Edit Recurring Payment")

    @property
    def amount_field(self):
        return self.page.get_by_label("Amount", exact=False)

    @property
    def save_and_continue_button(self):
        return self.page.get_by_role("button", name="Save and Continue")

    @property
    def update_payment_success_msg(self):
        return self.page.get_by_text("Recurring payment updated successfully.", exact=False)

    @property
    def cancel_payment_dialog_box(self):
        return self.page.get_by_role("heading", name="Cancel Recurring Payment")

    @property
    def confirm_cancelling_payment_button(self):
        return self.page.get_by_role("button", name="Confirm")

    @property
    def cancel_payment_success_msg(self):
        return self.page.get_by_text("Recurring payment cancelled successfully.", exact=False)

    def click_hamburger_menu(self) -> None:
        self.hamburger_menu.click()

    def click_the_recurring_payments_nav_link(self) -> None:
        self.recurring_payments_nav_link.click()

    def click_on_payment_type(self, recurring_payment_type: str) -> None:
        payment_type = recurring_payment_type.strip().lower()
        if payment_type == "bills":
            self.bills_tab.click()
        elif payment_type == "subscriptions":
            self.subscriptions_tab.click()
        else:
            raise RuntimeError(f"Unsupported recurring payment type: {recurring_payment_type}")

    def is_recurring_payments_list_empty(self) -> bool:
        empty_state = self.page.get_by_text(re.compile(r"^No (subscriptions|bills)", re.IGNORECASE))
        return empty_state.is_visible()

    def is_edit_payment_button_displayed(self) -> bool:
        return self.edit_buttons.count() > 0

    def is_cancel_payment_button_displayed(self) -> bool:
        return self.cancel_buttons.count() > 0

    def edit_a_recurring_payment(self) -> None:
        for button in self.edit_buttons.all():
            if button.is_enabled():
                button.click()
                return

    def is_edit_modal_displayed(self) -> bool:
        return self.edit_payment_dialog_box.is_visible()

    def update_field(self, field: str, value: str) -> None:
        field_name = field.strip().lower()
        if field_name == "amount":
            self.amount_field.fill(value)
            return
        raise RuntimeError(f"Unsupported field: {field}")

    def confirm_update(self) -> None:
        self.save_and_continue_button.click()

    def is_update_success_msg_displayed(self) -> bool:
        return self.update_payment_success_msg.is_visible()

    def cancel_update(self) -> None:
        self.page.get_by_role("dialog").get_by_role("button", name="Cancel").click()

    def cancel_recurring_payment(self) -> None:
        for button in self.cancel_buttons.all():
            if button.is_enabled():
                button.click()
                return

    def is_cancellation_modal_displayed(self) -> bool:
        return self.cancel_payment_dialog_box.is_visible()

    def confirm_payment_cancellation(self) -> None:
        self.page.get_by_role("dialog").get_by_role("button", name="Confirm").click()

    def is_cancellation_success_msg_displayed(self) -> bool:
        return self.cancel_payment_success_msg.is_visible()

    def is_cancelling_payment_enabled(self) -> bool:
        for button in self.cancel_buttons.all():
            if button.is_visible():
                return button.is_enabled()
        return False
