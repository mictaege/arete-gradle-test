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

## Project semantics

arete-gradle-test is the end-to-end test project of arete-gradle itself. It shows the usage of arete by a
travel agency example. The travel agency example comes in two versions: one in Java and one in Kotlin.
Both examples are semantically equivalent but are different in it's implementation. Because we have
two different modules for the examples, there are also two different markdown specs in `docs/specs`, one
for the Java and one for the Kotlin module which are semantically equivalent.
