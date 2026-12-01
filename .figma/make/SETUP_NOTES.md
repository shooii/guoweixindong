# Native Android workspace

This imported repository is intentionally a native Android/Gradle project. It
does not contain a web application, static site output, or an HTTP development
server.

Browser preview and web deployment setup were intentionally skipped. No
`.figma/make/dev`, `.figma/make/deploy`, or `.figma/make/deploy-preview` script
was generated because those scripts would misrepresent the Android application
as a web project.

The existing Android project remains available in place for source and resource
editing:

- Android resources: `app/src/main/res`
- Manifest: `app/src/main/AndroidManifest.xml`
- Linked compiled classes/resources: `app/libs/original-classes-resources.jar`

`figma make verify-deploy-preview --skip` completed successfully. The general
`figma make verify-bootstrap` contract cannot pass for this workspace without
an HTTP server, so its preflight intentionally reports the missing
`.figma/make/install` and `.figma/make/dev` scripts.
