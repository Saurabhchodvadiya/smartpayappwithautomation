from __future__ import annotations

from playwright.sync_api import Page


COOKIE_SELECTORS = [
    "#onetrust-accept-btn-handler",
    ".onetrust-close-btn-handler",
    "#CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll",
    "#CybotCookiebotDialogBodyButtonAccept",
    ".osano-cm-accept-all",
    "button[id*='accept-all']",
    "button[id*='acceptAll']",
    "button[class*='accept-all']",
    "button[class*='acceptAll']",
    "button[aria-label*='accept' i]",
    "button[aria-label*='allow' i]",
]

COOKIE_TEXTS = [
    "accept all cookies",
    "accept all",
    "allow all cookies",
    "allow all",
    "accept",
    "i agree",
    "got it",
    "ok",
]


def _click_if_visible(locator) -> bool:
    try:
        if locator.count() and locator.first.is_visible():
            locator.first.click(timeout=1000)
            return True
    except Exception:
        return False
    return False


def dismiss_ui_element(page: Page) -> None:
    if _try_dismiss(page):
        return

    for frame in page.frames:
        if frame == page.main_frame:
            continue
        if _try_dismiss(frame):
            return


def _try_dismiss(container) -> bool:
    for selector in COOKIE_SELECTORS:
        if _click_if_visible(container.locator(selector)):
            return True

    for text in COOKIE_TEXTS:
        if _click_if_visible(container.get_by_role("button", name=text)):
            return True

    return False
