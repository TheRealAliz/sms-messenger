# Changelog

All notable changes to this project are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/) and the project uses
[Semantic Versioning](https://semver.org/).

## [0.9.1] - 2026-12-29

### Added

- Per-conversation sending SIM: an incoming message switches that chat's
  default sending SIM to the SIM that received it.
- Search button in the chat header with a chat-scoped search page.
- Save-to-gallery button on the enlarged contact profile photo.
- Search fields on the search page now open with the keyboard focused.

### Changed

- The call button places the call immediately (after granting the call
  permission) instead of only opening the dialer.
- One-time codes are only detected after an explicit `code` / `کد` / `رمز` /
  `otp` keyword and must be whole 4-6 digit tokens; dates are ignored.
- Bare website links such as `digikala.ir` are detected, clickable and get
  link previews.
- The profile photo zoom animation starts at the avatar's real position.
- The notification "Copy code" action is always placed on the left.

## [0.9.0] - 2026-11-27

First public release.

### Added

- SMS sending and receiving with the Android default-SMS role.
- Multipart messages, delivery reports, and dual-SIM support.
- One-time code detection with copy action and optional auto-copy.
- Quick replies, pinned and archived conversations, blocked and spam lists.
- Starred messages, search history, contact names and photos.
- Per-conversation locks and an optional app lock with biometrics and a PIN.
- Notification privacy controls and inline reply.
- Trash with configurable automatic cleanup.
- Material 3 UI, light and dark themes, accent colour, adjustable text size and
  bubble corners.
- English and Persian UI with RTL support and Jalali or Gregorian dates.
- Link and USSD detection with link previews.
- Apache License 2.0 and third-party notices.
- Project documentation, contribution guides, issue and pull request templates.
- GitHub Actions workflow for tests, lint, and debug builds.
- Unit tests for one-time code detection, link extraction, and phone grouping.

### Known limitations

- MMS and RCS are not implemented.
- Group messaging is not supported.
- Delivery reports depend on carrier support.
- Link previews need an internet connection.
- Messages received before the app became the default SMS app may require a
  manual refresh.
