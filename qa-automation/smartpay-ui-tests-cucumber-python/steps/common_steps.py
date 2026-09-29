from __future__ import annotations

from behave import given, then, when

from pages.dashboard_page import DashboardPage
from pages.login_page import LoginPage
from pages.otp_verification_page import OtpVerificationPage
from pages.recurring_payments_page import RecurringPaymentsPage


@given("the user opens the SmartPay login page")
def step_user_opens_login_page(context):
    context.page.goto(context.config.base_url, wait_until="domcontentloaded")


@given("the user logs in with valid credentials")
def step_user_logs_in_with_valid_credentials(context):
    login_page = LoginPage(context.page)
    login_page.enter_email("test@example.com")
    login_page.enter_password("Test@1234")
    login_page.click_login()

    otp_page = OtpVerificationPage(context.page)
    otp_page.enter_otp("test@example.com")
    otp_page.click_verify_code()


@when('the user enters a valid "{email}" and "{password}"')
def step_valid_login(context, email, password):
    login_page = LoginPage(context.page)
    login_page.enter_email(email)
    login_page.enter_password(password)


@when('the user enters an invalid "{email}" or "{password}"')
def step_invalid_login(context, email, password):
    login_page = LoginPage(context.page)
    login_page.enter_email(email)
    login_page.enter_password(password)


@when("the user clicks the login button")
def step_click_login(context):
    LoginPage(context.page).click_login()


@when('the user verifies login attempt with otp for "{email}"')
def step_verify_otp(context, email):
    OtpVerificationPage(context.page).enter_otp(email)


@when("the user clicks the verify code button")
def step_click_verify_otp(context):
    OtpVerificationPage(context.page).click_verify_code()


@then("an error message should be displayed")
def step_error_displayed(context):
    assert LoginPage(context.page).is_login_error_msg_displayed()


@then("the user should remain on the login page")
def step_login_page_remains(context):
    assert context.page.url == "http://localhost:5173/login"


@then("a welcome message should be displayed")
def step_welcome_displayed(context):
    assert DashboardPage(context.page).is_dashboard_welcome_msg_displayed()


@given("a welcome message should be displayed")
def step_welcome_displayed_given(context):
    assert DashboardPage(context.page).is_dashboard_welcome_msg_displayed()


@then("the user should be redirected to the dashboard")
def step_redirected_to_dashboard(context):
    assert context.page.url == "http://localhost:5173/home"


@given("the user should be redirected to the dashboard")
def step_redirected_to_dashboard_given(context):
    assert context.page.url == "http://localhost:5173/home"


@given("the user clicks the hamburger menu")
def step_click_hamburger_menu(context):
    RecurringPaymentsPage(context.page).click_hamburger_menu()


@given("the user clicks the recurring payments nav link")
def step_click_recurring_payments_nav_link(context):
    RecurringPaymentsPage(context.page).click_the_recurring_payments_nav_link()


@when('the user clicks on the "{recurring_payment_type}" tab')
def step_click_payment_type(context, recurring_payment_type):
    RecurringPaymentsPage(context.page).click_on_payment_type(recurring_payment_type)


@then("the user sees recurring payments")
def step_user_sees_recurring_payments(context):
    assert not RecurringPaymentsPage(context.page).is_recurring_payments_list_empty()


@then("the user should have the option to edit a recurring payment")
def step_edit_option_visible(context):
    assert RecurringPaymentsPage(context.page).is_edit_payment_button_displayed()


@given("the user should have the option to edit a recurring payment")
def step_edit_option_visible_given(context):
    assert RecurringPaymentsPage(context.page).is_edit_payment_button_displayed()


@then("the user has the option to cancel a recurring payment")
def step_cancel_option_visible(context):
    assert RecurringPaymentsPage(context.page).is_cancel_payment_button_displayed()
    assert RecurringPaymentsPage(context.page).is_cancelling_payment_enabled()


@given("the user has the option to cancel a recurring payment")
def step_cancel_option_visible_given(context):
    assert RecurringPaymentsPage(context.page).is_cancel_payment_button_displayed()
    assert RecurringPaymentsPage(context.page).is_cancelling_payment_enabled()


@when("the user edits a recurring payment")
def step_edit_payment(context):
    RecurringPaymentsPage(context.page).edit_a_recurring_payment()


@when("the edit pop-up appears")
def step_edit_popup_visible(context):
    assert RecurringPaymentsPage(context.page).is_edit_modal_displayed()


@when('the user modifies the "{criteria}" to "{value}"')
def step_modify_criteria(context, criteria, value):
    RecurringPaymentsPage(context.page).update_field(criteria, value)


@when("the user selects Save and Continue")
def step_select_save_continue(context):
    RecurringPaymentsPage(context.page).confirm_update()


@when("And the user selects Save and Continue")
def step_select_save_continue_and(context):
    RecurringPaymentsPage(context.page).confirm_update()


@then("a success message is displayed")
def step_success_message_displayed(context):
    assert RecurringPaymentsPage(context.page).is_update_success_msg_displayed()


@given("a success message is displayed")
def step_success_message_displayed_given(context):
    assert RecurringPaymentsPage(context.page).is_update_success_msg_displayed()


@when("the user selects Cancel in the edit dialog")
def step_cancel_edit_dialog(context):
    RecurringPaymentsPage(context.page).cancel_update()


@when("And the user selects Cancel in the edit dialog")
def step_cancel_edit_dialog_and(context):
    RecurringPaymentsPage(context.page).cancel_update()


@then("no updates are saved")
def step_no_updates_saved(context):
    assert not RecurringPaymentsPage(context.page).is_update_success_msg_displayed()


@given("no updates are saved")
def step_no_updates_saved_given(context):
    assert not RecurringPaymentsPage(context.page).is_update_success_msg_displayed()


@when("the user selects to cancel an active recurring payment")
def step_select_cancel_active(context):
    RecurringPaymentsPage(context.page).cancel_recurring_payment()


@when("a cancellation prompt appears to confirm")
def step_cancellation_prompt_visible(context):
    assert RecurringPaymentsPage(context.page).is_cancellation_modal_displayed()


@when("the user selects Confirm")
def step_select_confirm(context):
    RecurringPaymentsPage(context.page).confirm_payment_cancellation()


@when("And the user selects Confirm")
def step_select_confirm_and(context):
    RecurringPaymentsPage(context.page).confirm_payment_cancellation()


@then("a success message will be displayed")
def step_cancellation_success_displayed(context):
    assert RecurringPaymentsPage(context.page).is_cancellation_success_msg_displayed()


@given("a success message will be displayed")
def step_cancellation_success_displayed_given(context):
    assert RecurringPaymentsPage(context.page).is_cancellation_success_msg_displayed()


@when("the user selects to cancel a recurring payment with status Cancelled")
def step_select_cancel_cancelled(context):
    RecurringPaymentsPage(context.page).cancel_recurring_payment()


@when("And the user selects to cancel a recurring payment with status Cancelled")
def step_select_cancel_cancelled_and(context):
    RecurringPaymentsPage(context.page).cancel_recurring_payment()


@then("no cancellation modal appears")
def step_no_cancellation_modal(context):
    assert not RecurringPaymentsPage(context.page).is_cancellation_modal_displayed()


@given("no cancellation modal appears")
def step_no_cancellation_modal_given(context):
    assert not RecurringPaymentsPage(context.page).is_cancellation_modal_displayed()
