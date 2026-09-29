from __future__ import annotations

from playwright.sync_api import sync_playwright

from utils.config import load_config
from utils.mailhog import clear_mailhog_inbox
from utils.ui_element_utils import dismiss_ui_element

CONFIG = load_config()


def before_all(context):
    context.config = CONFIG
    context.playwright = sync_playwright().start()
    browser_type = {
        "chrome": context.playwright.chromium,
        "chromium": context.playwright.chromium,
        "firefox": context.playwright.firefox,
        "webkit": context.playwright.webkit,
        "safari": context.playwright.webkit,
    }.get(CONFIG.browser.strip().lower())
    if browser_type is None:
        raise RuntimeError(f"Unsupported browser: {CONFIG.browser}")

    context.browser = browser_type.launch(headless=CONFIG.headless, args=["--window-size=1920,1080"])


def before_scenario(context, scenario):
    context.page = context.browser.new_page(viewport={"width": 1920, "height": 1080})
    context.page.goto(CONFIG.base_url, wait_until="domcontentloaded")
    context.page.evaluate("() => { localStorage.clear(); sessionStorage.clear(); }")
    context.page.reload(wait_until="networkidle")
    dismiss_ui_element(context.page)
    clear_mailhog_inbox()


def after_scenario(context, scenario):
    if hasattr(context, "page"):
        context.page.close()


def after_all(context):
    if hasattr(context, "browser"):
        context.browser.close()
    if hasattr(context, "playwright"):
        context.playwright.stop()
