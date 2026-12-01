# Native Android workspace

This imported repository is intentionally a native Android/Gradle project. It
does not contain a web application, static site output, or an HTTP development
server.

The Make browser preview serves only a status page explaining that the
application is native Android. It does not reproduce the Android UI, provide an
APK download, or act as a web companion. Web deployment remains intentionally
skipped.

The existing Android project remains available in place for source and resource
editing:

- Android resources: `app/src/main/res`
- Manifest: `app/src/main/AndroidManifest.xml`
- Linked compiled classes/resources: `app/libs/original-classes-resources.jar`

`figma make verify-deploy-preview --skip` completed successfully.
