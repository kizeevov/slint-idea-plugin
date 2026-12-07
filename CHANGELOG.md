<!-- Keep a Changelog guide -> https://keepachangelog.com -->

# Slint-Idea-Plugin Changelog

## [Unreleased]

## [1.8.0] - 2026-12-07

### Features

- Slint-LSP binary v1.19.1
- Create a new Slint Rust project from the New Project wizard using the `slint-rust-template` structure
- Customizable Slint syntax highlighting in Settings | Editor | Color Scheme | Slint
- Support for `@deprecated`, `@shadowable` and `@testable` member attributes

## [1.7.4] - 2026-11-01

### Features

- [[Issue 120](https://github.com/kizeevov/slint-idea-plugin/issues/120)] Color picker for color literals in the gutter. The color picker can be disabled in settings

## [1.7.3] - 2026-10-30

### Fixed

- [[Issue 127](https://github.com/kizeevov/slint-idea-plugin/issues/127)] Fixed parsing `in_out` property modifier

## [1.7.2] - 2026-10-25

### Features

- Slint-LSP binary v1.18.1
- Live preview inside the IDE (experimental)
- Support for 2026.3 IDEs

### Fixed

- [[Issue 115](https://github.com/kizeevov/slint-idea-plugin/issues/115)] Fixed parsing `else if` without brackets and highlighting of `else` keyword
- [[Issue 116](https://github.com/kizeevov/slint-idea-plugin/issues/116)] Fixed parsing bare `return` without a value
- [[Issue 117](https://github.com/kizeevov/slint-idea-plugin/issues/117)] Fixed parsing callback and `changed` handlers without braces (`init => fn();`)
- [[Issue 119](https://github.com/kizeevov/slint-idea-plugin/issues/119)] Fixed parsing trailing comma in enum declarations
- [[Issue 114](https://github.com/kizeevov/slint-idea-plugin/issues/114)] Fixed starting the language server for WSL

## [1.6.1] - 2026-08-02

### Fixed

- Disabled provided by editor feature

## [1.6.0] - 2026-07-26

### Features

- Slint-LSP binary v1.17.1

### Fixed

- Fixed parsing identifiers with low line ([issue 107](https://github.com/kizeevov/slint-idea-plugin/issues/107))
- Fixed parsing condition without brackets ([issue 107](https://github.com/kizeevov/slint-idea-plugin/issues/107))
- Update to IntelliJ Platform Gradle Plugin (2.x)

## [1.5.1] - 2026-05-08

### Fixed

- Parser no longer reports false-positive errors for chained postfix operations like `arr[i].field`, `f().field`, or `obj.method().result` in property default initializers and callback bodies. The grammar now models member access, function calls, and index access as composable postfix operations on a single `PostfixExpression` node, matching the upstream Slint compiler.

## [1.5.0] - 2026-04-22

### Features

- Slint-LSP binary v1.16.0 (adds recognition of `@keys(...)` macro, `@markdown(...)` macro, `KeyBinding` element, `keys` type, `StyledText`, `ScaleRotateGestureHandler`, and other Slint 1.16 language additions)

## [1.4.9] - 2026-03-27

### Fixed

- Fixed re-export types from other module ([issue 96](https://github.com/kizeevov/slint-idea-plugin/issues/96))
- Slint-LSP binary v1.15.1

## [1.4.8] - 2026-02-08

### Features

- Slint-LSP binary v1.15.0

### Fixed

- Fixed callback with `changed` keyword ([issue 95](https://github.com/kizeevov/slint-idea-plugin/issues/95))

## [1.4.7] - 2026-01-01

### Fixed

- Fixed syntax callback without brackets ([issue 91](https://github.com/kizeevov/slint-idea-plugin/issues/91))

## [1.4.6] - 2025-10-26

### Features

- Slint-LSP binary v1.14.1

## [1.4.5] - 2025-07-01

### Features

- Slint-LSP binary v1.12.1

## [1.4.4] - 2025-04-06

### Fixed

- Fixed syntax callback with parameters ([issue 82](https://github.com/kizeevov/slint-idea-plugin/issues/82))

## [1.4.3] - 2025-02-28

### Features

- Property Change Callbacks
- Named Arguments in Callbacks
- Slint-LSP binary v1.10.0

### Fixed

- Fixed again `gradient-steps()` array syntax ([issue 65](https://github.com/kizeevov/slint-idea-plugin/issues/65))

## [1.4.2] - 2025-02-22

### Fixed

- Fixed auto suggest of property ([issue 72](https://github.com/kizeevov/slint-idea-plugin/issues/72))

## [1.4.1] - 2025-01-18

### Features

- Slint-LSP binary v1.9.2

## [1.4.0] - 2024-12-29

### Features

- Slint-LSP binary v1.9.1

### Fixed

- Fixed `@tr` syntax ([issue 65](https://github.com/kizeevov/slint-idea-plugin/issues/65))
- Fixed `gradient-steps()` array syntax ([issue 65](https://github.com/kizeevov/slint-idea-plugin/issues/65))

## [1.3.0] - 2024-11-22

### Features

- Slint-LSP binary v1.8.0

### Fixed

- Fixed `ActionUpdateThread.OLD_EDT` error ([issue 61](https://github.com/kizeevov/slint-idea-plugin/issues/61))
- Fixed `@tr` syntax ([issue 65](https://github.com/kizeevov/slint-idea-plugin/issues/65))

## [1.2.0] - 2024-07-30

### Features

- Embedded preview by editor from the vscode plugin (experimental and only preview is supported)
- Slint-LSP binary v1.7.1

## [1.1.0] - 2024-06-01

### Features

- Support for IDEA 2024
- Syntax highlighting support in IDEA Community Edition and Android Studio (2024 and above)
- Slint-LSP binary v1.6.0

## [1.0.2] - 2024-03-23

### Fixed

- Fixed ternary expressions again
- Fixed starting of lsp-server

## [1.0.1] - 2024-03-20

### Attention

- The current version is not compatible with previous plugin settings!

### Added

- Binary executable files of lsp-server are embedded
- Automatic restart of the LSP-server if it crashed or shutdown
- New action for manually restarting the LSP-server
- Widget for indicating the LSP-server current status
- Pick elements with your mouse by enabling the "Design Mode"
- Drag and Drop on Live-Preview
- Document formatting support

### Fixed

- Fixed ternary expressions

## [0.3.1] - 2023-12-16

### Added

- Added an action to create a new empty file
- Added folding imports
- Added a handler for brackets and buckets
- Added property autocomplete
- Support relative-font-size (rem)
- Added settings for import paths
- Added lsp-server settings
- Restarting the lsp-server after changing the settings

### Fixed

- Fixed linear marker preview
- Fixed line marker performance warning

## [0.2.7] - 2023-11-15

### Fixed

- export error; 
- repetition error; 
- conditional element error; 
- model declaration error;

## [0.2.6] - 2023-11-13

### Fixed

- color error for hex colors with alpha channel;
- state declaration error;
- export error;
- error declaring global singletons;
- property binding error;
- element declaration error;
- error declaring an animation block;
- image declaration error;
- gradient declaration error;

### Added

- added highlighting of numeric values with units;

[Unreleased]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.8.0...HEAD
[1.8.0]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.7.4...v1.8.0
[1.7.4]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.7.3...v1.7.4
[1.7.3]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.7.2...v1.7.3
[1.7.2]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.6.1...v1.7.2
[1.7.0]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.6.1...v1.7.0
[1.6.1]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.6.0...v1.6.1
[1.6.0]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.5.1...v1.6.0
[1.5.1]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.5.0...v1.5.1
[1.5.0]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.4.9...v1.5.0
[1.4.9]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.4.8...v1.4.9
[1.4.8]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.4.7...v1.4.8
[1.4.7]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.4.6...v1.4.7
[1.4.6]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.4.5...v1.4.6
[1.4.5]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.4.4...v1.4.5
[1.4.4]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.4.3...v1.4.4
[1.4.3]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.4.2...v1.4.3
[1.4.2]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.4.1...v1.4.2
[1.4.1]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.4.0...v1.4.1
[1.4.0]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.3.0...v1.4.0
[1.3.0]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.2.0...v1.3.0
[1.2.0]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.1.0...v1.2.0
[1.1.0]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.0.2...v1.1.0
[1.0.2]: https://github.com/kizeevov/slint-idea-plugin/compare/v1.0.1...v1.0.2
[1.0.1]: https://github.com/kizeevov/slint-idea-plugin/compare/v0.3.1...v1.0.1
[0.3.1]: https://github.com/kizeevov/slint-idea-plugin/compare/v0.2.7...v0.3.1
[0.2.7]: https://github.com/kizeevov/slint-idea-plugin/compare/v0.2.6...v0.2.7
[0.2.6]: https://github.com/kizeevov/slint-idea-plugin/commits/v0.2.6
