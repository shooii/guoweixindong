(() => {
  const icon = (name, className = "") =>
    `<svg${className ? ` class="${className}"` : ""} aria-hidden="true"><use href="#i-${name}"></use></svg>`;

  const topbar = (title, options = {}) => {
    const { back = "home", right = "help", rightAction = "help", dark = false } = options;
    return `<div class="topbar${dark ? " dark" : ""}">
      <button class="icon-btn" data-nav="${back}" aria-label="Back">${icon("back")}</button>
      <p class="title">${title}</p>
      <button class="icon-btn" data-action="${rightAction}" aria-label="More">${icon(right)}</button>
    </div>`;
  };

  const tabbar = (active) => `<nav class="tabbar">
    <button class="tab ${active === "home" ? "active" : ""}" data-nav="home">${icon("home")}<span>Home</span></button>
    <button class="tab ${active === "ai" ? "active" : ""}" data-nav="ai">${icon("ai")}<span>AI</span></button>
    <button class="tab ${active === "sleep" ? "active" : ""}" data-nav="sleep">${icon("sleep")}<span>Sleep Aid</span></button>
    <button class="tab ${active === "personal" ? "active" : ""}" data-nav="personal">${icon("user")}<span>Me</span></button>
  </nav>`;

  const page = (html, options = {}) =>
    `<div class="app-scroll ${options.className || ""}">${html}</div>${options.footer || ""}`;

  const section = (label, action = "") => `<div class="section-head">
    <span class="label">${label}</span>
    ${action ? `<button class="more" data-nav="${action}">More ${icon("chev")}</button>` : ""}
  </div>`;

  const card = (html, className = "") => `<div class="card pad ${className}">${html}</div>`;

  const row = (glyph, title, sub, go, badge = "") => `<button class="tap-row" ${go ? `data-nav="${go}"` : 'data-toast="Available in the connected app"'}>
    <span class="glyph">${icon(glyph)}</span>
    <span class="body"><span class="t">${title}</span><span class="s">${sub}</span></span>
    ${badge ? `<span class="badge">${badge}</span>` : `<span class="chev">${icon("chev")}</span>`}
  </button>`;

  const plainRow = (glyph, title, sub, right = "chev", action = "") => `<button class="tap-row" ${action ? `data-action="${action}"` : 'data-toast="Saved"'} >
    <span class="glyph">${icon(glyph)}</span>
    <span class="body"><span class="t">${title}</span><span class="s">${sub}</span></span>
    ${right === "toggle" ? `<span class="toggle" data-toggle="true" role="switch" aria-checked="true"><i></i></span>` : `<span class="chev">${icon(right)}</span>`}
  </button>`;

  const tag = (text, tone = "") => `<span class="tag ${tone}">${text}</span>`;

  const pill = (text, active = false, action = "") =>
    `<button class="pill ${active ? "active" : ""}" ${action ? `data-action="${action}"` : ""}>${text}</button>`;

  const btn = (text, options = {}) =>
    `<button class="btn ${options.kind || "btn-primary"} ${options.className || ""}" ${options.action ? `data-action="${options.action}"` : ""} ${options.nav ? `data-nav="${options.nav}"` : ""}>${text}</button>`;

  const field = (glyph, placeholder, options = {}) => `<label class="field">
    ${glyph ? `<span class="glyph">${icon(glyph)}</span>` : ""}
    <input type="${options.type || "text"}" placeholder="${placeholder}" ${options.id ? `id="${options.id}"` : ""} ${options.value ? `value="${options.value}"` : ""} />
    ${options.action ? `<button class="field-action" data-action="${options.action}">${options.actionLabel || "Open"}</button>` : ""}
  </label>`;

  const toggle = (checked = false) => `<span class="toggle ${checked ? "on" : ""}" data-toggle="true" role="switch" aria-checked="${checked}"><i></i></span>`;

  const toggleRow = (glyph, title, sub, checked = false) => `<div class="tap-row">
    <span class="glyph">${icon(glyph)}</span>
    <span class="body"><span class="t">${title}</span><span class="s">${sub}</span></span>
    ${toggle(checked)}
  </div>`;

  const buds = (className = "buds-xl") =>
    `<svg class="${className}" viewBox="0 0 120 100" aria-hidden="true"><use href="#i-buds"></use></svg>`;

  const wave = (count = 18) => `<div class="wave">${Array.from({ length: count }, (_, i) =>
    `<i style="--h:${20 + ((i * 17) % 70)}%"></i>`).join("")}</div>`;

  const empty = (glyph, title, body, actionText, action) => `<div class="empty">
    <span class="empty-orb">${icon(glyph)}</span>
    <h3>${title}</h3>
    <p>${body}</p>
    <button class="btn btn-primary" data-action="${action}">${actionText}</button>
  </div>`;

  const appbar = (title, left = "menu", right = "bell", leftNav = "home", rightNav = "messages") =>
    `<div class="topbar"><button class="icon-btn" data-nav="${leftNav}">${icon(left)}</button><p class="title">${title}</p><button class="icon-btn" data-nav="${rightNav}">${icon(right)}</button></div>`;

  const screens = [
    {
      id: "splash",
      group: "Start",
      title: "Splash",
      note: "Brand lockup, product promise and entry",
      specs: ["Centered mark on warm porcelain", "No spinner chrome", "Maps to activity_splash"],
      html: () => `<div class="splash">
        <div class="brand-mark logo-xl">G</div>
        <div class="splash-copy"><h1>果为芯动</h1><span>GUOWEI XINDONG</span></div>
        <p class="p center">Translation earbuds for everyday travel, work and conversation.</p>
        <button class="btn btn-primary splash-cta" data-nav="login">Get started ${icon("chev")}</button>
        <span class="version">Version 3.8.2</span>
      </div><div class="home-indicator"></div>`,
    },
    {
      id: "login",
      group: "Start",
      title: "Sign in",
      note: "Email verification, phone switch and legal consent",
      specs: ["One primary action, one quiet secondary", "56dp rows and 18dp radius", "Maps to activity_login"],
      html: () => `${page(`
        <div class="auth-logo">${icon("grid", "logo-mark")}<strong>果为芯动</strong></div>
        <div class="auth-head"><p class="eyebrow">Welcome back</p><h1 class="h1">Sign in to translate</h1><p class="p">Use your email or phone number. We will send a six-digit verification code.</p></div>
        <div class="stack">
          ${field("mail", "Email address", { id: "emailInput", type: "email" })}
          ${field("lock", "Verification code", { id: "codeInput", action: "send-code", actionLabel: "Send code" })}
        </div>
        <div class="split-row"><button class="inline-link" data-toggle="true"><span class="mini-check"></span>Remember me</button><button class="inline-link" data-nav="cannot_recv">Can’t receive code?</button></div>
        <button class="btn btn-primary" data-action="login">Sign in</button>
        <button class="btn btn-ghost" data-nav="prefix">${icon("phone")} Continue with phone</button>
        <button class="legal" data-nav="webview"><span class="mini-check checked">${icon("check")}</span>I agree to the User Agreement and Privacy Policy</button>
      `, { footer: `<div class="app-footer"><span class="p center">Protected by encrypted account verification</span></div>` })}`,
    },
    {
      id: "cannot_recv",
      group: "Start",
      title: "Code help",
      note: "Recovery path for a missing verification code",
      specs: ["Explains likely causes", "Support action stays visible", "Maps to activity_cannot_recv_vcode"],
      html: () => `${topbar("Can’t receive code?", { back: "login", right: "mail", rightAction: "open-support" })}${page(`
        <div class="info-hero"><span class="empty-orb">${icon("mail")}</span><h2 class="h2">Check these first</h2><p class="p">Delivery can take up to 60 seconds. Spam filters and carrier delays are the most common causes.</p></div>
        ${row("clock", "Wait 60 seconds", "Then request a fresh code", "", "")}
        ${row("globe", "Check your region", "Make sure the phone prefix is correct", "prefix", "")}
        ${row("chat", "Contact support", "We reply from the in-app help center", "help", "")}
        <button class="btn btn-primary" data-action="send-code">Send a new code</button>
        <button class="btn btn-ghost" data-nav="login">Back to sign in</button>
      `)}`,
    },
    {
      id: "prefix",
      group: "Start",
      title: "Phone prefix",
      note: "Searchable country and dialing-code picker",
      specs: ["Search stays above the list", "48dp targets", "Maps to activity_phone_profix_select"],
      html: () => `${topbar("Select phone prefix", { back: "login" })}${page(`
        <div class="field search-field">${icon("search")}<input placeholder="Search country or code" /></div>
        <div class="list-block">
          ${["United States  +1", "United Kingdom  +44", "Germany  +49", "France  +33", "Spain  +34", "Italy  +39", "China  +86", "Japan  +81"].map((x, i) => `
            <button class="language-row ${i === 0 ? "selected" : ""}" data-pick-lang="${x.split("  ")[0]}" data-close modal-close>
              <span><strong>${x.split("  ")[0]}</strong><small>${x.split("  ")[1]}</small></span>${i === 0 ? icon("check") : ""}
            </button>`).join("")}
        </div>
      `)}`,
    },
    {
      id: "permission",
      group: "Start",
      title: "Permissions",
      note: "Plain-language permission explanation before system prompts",
      specs: ["Each permission is labeled", "Continue stays at the bottom", "Maps to activity_permission_explanation"],
      html: () => `${topbar("Before we begin", { back: "login" })}${page(`
        <div class="info-hero compact"><span class="empty-orb">${icon("shield")}</span><h2 class="h2">A few permissions keep translation reliable</h2><p class="p">You can change every permission later in system settings.</p></div>
        ${toggleRow("mic", "Microphone", "For speech recognition, calls and recordings", true)}
        ${toggleRow("bluetooth", "Nearby devices", "For pairing and scanning your earbuds", true)}
        ${toggleRow("bell", "Notifications", "For meeting reminders and download status", false)}
        ${toggleRow("camera", "Camera", "For QR activation and photo translation", true)}
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-nav="home">Continue</button></div>` })}`,
    },
    {
      id: "home",
      group: "Main",
      title: "Home",
      note: "Device hero, core translation entries and AI assistant",
      specs: ["Device status is the first visual anchor", "Every feature tile is a direct route", "Maps to layout_fragment_home"],
      html: () => `${appbar("果为芯动", "grid", "scan", "devices", "scan")}${page(`
        <button class="device-hero" data-nav="devices">
          ${buds()}<span class="status-dot offline">Disconnected</span>
        </button>
        <div class="level-strip">
          <span>L <i class="battery"><b style="width:100%"></b></i> 100%</span>
          <span>R <i class="battery"><b style="width:100%"></b></i> 100%</span>
          <button class="inline-link" data-nav="audio_history">Recordings ${icon("chev")}</button>
        </div>
        ${section("AI translation", "more_translate")}
        ${row("chat", "Face-to-face translation", "Two people, two languages, one conversation", "face")}
        ${row("phone", "Call translation", "Live translation for voice and video calls", "call_init")}
        ${row("camera", "Photo translation", "Menus, signs and documents", "photo")}
        ${section("AI assistant")}
        ${row("doc", "Meeting Assistant", "Record, transcribe and summarize", "meeting")}
        ${row("ai", "Ask the AI assistant", "Travel tips, summaries and quick answers", "ai_chat")}
      `, { footer: tabbar("home") })}`,
    },
    {
      id: "ai",
      group: "Main",
      title: "AI",
      note: "Conversation entry, meeting capture and recent sessions",
      specs: ["One dark, expressive AI surface", "Recent content reuses meeting rows", "Maps to layout_fragment_ai and activity_ai_dynamic_main"],
      html: () => `${appbar("AI Assistant", "menu", "settings", "home", "setting")}${page(`
        <button class="ai-hero" data-nav="ai_chat">
          <span class="ai-orb">${icon("ai")}</span>
          <span><strong>Start a conversation</strong><small>Ask anything, practice a language or summarize a document.</small></span>
          <span class="chev">${icon("chev")}</span>
        </button>
        ${section("Meeting assistant")}
        <button class="record-card" data-nav="meeting">
          <span class="record-orb">${icon("mic")}</span>
          <span><strong>Record a meeting</strong><small>Live transcript, speaker notes and a structured summary.</small></span>
        </button>
        ${section("Recent", "meeting_list")}
        ${row("doc", "Q4 supplier review", "English → 简体中文 · 38 min", "meeting_detail")}
        ${row("doc", "Product launch sync", "English → Deutsch · 24 min", "meeting_summary")}
      `, { footer: tabbar("ai") })}`,
    },
    {
      id: "sleep",
      group: "Main",
      title: "Sleep Aid",
      note: "Night audio, white noise and sleep controls",
      specs: ["Dark nighttime surface", "One large play affordance", "Maps to layout_fragment_sleep"],
      html: () => `${appbar("Sleep Aid", "menu", "settings", "home", "setting")}${page(`
        <div class="sleep-hero">
          <span class="moon">${icon("sleep")}</span>
          <p class="eyebrow">Now playing</p><h2>Rain on a quiet window</h2><p class="p">45 min · Sleep timer 30 min</p>
          ${wave(24)}
          <div class="player-controls"><button class="round-btn" data-action="toast">${icon("back")}</button><button class="round-btn primary" data-toggle="true">${icon("play")}</button><button class="round-btn" data-nav="voice_type">${icon("more")}</button></div>
        </div>
        ${section("Sound library")}
        ${row("sleep", "Rain & thunder", "Deep low-frequency rain", "voice")}
        ${row("volume", "Ocean at night", "Slow waves with distant gulls", "voice")}
        ${row("star", "Focus brown noise", "Warm, steady background noise", "voice")}
      `, { footer: tabbar("sleep") })}`,
    },
    {
      id: "personal",
      group: "Main",
      title: "Me",
      note: "Identity, membership and account tools",
      specs: ["Identity and plan are visible first", "Destructive actions stay isolated", "Maps to layout_fragment_personal and activity_setting"],
      html: () => `${appbar("Me", "menu", "settings", "home", "setting")}${page(`
        <button class="profile-head" data-nav="base_edit">
          <span class="avatar">Y</span><span><strong>Teasure Yang</strong><small>teasure@example.com</small></span><span class="chev">${icon("chev")}</span>
        </button>
        <button class="membership" data-nav="warranty_order"><span><small>GUOWEI CARE</small><strong>Translation earbuds Pro</strong><span>Active until Dec 2027</span></span>${icon("shield")}</button>
        ${section("My devices", "devices")}
        ${row("buds", "GuoWei X1", "Connected · L 86% · R 84%", "devices")}
        ${section("Account")}
        ${row("bell", "Messages", "2 unread notifications", "messages")}
        ${row("settings", "Settings", "Language, privacy and playback", "setting")}
        ${row("shield", "Warranty & service", "Seller-backed product support", "warranty_service")}
        ${row("globe", "Server & support", "Region, network and model status", "server_node")}
      `, { footer: tabbar("personal") })}`,
    },
    {
      id: "more_translate",
      group: "Translate",
      title: "All translation modes",
      note: "Complete translator menu with every product capability",
      specs: ["Grouped by situation, not by technology", "Each row opens a real flow", "Maps to activity_more_translate"],
      html: () => `${topbar("Translation", { back: "home" })}${page(`
        ${section("Live conversation")}
        ${row("chat", "Face-to-face", "Share one conversation in two languages", "face")}
        ${row("mic", "Continuous translation", "Listen and translate for conferences and lectures", "simultaneous")}
        ${row("globe", "Live interpreter", "Professional remote interpretation", "live")}
        ${section("On screen & media")}
        ${row("camera", "Photo translation", "Translate menus, signs and printed pages", "photo")}
        ${row("video", "Video subtitles", "Live bilingual captions for video", "subtitle")}
        ${row("phone", "Call translation", "Translate WhatsApp, Line and cellular calls", "call_init")}
        ${row("grid", "Cross-app translation", "Translate text inside other social apps", "crossapp")}
        ${section("Offline & text")}
        ${row("doc", "Text translation", "Type or paste text and translate instantly", "text")}
        ${row("download", "Offline packages", "Download languages before you travel", "offline")}
      `)}`,
    },
    {
      id: "face",
      group: "Translate",
      title: "Face to face",
      note: "Two-person, two-language conversation with large mic controls",
      specs: ["Language pickers mirror each other", "Swap sits on the visual axis", "Maps to activity_face_to_face"],
      html: () => `${topbar("Face to Face", { back: "home" })}${page(`
        <div class="pair">
          <div class="ear">${buds()}<span class="cap">Other</span></div>
          <button class="swap" data-action="swap-languages">${icon("swap")}</button>
          <div class="ear">${buds()}<span class="cap">Me</span></div>
        </div>
        <div class="lang-pair">
          <button class="picker" data-lang-target="other"><span data-lang-other>English (US)</span>${icon("chev")}</button>
          <button class="picker" data-lang-target="me"><span data-lang-me>简体中文</span>${icon("chev")}</button>
        </div>
        <p class="hint">The other person wears the left earbud and you wear the right. Speak naturally; each side hears the translation.</p>
        ${card(`<div class="row-icon"><span class="glyph">${icon("shield")}</span><span><strong>Live voice, two directions</strong><small>Speech is translated as you talk. No need to pass the phone back and forth.</small></span></div>`, "info-card")}
        <div class="transcript-card" id="faceTranscript"><span class="eyebrow">Conversation</span><p class="p">Tap either microphone to begin.</p></div>
      `, { footer: `<div class="mic-row"><button class="mic" data-action="listen-other"><span class="orb">${icon("mic")}</span><span class="cap" data-lang-other>English (US)</span></button><button class="mic" data-action="listen-me"><span class="orb">${icon("mic")}</span><span class="cap" data-lang-me>简体中文</span></button></div>` })}`,
    },
    {
      id: "face2",
      group: "Translate",
      title: "Face to face · split earbuds",
      note: "Alternate earbud assignment with transcript history",
      specs: ["Same language logic as the first mode", "Transcript is central, not hidden", "Maps to activity_face_to_face2"],
      html: () => `${topbar("Face to Face", { back: "face" })}${page(`
        <div class="pair compact">
          <div class="ear"><span class="ear-tag">L</span>${buds()}<span class="cap">Other</span></div>
          <button class="swap" data-action="swap-languages">${icon("swap")}</button>
          <div class="ear"><span class="ear-tag">R</span>${buds()}<span class="cap">Me</span></div>
        </div>
        <div class="lang-pair">
          <button class="picker" data-lang-target="other"><span data-lang-other>English (US)</span>${icon("chev")}</button>
          <button class="picker" data-lang-target="me"><span data-lang-me>简体中文</span>${icon("chev")}</button>
        </div>
        ${card(`<div class="row-icon"><span class="glyph">${icon("shield")}</span><span><strong>Two-way listening</strong><small>Both microphones remain active until you end the session.</small></span></div>`, "info-card")}
        <div class="chat-stack">
          <div class="bubble other">Could you show me the nearest train platform?<small>English (US)</small></div>
          <div class="bubble me">请带我去最近的火车站台。<small>简体中文</small></div>
        </div>
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-action="toggle-session">Start conversation</button></div>` })}`,
    },
    {
      id: "text",
      group: "Translate",
      title: "Text translation",
      note: "Large editable canvas with instant language swap",
      specs: ["Source and result share one card", "Swap remains above the dividing line", "Maps to activity_text_translation"],
      html: () => `${topbar("Text translation", { back: "home" })}${page(`
        <div class="translator-card">
          <div class="translator-side">
            <button class="inline-language" data-lang-target="other"><span data-lang-other>English (US)</span>${icon("chev")}</button>
            <textarea id="sourceText" placeholder="Type or paste text to translate">Where can I find the shuttle to the city center?</textarea>
          </div>
          <button class="divider-swap" data-action="swap-languages">${icon("swap")}</button>
          <div class="translator-side target">
            <button class="inline-language primary" data-lang-target="me"><span data-lang-me>简体中文</span>${icon("chev")}</button>
            <div class="translated" id="translatedText">请问去市中心的班车在哪里？</div>
          </div>
        </div>
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-action="translate-text">Translate</button></div>` })}`,
    },
    {
      id: "language",
      group: "Translate",
      title: "Language picker",
      note: "Searchable, recent-first language selection",
      specs: ["Search and recents reduce scrolling", "Selected state uses both check and color", "Maps to activity_language"],
      html: () => `${topbar("Choose language", { back: "text" })}${page(`
        <div class="field search-field">${icon("search")}<input id="languageSearch" placeholder="Search languages" /></div>
        <p class="eyebrow recent-label">Recent</p>
        <div class="list-block language-list">
          ${["English (US)", "简体中文", "Deutsch", "Français", "Español", "Italiano", "日本語", "한국어", "Português", "Nederlands"].map((lang, i) =>
            `<button class="language-row ${i === 0 ? "selected" : ""}" data-pick-lang="${lang}" data-close-modal><span>${lang}</span>${i === 0 ? icon("check") : ""}</button>`).join("")}
        </div>
      `)}`,
    },
    {
      id: "photo",
      group: "Translate",
      title: "Photo translation",
      note: "Camera-first translation with a calm, dark viewfinder",
      specs: ["Camera chrome recedes into black", "Scan frame uses primary teal", "Maps to activity_photo_translation"],
      html: () => `${topbar("Photo translation", { back: "home", right: "grid", rightAction: "capture-photo" })}<div class="camera-app">
        <div class="camera">
          <div class="frame"><div class="lines"><i></i><i></i><i></i></div></div>
          <span class="caption">Point at the text and hold still</span>
        </div>
        <div class="shutter">
          <button class="side" data-nav="image_preview">${icon("doc")}</button>
          <button class="snap" data-action="capture-photo">${icon("camera")}</button>
          <button class="side" data-nav="image_preview">${icon("grid")}</button>
        </div>
      </div><div class="home-indicator"></div>`,
    },
    {
      id: "image_preview",
      group: "Translate",
      title: "Photo result",
      note: "Original image with translated text overlay",
      specs: ["Original and translation stay on one canvas", "Actions remain visible over dark chrome", "Maps to activity_image_preview"],
      html: () => `<div class="image-preview">
        ${topbar("Photo result", { back: "photo", right: "download", rightAction: "toast" })}
        <div class="document-shot">
          <p class="doc-kicker">STATION GUIDE</p><h3>Platform 4</h3><p>Trains to Central Station depart every 12 minutes.</p>
          <div class="translated-badge">4号站台 · 开往中央车站的列车每12分钟一班</div>
        </div>
        <div class="image-actions"><button class="btn btn-ghost" data-action="capture-photo">${icon("refresh")} Retake</button><button class="btn btn-primary" data-action="toast">Save translation</button></div>
        <div class="home-indicator"></div>
      </div>`,
    },
    {
      id: "offline",
      group: "Translate",
      title: "Offline packages",
      note: "Download and manage offline language packs",
      specs: ["Storage and update state are explicit", "One action per row", "Maps to activity_offline_translation"],
      html: () => `${topbar("Offline translation", { back: "more_translate" })}${page(`
        <div class="storage-card"><span>${icon("download")}</span><div><strong>1.2 GB available</strong><small>Offline packs work without roaming data.</small></div></div>
        ${section("Installed")}
        ${row("globe", "English ↔ 简体中文", "Installed · 286 MB · Updated Nov 26", "", "Ready")}
        ${row("globe", "English ↔ Deutsch", "Installed · 301 MB · Updated Nov 18", "", "Ready")}
        ${section("Available")}
        <div class="download-row"><span class="glyph">${icon("globe")}</span><span class="body"><span class="t">English ↔ Français</span><span class="s">284 MB</span><i class="progress"><b style="width:0%"></b></i></span><button class="mini-btn" data-download>Download</button></div>
        <div class="download-row"><span class="glyph">${icon("globe")}</span><span class="body"><span class="t">English ↔ Español</span><span class="s">278 MB</span><i class="progress"><b style="width:0%"></b></i></span><button class="mini-btn" data-download>Download</button></div>
        <div class="download-row"><span class="glyph">${icon("globe")}</span><span class="body"><span class="t">English ↔ Italiano</span><span class="s">281 MB</span><i class="progress"><b style="width:0%"></b></i></span><button class="mini-btn" data-download>Download</button></div>
      `)}`,
    },
    {
      id: "live",
      group: "Translate",
      title: "Live interpreter",
      note: "Remote human interpretation session",
      specs: ["Voice-first with clear connection state", "Transcript stays secondary", "Maps to activity_live_translation"],
      html: () => `${topbar("Live interpreter", { back: "more_translate" })}${page(`
        <div class="live-stage">
          <span class="live-badge">● LIVE</span><span class="empty-orb large">${icon("globe")}</span><h2>English ↔ 简体中文</h2><p class="p">Professional interpreter · Connected</p>${wave(28)}<span class="timer">12:48</span>
        </div>
        <div class="transcript-card"><span class="eyebrow">Latest</span><p><strong>Interpreter</strong><br/>The supplier confirms delivery on December 12.</p></div>
      `, { footer: `<div class="app-footer"><div class="split-actions"><button class="btn btn-ghost" data-action="toggle-mute">Mute</button><button class="btn btn-danger" data-action="end-session">End session</button></div></div>` })}`,
    },
    {
      id: "simultaneous",
      group: "Translate",
      title: "Continuous translation",
      note: "Long-form listening for lectures and conferences",
      specs: ["Large listening state and elapsed time", "Source and translation are paired", "Maps to activity_simultaneous"],
      html: () => `${topbar("Continuous translation", { back: "more_translate" })}${page(`
        <div class="listen-card"><span class="pulse-orb" id="listenOrb">${icon("mic")}</span><h2>Listening to the room</h2><p class="p">English → 简体中文 · 00:42</p>${wave(32)}</div>
        <div class="dual-transcript"><div><span class="eyebrow">Original</span><p>We will begin with the product roadmap for the next two quarters.</p></div><div class="target"><span class="eyebrow">Translation</span><p>我们将先介绍未来两个季度的产品路线图。</p></div></div>
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-action="toggle-session" data-on-label="Pause listening" data-off-label="Start listening">Start listening</button></div>` })}`,
    },
    {
      id: "subtitle",
      group: "Translate",
      title: "Subtitle translation",
      note: "Bilingual captions for video and streaming",
      specs: ["Video is the hero", "Captions prioritize contrast and reading speed", "Maps to activity_subtitle_translation"],
      html: () => `${topbar("Subtitle translation", { back: "more_translate" })}${page(`
        <div class="video-stage">
          <div class="video-poster"><span class="play-big" data-action="toast">${icon("play")}</span><div class="subtitle-box">Welcome to the city. The next stop is Riverside Station.<small>欢迎来到这座城市，下一站是河滨站。</small></div></div>
        </div>
        <div class="setting-card">${toggleRow("video", "Original subtitles", "Show source language above the translation", true)}${toggleRow("edit", "Caption style", "Large, high-contrast captions", false)}${row("globe", "Language pair", "English → 简体中文", "language")}</div>
      `)}`,
    },
    {
      id: "video_list",
      group: "Translate",
      title: "Video apps",
      note: "Choose a calling or streaming app for live captions",
      specs: ["Icons carry app identity", "Same action model across platforms", "Maps to activity_video_translate_list"],
      html: () => `${topbar("Video translation", { back: "more_translate" })}${page(`
        <div class="info-hero compact"><span class="empty-orb">${icon("video")}</span><h2 class="h2">Add captions to any video</h2><p class="p">Start a supported app, then return here to overlay bilingual subtitles.</p></div>
        ${row("video", "YouTube", "Live captions for videos and streams", "video")}
        ${row("video", "TikTok", "Translate spoken content in real time", "video")}
        ${row("video", "Netflix", "Bilingual subtitles on supported titles", "video")}
        ${row("phone", "WhatsApp video call", "Translate the other person’s speech", "call_translate")}
      `)}`,
    },
    {
      id: "video",
      group: "Translate",
      title: "Video captions",
      note: "Full-screen video with live bilingual captions",
      specs: ["Controls fade into the content", "Caption is readable at 11.5px+", "Maps to activity_video_translation"],
      html: () => `<div class="video-full">
        ${topbar("YouTube", { back: "video_list", right: "settings", rightAction: "toast" })}
        <div class="video-full-stage"><span class="live-badge">CC</span><div class="subtitle-box">The easiest way to explore the old town is on foot.<small>探索老城区最方便的方式就是步行。</small></div><div class="video-controls"><button data-action="toast">${icon("back")}</button><button class="play-big" data-toggle="true">${icon("play")}</button><button data-action="switch-video">${icon("next")}</button></div></div>
        <div class="home-indicator"></div>
      </div>`,
    },
    {
      id: "call_init",
      group: "Translate",
      title: "Call translation",
      note: "Choose a cellular or internet call to translate",
      specs: ["Call type is explicit before permission", "Bluetooth state is visible", "Maps to activity_call_init and activity_single_call"],
      html: () => `${topbar("Call translation", { back: "more_translate" })}${page(`
        <div class="info-hero compact"><span class="empty-orb">${icon("phone")}</span><h2 class="h2">Translate both sides of a call</h2><p class="p">Connect your earbuds before starting. The other person hears the translated voice.</p></div>
        ${row("phone", "Phone call", "Use your carrier line", "call_translate")}
        ${row("chat", "WhatsApp", "Voice or video call", "call_translate")}
        ${row("chat", "Line", "Voice call", "call_translate")}
        ${row("phone", "Single call", "Call one contact with live interpretation", "single_call")}
        ${card(`<div class="row-icon"><span class="glyph">${icon("bluetooth")}</span><span><strong>GuoWei X1 connected</strong><small>Microphone and audio routing are ready.</small></span></div>`, "info-card")}
      `)}`,
    },
    {
      id: "call_translate",
      group: "Translate",
      title: "Call in progress",
      note: "Live call with dual-sided translated captions",
      specs: ["Call controls remain fixed", "Transcript updates in context", "Maps to activity_call_translate"],
      html: () => `<div class="call-screen">${topbar("Call translation", { back: "call_init", right: "more", rightAction: "toast" })}
        <div class="caller"><span class="avatar xl">M</span><h2>Marta Ruiz</h2><p class="p">+34 612 555 018 · 03:24</p><span class="live-badge soft">TRANSLATING</span></div>
        <div class="call-wave">${wave(30)}</div>
        <div class="chat-stack call-chat"><div class="bubble other">The delivery will arrive before noon.<small>Español → English</small></div><div class="bubble me">Thank you. Please leave it at reception.<small>English → Español</small></div></div>
        <div class="app-footer"><div class="call-controls"><button class="round-btn" data-action="toggle-mute">${icon("mic")}</button><button class="round-btn" data-action="toast">${icon("volume")}</button><button class="round-btn danger" data-nav="call_init">${icon("phone")}</button></div></div>
      </div><div class="home-indicator"></div>`,
    },
    {
      id: "single_call",
      group: "Translate",
      title: "Single call",
      note: "One-contact interpretation with a clear pre-call summary",
      specs: ["Contact and language pair before dialing", "Large call action", "Maps to activity_single_call"],
      html: () => `${topbar("Single call", { back: "call_init" })}${page(`
        <div class="call-preview"><span class="avatar xl">M</span><h2>Marta Ruiz</h2><p class="p">Madrid · +34 612 555 018</p><div class="lang-chip">Español <span>↔</span> English</div></div>
        ${row("globe", "Language pair", "Español → English", "language")}
        ${row("buds", "Audio route", "GuoWei X1 · L 92% · R 90%", "devices")}
        ${card(`<div class="row-icon"><span class="glyph">${icon("info")}</span><span><strong>Before you call</strong><small>Translation begins after the call connects and uses about 18 MB per minute.</small></span></div>`, "info-card")}
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-nav="call_translate">${icon("phone")} Start translated call</button></div>` })}`,
    },
    {
      id: "interp_main",
      group: "Translate",
      title: "Interpretation",
      note: "Choose simultaneous or consecutive interpretation",
      specs: ["Mode differences are obvious", "History stays one tap away", "Maps to activity_interpretation_main"],
      html: () => `${topbar("Interpretation", { back: "more_translate" })}${page(`
        <div class="mode-grid">
          <button class="mode-card" data-nav="interp_detail"><span class="empty-orb">${icon("mic")}</span><strong>Consecutive</strong><small>Speak, pause, then play the translation.</small></button>
          <button class="mode-card" data-nav="simultaneous"><span class="empty-orb">${icon("globe")}</span><strong>Simultaneous</strong><small>Continuous translation for long sessions.</small></button>
        </div>
        ${section("Recent sessions")}
        ${row("doc", "Airport transfer", "English → Deutsch · 06:12", "interp_detail")}
        ${row("doc", "Hotel check-in", "English → Français · 03:48", "interp_detail")}
      `)}`,
    },
    {
      id: "interp_detail",
      group: "Translate",
      title: "Interpretation session",
      note: "Consecutive interpretation with editable transcript",
      specs: ["Recording and playback are clear", "Switching speaker is explicit", "Maps to activity_interpretation_detail"],
      html: () => `${topbar("Interpretation", { back: "interp_main" })}${page(`
        <div class="listen-card compact"><span class="pulse-orb">${icon("mic")}</span><h2>Listening</h2><p class="p">English → Deutsch · 00:18</p>${wave(20)}</div>
        <div class="chat-stack"><div class="bubble other">I have a reservation under Yang.<small>English</small></div><div class="bubble me">Ich habe eine Reservierung auf den Namen Yang.<small>Deutsch</small></div></div>
        <div class="split-actions"><button class="btn btn-ghost" data-action="toast">${icon("play")} Replay</button><button class="btn btn-primary" data-action="toggle-session">Stop</button></div>
      `)}`,
    },
    {
      id: "websocket",
      group: "Translate",
      title: "Realtime speech",
      note: "Low-latency speech translation with a single mic action",
      specs: ["One dominant action", "Connection quality is visible", "Maps to activity_web_socket_speech"],
      html: () => `${topbar("Realtime speech", { back: "more_translate" })}${page(`
        <div class="orb-stage"><span class="pulse-orb xl" data-action="toggle-recording">${icon("mic")}</span><h2>Tap to speak</h2><p class="p">English → 简体中文</p><span class="quality">● Excellent connection · 42 ms</span></div>
        <div class="dual-transcript compact"><div><span class="eyebrow">You</span><p>Could I get a receipt, please?</p></div><div class="target"><span class="eyebrow">翻译</span><p>可以给我一张收据吗？</p></div></div>
      `)}`,
    },
    {
      id: "crossapp",
      group: "Translate",
      title: "Cross-app translation",
      note: "Floating translation bubble over another social app",
      specs: ["Floating control stays reachable", "Original and translated text are paired", "Maps to layout_cross_app_translate_dialog"],
      html: () => `<div class="floating-demo">
        ${topbar("Cross-app translation", { back: "more_translate", right: "settings", rightAction: "toast" })}
        <div class="foreign-app">
          <div class="foreign-head"><span class="foreign-avatar">L</span><span><strong>Lena</strong><small>Online</small></span><span>•••</span></div>
          <div class="foreign-bubble">Hey! Are we still meeting at the cafe near the station at six?</div>
          <div class="foreign-bubble me">Yes, I should be there by 5:45.</div>
          <div class="foreign-input">Write a message…</div>
        </div>
        <div class="translate-bubble">
          <span class="drag-grip"></span>
          <div class="bubble-head"><strong>Live translation</strong><span class="live-badge">ON</span></div>
          <div class="demo-target"><span>English</span><p>嘿！我们六点还在车站附近的咖啡馆见面吗？</p></div>
          <div class="split-actions"><button class="btn btn-ghost" data-action="toast">${icon("volume")} Read aloud</button><button class="btn btn-primary" data-nav="text">Open translator</button></div>
        </div>
      </div><div class="home-indicator"></div>`,
    },
    {
      id: "voice",
      group: "Sleep",
      title: "Sound library",
      note: "Curated sleep audio with saved favorites",
      specs: ["Night surface reduces eye strain", "Filters separate sound families", "Maps to layout_fragment_voice"],
      html: () => `${topbar("Sleep sounds", { back: "sleep", right: "star", rightAction: "toast" })}${page(`
        <div class="sleep-banner"><span class="moon">${icon("sleep")}</span><span><small>Tonight’s mix</small><strong>Restful travel</strong><p>Rain, cabin hum and a soft piano loop.</p></span><button class="round-btn primary" data-toggle="true">${icon("play")}</button></div>
        <div class="filter-row">${pill("All", true)}${pill("Nature")}${pill("Noise")}${pill("Music")}${pill("Focus")}</div>
        ${section("Favorites")}
        ${row("sleep", "Rain on a quiet window", "45 min · Sleep timer", "voice_play")}
        ${row("volume", "Ocean at night", "60 min · Low frequency", "voice_play")}
        ${row("star", "Focus brown noise", "Continuous · Offline", "voice_play")}
        ${section("For travel")}
        ${row("video", "Night train", "Cabin ambience and gentle rhythm", "voice_play")}
        ${row("ai", "Soft piano", "Slow ambient keys", "voice_play")}
      `, { footer: tabbar("sleep") })}`,
    },
    {
      id: "voice_type",
      group: "Sleep",
      title: "Sleep timer",
      note: "Sound detail, timer and bedtime controls",
      specs: ["Timer choices are one tap", "Fade-out is explained visually", "Maps to layout_fragment_voice_type"],
      html: () => `${topbar("Sleep timer", { back: "sleep" })}${page(`
        <div class="sleep-hero compact"><span class="moon">${icon("sleep")}</span><p class="eyebrow">Playing</p><h2>Rain on a quiet window</h2><p class="p">Lossless · Downloaded</p>${wave(20)}</div>
        ${section("Stop after")}
        <div class="timer-grid">${["15 min", "30 min", "45 min", "60 min", "90 min", "End of track"].map((x, i) => `<button class="timer-chip ${i === 1 ? "active" : ""}">${x}</button>`).join("")}</div>
        ${section("Playback")}
        ${toggleRow("volume", "Fade out", "Lower volume gradually before sleep", true)}
        ${toggleRow("phone", "Audio ducking", "Lower this sound when a call arrives", true)}
        ${row("clock", "Wake-up alarm", "No alarm set", "voice")}
        ${row("download", "Downloaded audio", "Available without a connection", "voice")}
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-nav="sleep">Save timer</button></div>` })}`,
    },
    {
      id: "devices",
      group: "Devices",
      title: "My devices",
      note: "Connected earbuds, battery and device settings",
      specs: ["Connection and both batteries are visible", "Device tools stay grouped", "Maps to activity_device_list"],
      html: () => `${topbar("My devices", { back: "home", right: "plus", rightAction: "toast" })}${page(`
        <div class="device-stage">
          ${buds("buds-xxl")}<span class="connected-pill">${icon("bluetooth")} Connected</span>
          <h2>GuoWei X1</h2><p class="p">Firmware 3.8.2 · Serial GWX1-24A091</p>
        </div>
        <div class="level-strip">
          <span>L <i class="battery"><b style="width:86%"></b></i> 86%</span>
          <span>R <i class="battery"><b style="width:84%"></b></i> 84%</span>
          <span class="signal">${icon("wifi")} Strong</span>
        </div>
        ${section("Device controls")}
        ${row("volume", "Sound & EQ", "Balanced profile · Bass +2", "effect")}
        ${row("edit", "Touch controls", "Single tap, double tap and hold", "touch_ic")}
        ${row("mic", "Conversation mode", "Wear both buds for two-way audio", "face2")}
        ${section("Device care")}
        ${row("download", "Firmware update", "Version 3.8.2 is up to date", "activate")}
        ${row("map", "Find my earbuds", "Last seen near your phone", "map")}
        ${row("doc", "Device guide", "Pairing, wearing and LED status", "device_guide")}
        <button class="btn btn-ghost" data-nav="scan">${icon("plus")} Add another device</button>
      `)}`,
    },
    {
      id: "scan",
      group: "Devices",
      title: "Pair earbuds",
      note: "Nearby-device radar with clear pairing states",
      specs: ["Radar motion communicates scanning", "Found products are actionable inline", "Maps to activity_device_add"],
      html: () => `${topbar("Pair earbuds", { back: "devices", right: "help", rightAction: "help" })}${page(`
        <div class="scan-stage">
          <div class="scan-orb">${buds("buds-lg")}<i></i><i></i><i></i></div>
          <h2 class="h2">Looking for nearby earbuds</h2>
          <p class="p center">Keep the charging case open and within one metre of your phone.</p>
          <span class="scan-state">${icon("bluetooth")} Bluetooth is on</span>
        </div>
        ${section("Found devices")}
        <div class="found-card">
          <span class="glyph">${icon("buds")}</span>
          <span class="body"><strong>GuoWei X1</strong><small>Ready to pair · Signal strong</small></span>
          <button class="mini-btn" data-nav="activate">Connect</button>
        </div>
        <div class="found-card dim">
          <span class="glyph">${icon("buds")}</span>
          <span class="body"><strong>Unknown earbuds</strong><small>Move closer to identify</small></span>
          <span class="tag">Weak</span>
        </div>
        <div class="split-actions"><button class="btn btn-ghost" data-nav="device_guide">${icon("doc")} Pairing help</button><button class="btn btn-ghost" data-nav="no_found">Nothing found</button></div>
      `)}`,
    },
    {
      id: "no_found",
      group: "Devices",
      title: "No earbuds found",
      note: "Recovery state for unsuccessful pairing",
      specs: ["Explains the three likely causes", "Retry is the primary action", "Maps to activity_device_no_found"],
      html: () => `${topbar("No earbuds found", { back: "scan" })}${page(`
        <div class="empty in-page">
          <span class="empty-orb large">${icon("search")}</span>
          <h3>We couldn’t find your earbuds</h3>
          <p>Check that the case is open, the earbuds are charged and Bluetooth is enabled.</p>
          <button class="btn btn-primary" data-nav="scan">${icon("refresh")} Search again</button>
        </div>
        ${section("Try this")}
        ${row("buds", "Open the charging case", "Keep both earbuds inside until pairing starts", "device_guide")}
        ${row("download", "Reset the earbuds", "Hold the case button for 10 seconds", "device_guide")}
        ${row("help", "Contact support", "We can check compatibility and warranty", "help")}
      `)}`,
    },
    {
      id: "device_guide",
      group: "Devices",
      title: "Pairing guide",
      note: "Step-by-step setup for first-time pairing",
      specs: ["Visual steps match the physical product", "Progress is clear without a carousel", "Maps to activity_device_guide"],
      html: () => `${topbar("Pairing guide", { back: "scan" })}${page(`
        <div class="guide-visual"><span class="step-number">01</span>${buds("buds-xl")}<span class="case-hint">Open the case</span></div>
        <div class="guide-steps">
          <div class="guide-step active"><span>1</span><div><strong>Open the charging case</strong><p>Leave both earbuds inside and keep the lid open.</p></div></div>
          <div class="guide-step"><span>2</span><div><strong>Press and hold the case button</strong><p>The LED will flash white when pairing mode starts.</p></div></div>
          <div class="guide-step"><span>3</span><div><strong>Return to the app</strong><p>Your earbuds appear within a few seconds.</p></div></div>
        </div>
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-nav="scan">My case is open</button></div>` })}`,
    },
    {
      id: "activate",
      group: "Devices",
      title: "Activate product",
      note: "QR or serial-number activation for warranty",
      specs: ["QR is primary, serial entry is fallback", "Privacy is explained inline", "Maps to activity_device_activate"],
      html: () => `${topbar("Activate product", { back: "devices" })}${page(`
        <div class="qr-frame"><span class="corner a"></span><span class="corner b"></span><span class="corner c"></span><span class="corner d"></span>${icon("scan")}<p>Scan the QR code inside the charging case</p></div>
        <div class="or-line"><span>or enter the serial number</span></div>
        ${field("doc", "GWX1-24A091")}
        ${section("What activation enables")}
        ${row("shield", "Two-year limited warranty", "Coverage for manufacturing defects", "warranty_service")}
        ${row("ai", "Model updates", "Firmware and language-pack notices", "sherpa")}
        ${row("help", "Priority product support", "Faster help with your registered device", "help")}
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-action="toast">Activate this device</button></div>` })}`,
    },
    {
      id: "effect",
      group: "Devices",
      title: "Sound profile",
      note: "Equalizer, listening modes and bass controls",
      specs: ["Profiles are easier than raw bands", "Advanced EQ remains available", "Maps to activity_effect"],
      html: () => `${topbar("Sound profile", { back: "devices", right: "refresh", rightAction: "toast" })}${page(`
        <div class="profile-tabs">${pill("Balanced", true)}${pill("Voice")}${pill("Bass")}${pill("Custom")}</div>
        <div class="eq-visual">${[38, 52, 67, 74, 62, 48, 34].map((h) => `<i style="height:${h}%"></i>`).join("")}</div>
        <div class="eq-list">
          ${[["Bass", "42"], ["Mid", "58"], ["Treble", "52"]].map(([label, value]) => `<label class="eq-row"><span>${label}</span><input type="range" min="0" max="100" value="${value}" /><b>${value}</b></label>`).join("")}
        </div>
        ${section("Listening mode")}
        ${row("buds", "Noise cancellation", "Reduce cabin and traffic noise", "touch_key")}
        ${row("volume", "Transparency", "Hear announcements and conversations", "touch_key")}
        ${section("Advanced")}
        ${toggleRow("mic", "Adaptive volume", "Adjust speech volume for noisy places", true)}
        ${toggleRow("phone", "Wearing detection", "Pause audio when an earbud is removed", true)}
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-action="toast">Save sound profile</button></div>` })}`,
    },
    {
      id: "touch_ic",
      group: "Devices",
      title: "Touch controls",
      note: "Gesture overview for both earbuds",
      specs: ["Left and right are shown together", "Each gesture opens its assignment", "Maps to activity_touch_ic"],
      html: () => `${topbar("Touch controls", { back: "devices" })}${page(`
        <div class="touch-map">
          <div class="touch-bud"><span>L</span>${buds("buds-md")}<small>Left earbud</small></div>
          <div class="touch-bud"><span>R</span>${buds("buds-md")}<small>Right earbud</small></div>
        </div>
        ${section("Left earbud")}
        ${row("play", "Single tap", "Play or pause", "touch_key")}
        ${row("next", "Double tap", "Next track", "touch_key")}
        ${row("mic", "Press and hold", "Toggle noise cancellation", "touch_key")}
        ${section("Right earbud")}
        ${row("play", "Single tap", "Play or pause", "touch_key")}
        ${row("back", "Double tap", "Previous track", "touch_key")}
        ${row("chat", "Press and hold", "Start translation", "touch_key")}
      `)}`,
    },
    {
      id: "touch_key",
      group: "Devices",
      title: "Assign gesture",
      note: "Choose one action for each touch gesture",
      specs: ["Current assignment is checked", "Actions use plain language", "Maps to activity_touch_key_select"],
      html: () => `${topbar("Assign gesture", { back: "touch_ic" })}${page(`
        <div class="gesture-hero"><span class="gesture-ring">${icon("mic")}</span><h2>Press and hold · Right</h2><p class="p">Choose what happens when you hold the right earbud.</p></div>
        <div class="list-block">
          ${[
            ["chat", "Start translation", "Open face-to-face translation"],
            ["ai", "Ask the AI assistant", "Speak a question without opening the app"],
            ["volume", "Noise control", "Cycle cancellation and transparency"],
            ["phone", "Answer or end a call", "Use the earbud as a call control"],
            ["mic", "Wake word", "Listen for “Hello Guowei”"],
          ].map(([glyph, title, sub], index) => `<button class="option-row ${index === 0 ? "selected" : ""}" data-action="toast"><span class="glyph">${icon(glyph)}</span><span><strong>${title}</strong><small>${sub}</small></span>${index === 0 ? icon("check") : ""}</button>`).join("")}
        </div>
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-action="toast">Save assignment</button></div>` })}`,
    },
    {
      id: "audio_history",
      group: "Devices",
      title: "Recordings",
      note: "Translation and meeting recordings with playback",
      specs: ["Filter pills separate recording types", "Each row exposes duration and language", "Maps to activity_audio_history"],
      html: () => `${topbar("Recordings", { back: "home", right: "search", rightAction: "toast" })}${page(`
        <div class="filter-row">${pill("All", true)}${pill("Translation")}${pill("Meetings")}${pill("Voice notes")}</div>
        <div class="recording-summary"><span>${icon("record")}</span><div><strong>8 recordings</strong><small>1.4 GB used · Synced today</small></div><button class="mini-btn" data-nav="voice_play">Play latest</button></div>
        ${section("Today")}
        <button class="audio-row" data-nav="voice_play"><span class="play">${icon("play")}</span><span><strong>Supplier delivery call</strong><small>English ↔ Español · 08:42</small></span><span class="more">${icon("more")}</span></button>
        <button class="audio-row" data-nav="voice_play"><span class="play">${icon("play")}</span><span><strong>Airport transfer notes</strong><small>English → Deutsch · 03:18</small></span><span class="more">${icon("more")}</span></button>
        ${section("Yesterday")}
        <button class="audio-row" data-nav="voice_play"><span class="play">${icon("play")}</span><span><strong>Hotel check-in</strong><small>English → Français · 05:06</small></span><span class="more">${icon("more")}</span></button>
        <button class="audio-row" data-nav="voice_play"><span class="play">${icon("play")}</span><span><strong>Museum audio guide</strong><small>English → 简体中文 · 12:24</small></span><span class="more">${icon("more")}</span></button>
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-nav="face">${icon("mic")} Start a new recording</button></div>` })}`,
    },
    {
      id: "voice_play",
      group: "Devices",
      title: "Recording playback",
      note: "Player, bilingual transcript and sharing",
      specs: ["Playback is the visual anchor", "Transcript follows the current segment", "Maps to activity_voice_play"],
      html: () => `${topbar("Recording", { back: "audio_history", right: "more", rightAction: "toast" })}${page(`
        <div class="player-hero">
          <span class="eyebrow">Supplier delivery call</span><h2>Delivery confirmed</h2><p class="p">English ↔ Español · Today, 10:24</p>
          <div class="player-orb"><span data-toggle="true">${icon("play")}</span></div>
          ${wave(34)}
          <div class="player-time"><span>03:12</span><span>08:42</span></div>
        </div>
        <div class="speed-row"><button class="chip">0.8×</button><button class="chip active">1×</button><button class="chip">1.2×</button><button class="chip" data-action="toast">${icon("download")} Export</button></div>
        ${section("Transcript")}
        <div class="transcript-line active"><span>03:10</span><p><strong>Marta</strong><br/>The shipment leaves the warehouse on Monday morning.<small>El envío sale del almacén el lunes por la mañana.</small></p></div>
        <div class="transcript-line"><span>03:18</span><p><strong>You</strong><br/>Perfect. Please send the tracking number when it is available.<small>Perfecto. Envíe el número de seguimiento cuando esté disponible.</small></p></div>
      `, { footer: `<div class="app-footer"><div class="split-actions"><button class="btn btn-ghost" data-nav="map">${icon("map")} Map</button><button class="btn btn-primary" data-action="toast">${icon("share")} Share</button></div></div>` })}`,
    },
    {
      id: "map",
      group: "Devices",
      title: "Find my earbuds",
      note: "Last-known location and proximity radar",
      specs: ["Map is calm and legible", "Last-seen privacy is explicit", "Maps to activity_amap_lite"],
      html: () => `${topbar("Find my earbuds", { back: "devices", right: "refresh", rightAction: "toast" })}<div class="map-canvas">
        <div class="map-road r1"></div><div class="map-road r2"></div><div class="map-road r3"></div>
        <span class="map-block b1"></span><span class="map-block b2"></span><span class="map-block b3"></span>
        <span class="map-pin"><i></i>${icon("buds")}</span>
        <span class="map-label">Last seen near<br/><strong>Riverside Station</strong></span>
        <div class="proximity-card"><span>${icon("bluetooth")}</span><div><strong>Nearby</strong><small>Signal is getting stronger</small><i class="signal-bar"><b></b></i></div></div>
      </div><div class="map-footer"><button class="btn btn-ghost" data-action="toast">${icon("volume")} Play sound</button><button class="btn btn-primary" data-nav="devices">Back to device</button></div><div class="home-indicator"></div>`,
    },
    {
      id: "ai_dynamic",
      group: "AI",
      title: "AI hub",
      note: "Assistant, meeting capture and recent AI activity",
      specs: ["One entry point for all AI tasks", "Recent work is easy to resume", "Maps to activity_ai_dynamic_main"],
      html: () => `${appbar("AI workspace", "menu", "settings", "home", "setting")}${page(`
        <div class="ai-dashboard">
          <span class="ai-orb large">${icon("ai")}</span>
          <p class="eyebrow">Good morning</p><h1 class="h1">What can I help you with?</h1>
          <p class="p">Translate, summarize, practice a language or capture a meeting.</p>
          <button class="ask-bar" data-nav="ai_chat">${icon("mic")} Ask anything…<span>${icon("chev")}</span></button>
        </div>
        <div class="ai-shortcuts">
          <button data-nav="ai_chat"><span>${icon("chat")}</span><strong>AI chat</strong><small>Ask or practice</small></button>
          <button data-nav="meeting"><span>${icon("record")}</span><strong>Meeting</strong><small>Record &amp; summarize</small></button>
          <button data-nav="mind"><span>${icon("grid")}</span><strong>Mind map</strong><small>See key ideas</small></button>
        </div>
        ${section("Continue", "meeting_list")}
        ${row("doc", "Q4 supplier review", "Summary ready · 38 min", "meeting_summary")}
        ${row("chat", "German practice", "Last message 2 hours ago", "ai_chat")}
        ${section("Your week")}
        <div class="stats-strip"><div><strong>12</strong><small>Meetings</small></div><div><strong>4.8h</strong><small>Saved</small></div><div><strong>28</strong><small>Languages</small></div></div>
      `, { footer: tabbar("ai") })}`,
    },
    {
      id: "ai_chat",
      group: "AI",
      title: "AI conversation",
      note: "Voice-first assistant with suggested prompts",
      specs: ["Conversation stays uncluttered", "Voice and keyboard are equally available", "Maps to activity_ai_voice_chat"],
      html: () => `${topbar("AI assistant", { back: "ai", right: "more", rightAction: "toast" })}<div class="chat-screen">
        <div class="chat-scroll">
          <div class="chat-date">Today</div>
          <div class="bubble ai"><span class="mini-ai">${icon("ai")}</span>Good morning. Your supplier meeting summary is ready. Would you like the short version or the full transcript?</div>
          <div class="bubble me">Give me the three decisions and any deadlines.</div>
          <div class="bubble ai"><span class="mini-ai">${icon("ai")}</span>1. Delivery moves to December 12.<br/>2. Packaging samples need approval by Friday.<br/>3. The next review is January 8.<small>From “Q4 supplier review” · 38 min</small></div>
          <div class="suggestion-row"><button data-action="toast">Draft a follow-up email</button><button data-nav="meeting_summary">Open full summary</button><button data-action="toast">Translate into German</button></div>
        </div>
        <div class="chat-composer"><button data-action="toast">${icon("plus")}</button><span>Ask a question…</span><button class="composer-mic" data-toggle="true">${icon("mic")}</button></div>
      </div><div class="home-indicator"></div>`,
    },
    {
      id: "meeting",
      group: "AI",
      title: "Live meeting",
      note: "Recording, live transcript and speaker context",
      specs: ["Recording state is unmistakable", "Transcript remains the focus", "Maps to activity_ai_meeting"],
      html: () => `<div class="meeting-screen">${topbar("Q4 supplier review", { back: "ai", right: "more", rightAction: "toast" })}
        <div class="meeting-state"><span class="record-dot"></span><strong>Recording</strong><span>24:18</span><span class="live-badge soft">LIVE</span></div>
        <div class="meeting-wave">${wave(42)}</div>
        <div class="speaker-strip"><span class="avatar small">M</span><div><strong>Marta Ruiz</strong><small>Spanish · speaking now</small></div><span class="volume-bars"><i></i><i></i><i></i><i></i></span></div>
        <div class="meeting-transcript">
          <div class="transcript-line active"><span>24:12</span><p>We can move the final delivery to December 12.<small>Podemos trasladar la entrega final al 12 de diciembre.</small></p></div>
          <div class="transcript-line"><span>23:48</span><p>Packaging samples will be sent by Friday.<small>Las muestras de embalaje se enviarán el viernes.</small></p></div>
          <div class="transcript-line"><span>23:06</span><p>Let’s review the updated timeline next month.<small>Revisemos el cronograma actualizado el próximo mes.</small></p></div>
        </div>
        <div class="meeting-controls"><button class="round-btn" data-toggle="true">${icon("pause")}</button><button class="round-btn primary" data-nav="meeting_summary">${icon("stop")}</button><button class="round-btn" data-action="toast">${icon("star")}</button></div>
      </div><div class="home-indicator"></div>`,
    },
    {
      id: "meeting_list",
      group: "AI",
      title: "Meeting library",
      note: "Searchable archive of recorded meetings",
      specs: ["State and duration are scan-friendly", "Search stays at the top", "Maps to activity_ai_meeting_list"],
      html: () => `${topbar("Meetings", { back: "ai", right: "search", rightAction: "toast" })}${page(`
        <div class="field search-field">${icon("search")}<input placeholder="Search meetings or people" /></div>
        <div class="filter-row">${pill("All", true)}${pill("Summary ready")}${pill("This month")}</div>
        ${section("November")}
        <button class="meeting-row" data-nav="meeting_detail"><span class="date-tile"><b>28</b><small>NOV</small></span><span><strong>Q4 supplier review</strong><small>Marta Ruiz +2 · 38 min</small><span class="tag">Summary ready</span></span><span class="more">${icon("chev")}</span></button>
        <button class="meeting-row" data-nav="meeting_summary"><span class="date-tile"><b>24</b><small>NOV</small></span><span><strong>Product launch sync</strong><small>Design &amp; growth · 24 min</small><span class="tag">Summary ready</span></span><span class="more">${icon("chev")}</span></button>
        <button class="meeting-row" data-nav="meeting_detail"><span class="date-tile"><b>18</b><small>NOV</small></span><span><strong>Hotel partner call</strong><small>Madrid · 17 min</small></span><span class="more">${icon("chev")}</span></button>
        ${section("October")}
        <button class="meeting-row" data-nav="meeting_detail"><span class="date-tile"><b>30</b><small>OCT</small></span><span><strong>Distribution planning</strong><small>Western Europe · 44 min</small><span class="tag">Summary ready</span></span><span class="more">${icon("chev")}</span></button>
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-nav="meeting">${icon("record")} Record a meeting</button></div>` })}`,
    },
    {
      id: "meeting_detail",
      group: "AI",
      title: "Meeting details",
      note: "Recording, transcript and generated meeting summary",
      specs: ["Tabs separate transcript and analysis", "Actions stay secondary to content", "Maps to activity_ai_meeting_detail"],
      html: () => `${topbar("Q4 supplier review", { back: "meeting_list", right: "more", rightAction: "toast" })}${page(`
        <div class="meeting-card-head"><span class="date-tile large"><b>28</b><small>NOV</small></span><div><h2>Q4 supplier review</h2><p class="p">Marta Ruiz +2 · 38 min · English / Español</p></div></div>
        <div class="segmented"><button class="active">Transcript</button><button data-nav="meeting_summary">Summary</button><button data-nav="mind">Mind map</button></div>
        <div class="player-mini"><button data-toggle="true">${icon("play")}</button><div>${wave(18)}</div><span>00:00 / 38:12</span></div>
        ${section("Speakers")}
        <div class="speaker-row"><span class="avatar small">M</span><div><strong>Marta Ruiz</strong><small>7 min 42 s</small></div><i class="speaker-line" style="--w:78%"></i></div>
        <div class="speaker-row"><span class="avatar small teal">Y</span><div><strong>You</strong><small>12 min 06 s</small></div><i class="speaker-line" style="--w:100%"></i></div>
        ${section("Transcript")}
        <div class="transcript-line"><span>02:14</span><p>We should hold the next production batch until the packaging samples are approved.<small>Debemos retener el siguiente lote de producción hasta que se aprueben las muestras.</small></p></div>
        <div class="transcript-line"><span>08:52</span><p>The updated delivery window is December 8 to 12.<small>La nueva ventana de entrega es del 8 al 12 de diciembre.</small></p></div>
        <div class="transcript-line"><span>17:30</span><p>Please share the final artwork with both regional teams.<small>Comparta el arte final con ambos equipos regionales.</small></p></div>
      `, { footer: `<div class="app-footer"><div class="split-actions"><button class="btn btn-ghost" data-action="toast">${icon("download")} Export</button><button class="btn btn-primary" data-nav="meeting_summary">View summary</button></div></div>` })}`,
    },
    {
      id: "meeting_summary",
      group: "AI",
      title: "Meeting summary",
      note: "Decisions, action items and shareable recap",
      specs: ["Summary prioritizes decisions", "Owner and due date are explicit", "Maps to activity_ai_meeting_summary"],
      html: () => `${topbar("Meeting summary", { back: "meeting_detail", right: "share", rightAction: "toast" })}${page(`
        <div class="summary-hero"><span class="mini-ai">${icon("ai")}</span><p class="eyebrow">Generated from 38 minutes</p><h2>Q4 supplier review</h2><p class="p">Delivery timing, packaging approval and the January review were the three main topics.</p></div>
        ${section("Key decisions")}
        <div class="summary-grid">
          <article><span>01</span><p>Final delivery moved to December 12.</p></article>
          <article><span>02</span><p>Packaging samples must be approved by Friday.</p></article>
          <article><span>03</span><p>Next supplier review is January 8.</p></article>
        </div>
        ${section("Action items")}
        <div class="action-list">
          <label><input type="checkbox" checked /><span><strong>Send updated delivery schedule</strong><small>Marta · Due today</small></span></label>
          <label><input type="checkbox" /><span><strong>Approve packaging samples</strong><small>You · Due Friday</small></span></label>
          <label><input type="checkbox" /><span><strong>Book January review</strong><small>Operations · Next week</small></span></label>
        </div>
        <div class="summary-meta"><span>${icon("clock")} 38 min source</span><span>${icon("globe")} English / Español</span></div>
      `, { footer: `<div class="app-footer"><div class="split-actions"><button class="btn btn-ghost" data-nav="mind">${icon("grid")} Mind map</button><button class="btn btn-primary" data-action="toast">${icon("share")} Share recap</button></div></div>` })}`,
    },
    {
      id: "mind",
      group: "AI",
      title: "Meeting mind map",
      note: "Visual relationship between people, topics and actions",
      specs: ["Central topic anchors the map", "Nodes use hierarchy rather than decoration", "Maps to layout_fragment_meeting_mind"],
      html: () => `${topbar("Mind map", { back: "meeting_summary", right: "more", rightAction: "toast" })}${page(`
        <div class="mind-legend"><span><i class="dot teal"></i>Decision</span><span><i class="dot amber"></i>Action</span><span><i class="dot violet"></i>Person</span></div>
        <div class="mind-map">
          <span class="mind-line l1"></span><span class="mind-line l2"></span><span class="mind-line l3"></span><span class="mind-line l4"></span>
          <div class="mind-node root">Q4 review</div>
          <div class="mind-node n1">Delivery<br/><small>Dec 12</small></div>
          <div class="mind-node n2 action">Packaging<br/><small>Friday</small></div>
          <div class="mind-node n3 person">Marta<br/><small>Supplier</small></div>
          <div class="mind-node n4">January<br/><small>Next review</small></div>
        </div>
        ${section("Highlights")}
        ${row("clock", "Delivery December 12", "Moved from December 5", "meeting_summary")}
        ${row("edit", "Packaging approval", "Owner: You · Friday", "meeting_summary")}
        ${row("user", "Marta Ruiz", "Supplier · 7 min 42 s speaking time", "meeting_summary")}
      `)}`,
    },
    {
      id: "setting",
      group: "Account",
      title: "Settings",
      note: "Language, translation, audio, privacy and account",
      specs: ["Grouped by mental model, not implementation", "Destructive controls are isolated", "Maps to activity_setting"],
      html: () => `${topbar("Settings", { back: "personal" })}${page(`
        <div class="settings-group">
          ${row("user", "Account & profile", "Teasure Yang · teasure@example.com", "base_edit")}
          ${row("shield", "Privacy & permissions", "Microphone, camera and notifications", "permission")}
        </div>
        ${section("Translation")}
        <div class="settings-group">
          ${row("globe", "Default languages", "English (US) → 简体中文", "language")}
          ${row("download", "Offline packages", "2 languages installed · 1.2 GB free", "offline")}
          ${row("wifi", "Server region", "Automatic · 42 ms", "server_node")}
          ${row("ai", "Speech models", "All installed models are up to date", "sherpa")}
        </div>
        ${section("Audio & device")}
        <div class="settings-group">
          ${toggleRow("volume", "Auto-play translation", "Play translated speech through the earbuds", true)}
          ${toggleRow("phone", "Call translation", "Show the floating translator during calls", true)}
          ${row("trash", "Clear playback history", "Remove downloaded audio from this device", "audio_history")}
        </div>
        ${section("Support")}
        <div class="settings-group">
          ${row("help", "Help & support", "FAQ, contact and diagnostics", "help")}
          ${row("shield", "Warranty & service", "Registered until December 2027", "warranty_service")}
          ${row("info", "About GuoWei X1", "Version 3.8.2 · Legal information", "webview")}
        </div>
        <button class="danger-button" data-action="toast">${icon("trash")} Delete account</button>
      `)}`,
    },
    {
      id: "avatar",
      group: "Account",
      title: "Choose avatar",
      note: "Personal identity options for the account",
      specs: ["Selection is immediate and reversible", "Avatar grid supports dozens of choices", "Maps to activity_avatar_select"],
      html: () => `${topbar("Choose avatar", { back: "base_edit" })}${page(`
        <div class="avatar-preview"><span class="avatar xl">Y</span><h2>Teasure Yang</h2><p class="p">Choose an avatar or use your initials.</p></div>
        ${section("Suggested")}
        <div class="avatar-grid">
          ${["Y", "🌊", "🌿", "✦", "☀", "🌙", "🎧", "🧭", "🌍", "✈", "☕", "◆"].map((avatar, i) => `<button class="avatar-option ${i === 0 ? "selected" : ""}" data-action="toast"><span>${avatar}</span>${i === 0 ? icon("check") : ""}</button>`).join("")}
        </div>
        <button class="btn btn-ghost" data-action="toast">${icon("camera")} Upload a photo</button>
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-nav="base_edit">Use this avatar</button></div>` })}`,
    },
    {
      id: "base_edit",
      group: "Account",
      title: "Edit profile",
      note: "Name, avatar, region and contact details",
      specs: ["Edits are grouped in one form", "Save remains sticky", "Maps to activity_base_edit"],
      html: () => `${topbar("Edit profile", { back: "personal" })}${page(`
        <button class="avatar-editor" data-nav="avatar"><span class="avatar xl">Y</span><span class="camera-badge">${icon("camera")}</span><strong>Change avatar</strong></button>
        <div class="form-stack">
          <label class="form-field"><span>Display name</span><input value="Teasure Yang" /></label>
          <label class="form-field"><span>Email address</span><input value="teasure@example.com" type="email" /></label>
          <label class="form-field"><span>Country / region</span><button class="select-like" data-action="toast">United States ${icon("chev")}</button></label>
          <label class="form-field"><span>Preferred language</span><button class="select-like" data-lang-target="me"><span data-lang-me>English (US)</span>${icon("chev")}</button></label>
        </div>
        ${section("Account")}
        ${row("lock", "Change password", "Last changed 3 months ago", "login")}
        ${row("phone", "Phone number", "+1 415 555 0138 · Verified", "prefix")}
        ${row("bell", "Notification preferences", "Messages, meetings and product updates", "messages")}
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-action="toast">Save changes</button></div>` })}`,
    },
    {
      id: "messages",
      group: "Account",
      title: "Messages",
      note: "Account, product and support notifications",
      specs: ["Unread state is obvious", "Categories reduce noise", "Maps to activity_message_list"],
      html: () => `${topbar("Messages", { back: "personal", right: "edit", rightAction: "toast" })}${page(`
        <div class="filter-row">${pill("All", true)}${pill("Account")}${pill("Product")}${pill("Support")}</div>
        ${section("Unread")}
        <button class="message-row unread" data-nav="message_detail"><span class="glyph">${icon("download")}</span><span><strong>Firmware 3.8.2 is ready</strong><small>Includes lower-latency speech translation and battery fixes.</small><time>10 min ago</time></span><i></i></button>
        <button class="message-row unread" data-nav="message_detail"><span class="glyph">${icon("shield")}</span><span><strong>Warranty registration complete</strong><small>Your GuoWei X1 is covered until December 2027.</small><time>2 hours ago</time></span><i></i></button>
        ${section("Earlier")}
        <button class="message-row" data-nav="message_detail"><span class="glyph">${icon("ai")}</span><span><strong>New meeting summary</strong><small>“Q4 supplier review” is ready to open.</small><time>Yesterday</time></span></button>
        <button class="message-row" data-nav="message_detail"><span class="glyph">${icon("globe")}</span><span><strong>Offline language pack updated</strong><small>English ↔ Deutsch was refreshed.</small><time>Nov 26</time></span></button>
        <button class="message-row" data-nav="message_detail"><span class="glyph">${icon("help")}</span><span><strong>How can we help?</strong><small>Support is available 24/7 in the app.</small><time>Nov 21</time></span></button>
      `)}`,
    },
    {
      id: "message_detail",
      group: "Account",
      title: "Message detail",
      note: "Readable product notification with one relevant action",
      specs: ["Title and time establish context", "Action is specific to the message", "Maps to activity_message_detail"],
      html: () => `${topbar("Message", { back: "messages", right: "trash", rightAction: "toast" })}${page(`
        <div class="message-head"><span class="glyph large">${icon("download")}</span><p class="eyebrow">Product update · 10 min ago</p><h1 class="h1">Firmware 3.8.2 is ready</h1></div>
        <div class="message-copy">
          <p>The latest firmware improves speech translation latency and battery reporting for GuoWei X1.</p>
          <h3>What’s included</h3>
          <ul><li>Lower latency for live conversation</li><li>More accurate left and right battery levels</li><li>Improved reconnection after opening the case</li></ul>
          <p>Keep the earbuds in the charging case and close the lid before starting the update.</p>
        </div>
        <div class="info-note">${icon("info")}<span>About 3 minutes · 12 MB · Earbuds at 86% and 84%</span></div>
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-nav="devices">${icon("download")} Update firmware</button></div>` })}`,
    },
    {
      id: "faq",
      group: "Support",
      title: "FAQ",
      note: "Searchable answers organized by product task",
      specs: ["Search precedes categories", "Questions expand in place", "Maps to activity_faq"],
      html: () => `${topbar("Frequently asked questions", { back: "help" })}${page(`
        <div class="field search-field">${icon("search")}<input placeholder="Search help topics" /></div>
        <div class="faq-categories"><span>${icon("buds")} Pairing</span><span>${icon("mic")} Translation</span><span>${icon("download")} Updates</span><span>${icon("shield")} Warranty</span></div>
        ${section("Popular questions")}
        <details class="faq-item" open><summary>How do I reset the earbuds?<span>${icon("chev")}</span></summary><p>Place both earbuds in the case, keep the lid open and hold the case button for 10 seconds. The LED will flash red, then white.</p></details>
        <details class="faq-item"><summary>Why is translation delayed?<span>${icon("chev")}</span></summary><p>Check the Bluetooth connection, server region and whether an offline language pack is installed.</p></details>
        <details class="faq-item"><summary>Can I use one earbud only?<span>${icon("chev")}</span></summary><p>Yes. Audio playback works with either earbud. Face-to-face translation requires both earbuds.</p></details>
        <details class="faq-item"><summary>How long does the battery last?<span>${icon("chev")}</span></summary><p>Up to 8 hours of listening and 24 hours with the charging case. Translation time varies by connection.</p></details>
        <details class="faq-item"><summary>Where can I find my serial number?<span>${icon("chev")}</span></summary><p>The serial number is printed inside the charging case and on the retail box.</p></details>
      `, { footer: `<div class="app-footer"><button class="btn btn-ghost" data-nav="help">${icon("chat")} Still need help?</button></div>` })}`,
    },
    {
      id: "help",
      group: "Support",
      title: "Help & support",
      note: "Support entry, diagnostics and contact options",
      specs: ["Self-service comes before contact", "Device context is already known", "Maps to activity_help_support"],
      html: () => `${topbar("Help & support", { back: "personal" })}${page(`
        <div class="support-hero"><span class="support-orb">${icon("help")}</span><p class="eyebrow">We’re here to help</p><h1 class="h1">How can we support you?</h1><p class="p">Search answers, run a quick check or contact our product team.</p><div class="field search-field">${icon("search")}<input placeholder="Describe the issue" /></div></div>
        <div class="support-grid">
          <button data-nav="faq"><span>${icon("doc")}</span><strong>FAQ</strong><small>Quick answers</small></button>
          <button data-nav="server_support"><span>${icon("wifi")}</span><strong>Run a check</strong><small>Network &amp; audio</small></button>
          <button data-nav="warranty_service"><span>${icon("shield")}</span><strong>Warranty</strong><small>Coverage status</small></button>
          <button data-action="toast"><span>${icon("chat")}</span><strong>Contact us</strong><small>24/7 support</small></button>
        </div>
        ${section("Your device")}
        ${row("buds", "GuoWei X1", "Connected · Firmware 3.8.2 · Serial GWX1-24A091", "devices")}
        ${section("Popular topics")}
        ${row("bluetooth", "Pairing & connection", "Reset, reconnect and multi-device use", "device_guide")}
        ${row("mic", "Translation quality", "Language packs, servers and microphones", "sherpa")}
        ${row("download", "Updates", "Firmware and app release notes", "webview")}
        ${row("map", "Shipping & returns", "Orders, delivery and regional policy", "webview")}
      `)}`,
    },
    {
      id: "warranty_service",
      group: "Support",
      title: "Warranty & service",
      note: "Registered product coverage and service requests",
      specs: ["Coverage is expressed as a date range", "Service path is separate from sales", "Maps to activity_warranty_service"],
      html: () => `${topbar("Warranty & service", { back: "personal" })}${page(`
        <div class="warranty-hero"><span class="shield-mark">${icon("shield")}</span><p class="eyebrow">GuoWei Care</p><h1 class="h1">Your earbuds are covered</h1><p class="p">Two-year limited warranty for manufacturing defects.</p><span class="coverage-pill">Active until 18 Dec 2027</span></div>
        ${section("Registered product")}
        <div class="product-card">${buds("buds-md")}<div><strong>GuoWei X1 Translation Earbuds</strong><small>Serial GWX1-24A091 · Activated 18 Dec 2025</small></div>${icon("chev")}</div>
        ${section("Service options")}
        ${row("refresh", "Replacement request", "For battery, charging or audio faults", "warranty_order")}
        ${row("edit", "Repair service", "Send your device to an authorised centre", "warranty_order")}
        ${row("doc", "Coverage details", "What is included and what is not", "webview")}
        <div class="info-note">${icon("info")}<span>Keep your proof of purchase. Accidental damage and normal wear are not covered.</span></div>
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-nav="warranty_order">Start a service request</button></div>` })}`,
    },
    {
      id: "warranty_order",
      group: "Support",
      title: "Service request",
      note: "Structured warranty claim with address and issue details",
      specs: ["One question per field", "Order summary stays visible", "Maps to activity_warranty_order"],
      html: () => `${topbar("Service request", { back: "warranty_service" })}${page(`
        <div class="step-line"><span class="done">1</span><i></i><span class="active">2</span><i></i><span>3</span><small>Details</small><small>Address</small><small>Review</small></div>
        <div class="form-stack">
          <label class="form-field"><span>What went wrong?</span><button class="select-like" data-action="toast">Battery or charging ${icon("chev")}</button></label>
          <label class="form-field"><span>Describe the issue</span><textarea rows="4">The right earbud stopped charging after the latest firmware update.</textarea></label>
          <label class="form-field"><span>When did it start?</span><input value="27 November 2026" /></label>
          <label class="form-field"><span>Preferred resolution</span><button class="select-like" data-action="toast">Replacement ${icon("chev")}</button></label>
        </div>
        ${section("Shipping address")}
        <div class="address-card"><strong>Teasure Yang</strong><span>1188 Market Street, Apt 14B<br/>San Francisco, CA 94103<br/>United States</span><button class="mini-btn" data-action="toast">Edit</button></div>
        ${section("Request summary")}
        <div class="order-summary"><span>GuoWei X1 replacement</span><b>Covered</b><span>Standard shipping</span><b>Free</b><span>Estimated dispatch</span><b>2–3 days</b></div>
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-nav="order_result">Submit request</button></div>` })}`,
    },
    {
      id: "order_result",
      group: "Support",
      title: "Request received",
      note: "Confirmation, next steps and service tracking",
      specs: ["Success is calm rather than celebratory", "Reference number is copyable", "Maps to activity_order_result"],
      html: () => `${topbar("Service request", { back: "warranty_service" })}${page(`
        <div class="success-stage"><span class="success-ring">${icon("check")}</span><p class="eyebrow">Request received</p><h1 class="h1">We’ll take it from here</h1><p class="p">Our product team will review your request and email a prepaid shipping label within one business day.</p></div>
        <div class="reference-card"><span>Service reference</span><strong>GW-SR-2601284</strong><button class="mini-btn" data-action="toast">Copy</button></div>
        <div class="steps-timeline">
          <div class="done"><i>${icon("check")}</i><span><strong>Request submitted</strong><small>Today, 10:42</small></span></div>
          <div><i>${icon("mail")}</i><span><strong>Review &amp; shipping label</strong><small>Within one business day</small></span></div>
          <div><i>${icon("download")}</i><span><strong>Send your device</strong><small>Use the prepaid label</small></span></div>
          <div><i>${icon("shield")}</i><span><strong>Replacement dispatched</strong><small>Usually within 3 days of arrival</small></span></div>
        </div>
      `, { footer: `<div class="app-footer"><div class="split-actions"><button class="btn btn-ghost" data-nav="messages">${icon("bell")} Notifications</button><button class="btn btn-primary" data-nav="personal">Done</button></div></div>` })}`,
    },
    {
      id: "server_node",
      group: "Support",
      title: "Server region",
      note: "Automatic and manual translation server selection",
      specs: ["Latency is visible per region", "Automatic mode is recommended", "Maps to activity_server_node"],
      html: () => `${topbar("Server region", { back: "setting" })}${page(`
        <div class="server-hero"><span class="server-pulse">${icon("globe")}</span><div><p class="eyebrow">Automatic region</p><h2>Western Europe</h2><p class="p">Frankfurt · 42 ms · Excellent</p></div></div>
        ${section("Recommended")}
        ${row("wifi", "Automatic", "Choose the fastest healthy server", "server_support")}
        ${section("All regions")}
        <div class="server-list">
          ${[
            ["United States West", "Oregon", "68 ms", "Good"],
            ["United States East", "Virginia", "82 ms", "Good"],
            ["Western Europe", "Frankfurt", "42 ms", "Excellent"],
            ["United Kingdom", "London", "51 ms", "Excellent"],
            ["Asia Pacific", "Singapore", "184 ms", "Fair"],
          ].map(([region, city, latency, quality], i) => `<button class="server-row ${i === 2 ? "selected" : ""}" data-action="toast"><span class="flag-dot"></span><span><strong>${region}</strong><small>${city}</small></span><span class="latency ${quality.toLowerCase()}">${latency}<small>${quality}</small></span>${i === 2 ? icon("check") : ""}</button>`).join("")}
        </div>
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-action="toast">Use selected region</button></div>` })}`,
    },
    {
      id: "server_support",
      group: "Support",
      title: "Connection check",
      note: "Network, Bluetooth and translation diagnostics",
      specs: ["Results are plain-language", "Every failure has a recovery action", "Maps to activity_server_support"],
      html: () => `${topbar("Connection check", { back: "help", right: "refresh", rightAction: "toast" })}${page(`
        <div class="diagnostic-head"><span class="success-ring small">${icon("check")}</span><h2>Everything looks good</h2><p class="p">Last checked just now · 42 ms average latency</p></div>
        <div class="diagnostic-list">
          <div class="diagnostic-row good"><span>${icon("wifi")}</span><span><strong>Internet</strong><small>Wi-Fi · 86 Mbps</small></span><b>Good</b></div>
          <div class="diagnostic-row good"><span>${icon("bluetooth")}</span><span><strong>Earbuds</strong><small>GuoWei X1 · Strong signal</small></span><b>Connected</b></div>
          <div class="diagnostic-row good"><span>${icon("mic")}</span><span><strong>Microphone</strong><small>Both earbuds detected</small></span><b>Ready</b></div>
          <div class="diagnostic-row warning"><span>${icon("download")}</span><span><strong>Offline Deutsch pack</strong><small>Update available · 18 MB</small></span><b>Update</b></div>
          <div class="diagnostic-row good"><span>${icon("globe")}</span><span><strong>Translation server</strong><small>Frankfurt · Excellent</small></span><b>42 ms</b></div>
        </div>
        ${section("If translation still fails")}
        ${row("refresh", "Restart Bluetooth", "Turn Bluetooth off and on, then reconnect", "device_guide")}
        ${row("globe", "Change server region", "Try another nearby region", "server_node")}
        ${row("chat", "Send diagnostics to support", "Includes device and network logs", "help")}
      `, { footer: `<div class="app-footer"><button class="btn btn-primary" data-action="toast">${icon("refresh")} Run check again</button></div>` })}`,
    },
    {
      id: "sherpa",
      group: "Support",
      title: "Speech models",
      note: "On-device recognition and translation model manager",
      specs: ["Storage and version are visible", "Downloaded models work offline", "Maps to activity_sherpa_model"],
      html: () => `${topbar("Speech models", { back: "setting", right: "info", rightAction: "server_support" })}${page(`
        <div class="storage-card"><span>${icon("ai")}</span><div><strong>On-device translation</strong><small>Models run privately on your phone.</small></div><span class="tag">2.1 GB used</span></div>
        ${section("Installed")}
        <div class="model-row"><span class="glyph">${icon("globe")}</span><span><strong>English / 简体中文</strong><small>Version 4.2 · 486 MB</small></span><button class="mini-btn" data-action="toast">Update</button></div>
        <div class="model-row"><span class="glyph">${icon("globe")}</span><span><strong>English / Deutsch</strong><small>Version 4.1 · 512 MB</small></span><span class="tag">Current</span></div>
        <div class="model-row"><span class="glyph">${icon("globe")}</span><span><strong>English / Español</strong><small>Version 3.9 · 478 MB</small></span><button class="mini-btn" data-action="toast">Update</button></div>
        ${section("Available")}
        <div class="download-row"><span class="glyph">${icon("globe")}</span><span class="body"><span class="t">English / Français</span><span class="s">462 MB · Speech + offline translation</span><i class="progress"><b style="width:0%"></b></i></span><button class="mini-btn" data-download>Download</button></div>
        <div class="info-note">${icon("info")}<span>Keep the app open while downloading. Models work without a network after installation.</span></div>
      `)}`,
    },
    {
      id: "webview",
      group: "Support",
      title: "Legal & web",
      note: "In-app policy page with clear reading hierarchy",
      specs: ["Web content stays inside the app shell", "Back navigation is always available", "Maps to activity_web_view"],
      html: () => `${topbar("Privacy policy", { back: "setting", right: "more", rightAction: "toast" })}${page(`
        <article class="legal-page">
          <p class="eyebrow">Legal · Updated 18 November 2026</p>
          <h1 class="h1">Privacy at GuoWei</h1>
          <p>This policy explains how GuoWei X1 and the companion app handle account, device and translation data.</p>
          <h3>What we process</h3>
          <p>Account details, device identifiers, app settings and the audio you choose to translate or record.</p>
          <h3>How translation works</h3>
          <p>Short speech segments may be sent to a secure translation service. Offline language packs process audio on your device.</p>
          <h3>Your choices</h3>
          <ul><li>Delete recordings and transcripts at any time.</li><li>Disable cloud translation and use offline packs.</li><li>Manage microphone, camera and notification permissions in system settings.</li></ul>
          <h3>Data retention</h3>
          <p>Recordings remain on your device unless you choose to sync or share them. Support diagnostics are retained for 30 days.</p>
          <div class="legal-links"><button data-nav="faq">User agreement</button><button data-action="toast">Cookie settings</button><button data-action="toast">Contact privacy team</button></div>
        </article>
      `)}`,
    },
    {
      id: "feature_guide",
      group: "Support",
      title: "New feature guide",
      note: "Full-screen product education for a major feature",
      specs: ["One concept per screen", "Product visual explains the feature", "Maps to activity_basic_full_screen_dialog"],
      html: () => `<div class="feature-guide">
        <div class="feature-visual"><span class="glow"></span>${buds("buds-xl")}<span class="guide-chip c1">${icon("mic")} Live speech</span><span class="guide-chip c2">${icon("globe")} 42 ms</span><span class="guide-chip c3">${icon("chat")} Two-way</span></div>
        <div class="feature-copy"><p class="eyebrow">New in version 3.8</p><h1 class="h1">Conversation feels more natural</h1><p class="p">Lower latency, better voice separation and smoother turn-taking for face-to-face translation.</p>
        <div class="guide-dots"><i class="active"></i><i></i><i></i></div></div>
        <div class="app-footer"><button class="btn btn-primary" data-nav="face">Try face-to-face</button><button class="btn btn-ghost" data-nav="home">Maybe later</button></div>
      </div><div class="home-indicator"></div>`,
    },
    {
      id: "service_unavailable",
      group: "Support",
      title: "Service unavailable",
      note: "Recovery when a platform service is disabled",
      specs: ["No dead ends", "Settings shortcut is explicit", "Maps to activity_endisable_service"],
      html: () => `${topbar("Service unavailable", { back: "help" })}${page(`
        <div class="empty in-page"><span class="empty-orb large">${icon("info")}</span><h3>A required service is turned off</h3><p>Translation needs Google Play services or the selected speech service. Enable it and try again.</p><button class="btn btn-primary" data-action="toast">Open system settings</button></div>
        ${section("What you can still do")}
        ${row("download", "Use offline translation", "Installed language packs work without the service", "offline")}
        ${row("refresh", "Retry after enabling", "Return here once the service is active", "help")}
        ${row("chat", "Contact support", "We can help with device compatibility", "help")}
      `)}`,
    },
    // __MORE_SCREENS__
  ];

  window.PreviewScreens = screens;
})();
