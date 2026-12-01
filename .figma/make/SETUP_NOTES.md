# Native Android workspace + UI preview mirror

The product is a native Android app (`app/`), built with Gradle. Figma Make
cannot execute the APK, so this workspace also contains a **browser mirror of
the app UI** used for design review.

## Preview

`.figma/make/dev` serves `.figma/make/native-preview` over HTTP:

```sh
python3 -m http.server "$PORT" --bind 0.0.0.0 --directory .figma/make/native-preview
```

The mirror is a static, dependency-free page:

- `index.html` — shell, icon sprite and 12 app screens
- `styles.css` — design tokens + components
- `app.js` — screen switching, studio theme, per-screen spec notes

Screens: splash, sign in, home, AI assistant, me, face to face, text, photo,
recordings, devices empty state, scanning, settings.

## Source of truth

`app/src/main/res` remains the source of truth. The mirror must stay in sync
with `values/colors.xml` and `values-night/colors.xml`; any layout change has to
keep existing resource IDs, view classes and includes so the precompiled
classes and `stable-ids.txt` keep working.

The mirror is a design surface, not a replacement app: it has no device,
account, audio or purchase logic.
