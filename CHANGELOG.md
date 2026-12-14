# Changelog

## 2026.12

- Regenerated Markdown specs via generateMarkdownDocs; markdownDocs DSL flag removed

## 2026.11

- Regenerate living Markdown specs with full ref labels, anchors, TOC, tags/see-also, front matter and `specs.json`
- markdown-docs: never overwrite an existing `AGENTS.md`

## 2026.10

- Fix cross-family dependency versions: reference shared version via project.version instead of hardcoded literals (2026.9 POMs pointed at 2026.8)

# Changelog

## 2026.9

- Add kotlin-specs module with travel_agency_ktx Kotlin DSL reference specs
- Migrate kotlin-specs from screenshots() DSL to registerExtension(ScreenshotExtension(...))
- Exercise Kotlin DSL lifecycle hooks in ComplaintMediationSpec
- Demo StepContext.attach and narrative attachments in BookingProcessSpec
- Add @GithubRef composed annotation and use {0} placeholder in its url pattern
- Enable markdownDocs in java-specs and kotlin-specs
- Align travel_agency demo refs with Ref#project (Java and Kotlin)
- Fix argument indices in ManageShoppingCartSpec table test
