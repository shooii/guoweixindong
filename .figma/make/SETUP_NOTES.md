# Native Android workspace + UI preview mirror

The product is a native Android app (`app/`), built with Gradle. Figma Make
cannot execute the APK, so this workspace also contains a **browser mirror of
the app UI** used for design review.

## Preview

`.figma/make/dev` serves `.figma/make/native-preview` over HTTP:

```sh
python3 -m http.server "$PORT" --bind 0.0.0.0 --directory .figma/make/native-preview
```

The mirror is a dependency-free, interactive prototype:

- `index.html` — studio shell and the complete SVG icon sprite
- `screens.js` — 65 product screens covering every app-owned Activity and the main Fragment flows
- `styles.css` — design tokens, phone layout, product components, bottom sheets and motion
- `app.js` — grouped directory, search, hash routing, back history, language sheets, translation/download/recording states and toasts

Coverage includes onboarding, the four main tabs, every translation mode,
devices and pairing, touch/EQ settings, recordings and find-my-earbuds, the AI
assistant and meeting flow, settings/profile/messages, FAQ/support/warranty,
server diagnostics, speech models and legal pages. The studio directory can
filter all screens and the phone preview supports click-through flows,
language selection, translation, download progress and left/right browsing.

## Source of truth

`app/src/main/res` remains the source of truth. The mirror must stay in sync
with `values/colors.xml` and `values-night/colors.xml`; any layout change has to
keep existing resource IDs, view classes and includes so the precompiled
classes and `stable-ids.txt` keep working.

The mirror is a design surface, not a replacement app: it has no device,
account, audio or purchase logic.
