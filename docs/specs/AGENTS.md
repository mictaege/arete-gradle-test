# Specification Documentation

This directory contains the living Markdown documentation generated from the arete specs.

- One Markdown file per `@Spec` class, grouped in a one-level subfolder per module.
- Each spec file starts with a `---`-delimited YAML front-matter block with the keys
  `id`, `module`, `package`, `class`, `tags`, `refs` and `seeAlso`.
- `specs.json` is the machine-readable manifest listing every generated spec file with
  its metadata and path.
- `index.md` links all spec files grouped by module, package and class.

## What this documentation is — and is not

The living Markdown documentation is a summary of the acceptance tests that prove the
expected behavior of the system under test. It may explain the core concepts and
requirements of the system, but it does not go into implementation details. It can
differ from the actual implementation when behavioral changes were not kept in sync, so
treat it as an entry point and context provider — not as the single source of truth.

