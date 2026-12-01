const appScreens = window.PreviewScreens || [];
const mount = document.getElementById("appScreens");
const rail = document.getElementById("rail");
const statusBar = document.getElementById("statusBar");
const stageTitle = document.getElementById("stageTitle");
const stageNote = document.getElementById("stageNote");
const specTitle = document.getElementById("specTitle");
const specList = document.getElementById("specList");

const languageOptions = [
  "English (US)",
  "简体中文",
  "Deutsch",
  "Français",
  "Español",
  "Italiano",
  "日本語",
  "한국어",
  "Português",
  "Nederlands",
  "العربية",
  "हिन्दी",
];

const state = {
  current: "home",
  history: [],
  languageTarget: "other",
  theme: localStorage.getItem("gw-studio-theme") || "light",
};

const byId = new Map(appScreens.map((screen) => [screen.id, screen]));
const order = appScreens.map((screen) => screen.id);
const groups = [...new Set(appScreens.map((screen) => screen.group))];

function icon(name, className = "") {
  return `<svg${className ? ` class="${className}"` : ""} aria-hidden="true"><use href="#i-${name}"></use></svg>`;
}

function escapeHtml(value) {
  return String(value)
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;")
    .replaceAll('"', "&quot;");
}

function buildRail() {
  if (!rail) return;
  rail.innerHTML = `
    <div class="brand">
      <div class="brand-mark">G</div>
      <div>
        <div class="brand-name">GuoWeiXinDong</div>
        <span class="brand-sub">Interactive UI · ${appScreens.length} screens</span>
      </div>
    </div>
    <label class="rail-search">
      ${icon("search")}
      <input id="railSearch" type="search" placeholder="Find a screen" autocomplete="off" />
    </label>
    <div class="rail-groups" id="railGroups">
      ${groups.map((group) => {
        const items = appScreens.filter((screen) => screen.group === group);
        return `<section class="rail-group" data-group="${escapeHtml(group)}">
          <h2>${escapeHtml(group)} <span>${items.length}</span></h2>
          <div class="screen-list">
            ${items.map((screen) => `<button class="screen-link" data-go="${screen.id}">
              <span class="dot"></span><span>${escapeHtml(screen.title)}</span>
            </button>`).join("")}
          </div>
        </section>`;
      }).join("")}
    </div>
    <div class="rail-empty" id="railEmpty">No matching screens</div>
  `;

  const search = document.getElementById("railSearch");
  const empty = document.getElementById("railEmpty");
  search.addEventListener("input", () => {
    const term = search.value.trim().toLowerCase();
    let visible = 0;
    rail.querySelectorAll(".screen-link").forEach((link) => {
      const text = link.textContent.trim().toLowerCase();
      const match = !term || text.includes(term);
      link.hidden = !match;
      if (match) visible += 1;
    });
    rail.querySelectorAll(".rail-group").forEach((group) => {
      group.hidden = ![...group.querySelectorAll(".screen-link")].some((link) => !link.hidden);
    });
    empty.hidden = visible !== 0;
  });
}

function buildScreens() {
  mount.innerHTML = appScreens.map((screen) => `
    <section class="v2-screen" data-screen="${screen.id}" data-title="${escapeHtml(screen.title)}" data-note="${escapeHtml(screen.note)}">
      ${screen.html()}
    </section>
  `).join("");
}

function syncTone(screen) {
  const dark = screen.classList.contains("tone-dark");
  statusBar?.classList.toggle("tone-dark", dark);
  statusBar?.classList.toggle("tone-light", !dark);
  screen.querySelector(".home-indicator")?.style.setProperty("color", dark ? "#f5f7f6" : "#1f1d24");
}

function updateRail() {
  rail?.querySelectorAll(".screen-link").forEach((link) => {
    link.setAttribute("aria-current", String(link.dataset.go === state.current));
  });
  rail?.querySelector(`[data-go="${state.current}"]`)?.scrollIntoView({ block: "nearest" });
}

function show(id, options = {}) {
  const target = byId.get(id);
  if (!target) {
    toast("This build does not include that screen yet.", "info");
    return;
  }

  if (!options.replace && state.current && state.current !== id) {
    state.history.push(state.current);
    if (state.history.length > 40) state.history.shift();
  }

  state.current = id;
  document.querySelectorAll(".v2-screen").forEach((screen) => {
    const active = screen.dataset.screen === id;
    screen.classList.toggle("active", active);
    if (active) {
      screen.scrollTop = 0;
      screen.querySelector(".app-scroll")?.scrollTo({ top: 0 });
    }
  });

  const activeScreen = document.querySelector(`.v2-screen[data-screen="${id}"]`);
  if (activeScreen) {
    syncTone(activeScreen);
    stageTitle.textContent = target.title;
    stageNote.textContent = target.note;
    specTitle.textContent = target.title;
    specList.innerHTML = (target.specs || []).map((line) => `<li>${escapeHtml(line)}</li>`).join("");
  }

  updateRail();
  history.replaceState(null, "", `#${id}`);
}

function goBack() {
  const previous = state.history.pop();
  if (previous && byId.has(previous)) {
    show(previous, { replace: true });
    return;
  }
  show("home", { replace: true });
}

function toast(message, tone = "success") {
  let shell = document.getElementById("toastShell");
  if (!shell) {
    shell = document.createElement("div");
    shell.id = "toastShell";
    shell.className = "toast-shell";
    document.querySelector(".phone")?.appendChild(shell);
  }
  shell.innerHTML = `<div class="toast ${tone}">${tone === "success" ? icon("check") : icon("info")}<span>${escapeHtml(message)}</span></div>`;
  shell.classList.add("show");
  clearTimeout(toast.timer);
  toast.timer = setTimeout(() => shell.classList.remove("show"), 2200);
}

function openLanguageSheet(target) {
  state.languageTarget = target === "me" ? "me" : "other";
  closeLanguageSheet();

  const shell = document.createElement("div");
  shell.className = "modal-backdrop language-backdrop";
  shell.id = "languageSheet";
  shell.innerHTML = `
    <div class="sheet language-sheet" role="dialog" aria-modal="true" aria-label="Choose language">
      <div class="sheet-grip"></div>
      <div class="sheet-head">
        <div><p class="eyebrow">Translate into</p><h2 class="h2">Choose language</h2></div>
        <button class="icon-btn" data-close-modal aria-label="Close">${icon("x")}</button>
      </div>
      <label class="field search-field language-search">${icon("search")}<input id="sheetLanguageSearch" placeholder="Search languages" /></label>
      <div class="language-options">
        ${languageOptions.map((language) => `<button class="language-row ${document.querySelector(`[data-lang-${state.languageTarget}]`)?.textContent.trim() === language ? "selected" : ""}" data-pick-lang="${language}">
          <span>${language}</span>${icon("check")}
        </button>`).join("")}
      </div>
    </div>`;
  document.querySelector(".phone")?.appendChild(shell);
  requestAnimationFrame(() => shell.classList.add("open"));

  const input = shell.querySelector("#sheetLanguageSearch");
  input?.addEventListener("input", () => {
    const term = input.value.trim().toLowerCase();
    shell.querySelectorAll(".language-row").forEach((row) => {
      row.hidden = Boolean(term) && !row.dataset.pickLang.toLowerCase().includes(term);
    });
  });
}

function closeLanguageSheet() {
  document.getElementById("languageSheet")?.remove();
}

function setLanguage(language) {
  document.querySelectorAll(`[data-lang-${state.languageTarget}]`).forEach((node) => {
    node.textContent = language;
  });
  closeLanguageSheet();
  toast(`${language} selected`);
}

function swapLanguages() {
  const screen = document.querySelector(`.v2-screen[data-screen="${state.current}"]`);
  if (!screen) return;
  const other = screen.querySelector("[data-lang-other]")?.textContent;
  const me = screen.querySelector("[data-lang-me]")?.textContent;
  if (!other || !me) {
    toast("Language pair swapped", "info");
    return;
  }
  screen.querySelectorAll("[data-lang-other]").forEach((node) => { node.textContent = me; });
  screen.querySelectorAll("[data-lang-me]").forEach((node) => { node.textContent = other; });
  toast(`${me} ↔ ${other}`);
}

function simulateDownload(button) {
  if (button.dataset.busy === "true") return;
  button.dataset.busy = "true";
  button.textContent = "0%";
  const row = button.closest(".download-row");
  const bar = row?.querySelector(".progress b");
  let value = 0;
  const timer = setInterval(() => {
    value = Math.min(100, value + Math.max(4, Math.round(Math.random() * 11)));
    button.textContent = `${value}%`;
    if (bar) bar.style.width = `${value}%`;
    if (value >= 100) {
      clearInterval(timer);
      button.textContent = "Installed";
      button.disabled = true;
      row?.classList.add("installed");
      toast("Offline package installed");
    }
  }, 220);
}

function runAction(action, trigger) {
  switch (action) {
    case "login":
      show("permission");
      break;
    case "send-code":
      toast("A new six-digit code was sent");
      break;
    case "swap-languages":
      swapLanguages();
      break;
    case "translate-text": {
      const output = document.getElementById("translatedText");
      if (output) {
        output.classList.add("loading");
        output.textContent = "Translating…";
        setTimeout(() => {
          output.classList.remove("loading");
          output.textContent = "请问去市中心的班车在哪里？";
          toast("Translation complete");
        }, 650);
      }
      break;
    }
    case "capture-photo":
      show("image_preview");
      break;
    case "listen-other":
    case "listen-me": {
      const mic = trigger.closest(".mic");
      const wasActive = mic?.classList.contains("active");
      document.querySelectorAll(".mic.active").forEach((item) => item.classList.remove("active"));
      mic?.classList.toggle("active", !wasActive);
      const transcript = document.getElementById("faceTranscript");
      if (transcript && !wasActive) {
        const isOther = action === "listen-other";
        transcript.innerHTML = `<span class="eyebrow">Conversation</span>
          <div class="bubble ${isOther ? "other" : "me"}">${isOther ? "Could you take me to the nearest station?" : "好的，我带您去最近的车站。"}<small>${isOther ? "English (US)" : "简体中文"}</small></div>`;
      }
      break;
    }
    case "toggle-session": {
      const active = trigger.classList.toggle("active");
      trigger.dataset.onLabel ||= "Pause listening";
      trigger.dataset.offLabel ||= "Start listening";
      trigger.textContent = active ? trigger.dataset.onLabel : trigger.dataset.offLabel;
      toast(active ? "Session started" : "Session paused", "info");
      break;
    }
    case "toggle-recording": {
      const active = trigger.classList.toggle("recording");
      const title = trigger.parentElement?.querySelector("h2");
      if (title) title.textContent = active ? "Listening…" : "Tap to speak";
      toast(active ? "Recording started" : "Recording stopped", "info");
      break;
    }
    case "toggle-mute":
      trigger.classList.toggle("muted");
      toast(trigger.classList.contains("muted") ? "Microphone muted" : "Microphone on", "info");
      break;
    case "end-session":
      toast("Session ended");
      setTimeout(() => show("home"), 300);
      break;
    case "crossapp":
      show("crossapp");
      break;
    case "help":
    case "open-support":
      show("help");
      break;
    case "switch-video":
      toast("Next video loaded", "info");
      break;
    case "download":
      simulateDownload(trigger);
      break;
    default:
      if (action === "toast") toast("Saved");
      else toast("Action completed", "info");
  }
}

function closeModal() {
  closeLanguageSheet();
  document.querySelectorAll(".modal-backdrop:not(#languageSheet)").forEach((modal) => modal.remove());
}

document.addEventListener("click", (event) => {
  const close = event.target.closest("[data-close-modal], [data-close]");
  if (close) {
    closeModal();
    return;
  }

  const langTarget = event.target.closest("[data-lang-target]");
  if (langTarget) {
    openLanguageSheet(langTarget.dataset.langTarget);
    return;
  }

  const language = event.target.closest("[data-pick-lang]");
  if (language) {
    if (document.getElementById("languageSheet")) setLanguage(language.dataset.pickLang);
    else toast(`${language.dataset.pickLang} selected`);
    return;
  }

  const toggle = event.target.closest("[data-toggle]");
  if (toggle && !event.target.closest("[data-nav], [data-action]")) {
    const checked = toggle.getAttribute("aria-checked") !== "true";
    toggle.setAttribute("aria-checked", String(checked));
    toggle.classList.toggle("on", checked);
    toggle.classList.toggle("active", checked);
    return;
  }

  const download = event.target.closest("[data-download]");
  if (download) {
    simulateDownload(download);
    return;
  }

  const railLink = event.target.closest("[data-go]");
  if (railLink) {
    show(railLink.dataset.go);
    return;
  }

  const action = event.target.closest("[data-action]");
  if (action) {
    if (action.dataset.action === "toast") toast("Saved");
    else runAction(action.dataset.action, action);
    return;
  }

  const nav = event.target.closest("[data-nav]");
  if (nav) {
    if (nav.dataset.nav === "crossapp") show("crossapp");
    else show(nav.dataset.nav);
    return;
  }

  const back = event.target.closest("[data-back]");
  if (back) {
    goBack();
    return;
  }

  const toastTrigger = event.target.closest("[data-toast]");
  if (toastTrigger) toast(toastTrigger.dataset.toast, "info");
});

document.getElementById("prevBtn")?.addEventListener("click", () => {
  const index = order.indexOf(state.current);
  show(order[(index - 1 + order.length) % order.length]);
});

document.getElementById("nextBtn")?.addEventListener("click", () => {
  const index = order.indexOf(state.current);
  show(order[(index + 1) % order.length]);
});

document.getElementById("themeBtn")?.addEventListener("click", (event) => {
  state.theme = state.theme === "dark" ? "light" : "dark";
  document.documentElement.dataset.theme = state.theme;
  localStorage.setItem("gw-studio-theme", state.theme);
  event.currentTarget.setAttribute("aria-pressed", String(state.theme === "dark"));
  event.currentTarget.textContent = state.theme === "dark" ? "Light studio" : "Dark studio";
});

window.addEventListener("keydown", (event) => {
  if (event.key === "Escape") {
    closeModal();
    return;
  }
  if (event.target.matches("input, textarea")) return;
  if (event.key !== "ArrowLeft" && event.key !== "ArrowRight") return;
  const index = order.indexOf(state.current);
  const next = event.key === "ArrowRight" ? index + 1 : index - 1;
  show(order[(next + order.length) % order.length]);
});

window.addEventListener("popstate", () => {
  const id = location.hash.replace("#", "");
  if (byId.has(id)) show(id, { replace: true });
});

buildRail();
buildScreens();
document.documentElement.dataset.theme = state.theme;
const themeButton = document.getElementById("themeBtn");
if (themeButton) {
  themeButton.setAttribute("aria-pressed", String(state.theme === "dark"));
  themeButton.textContent = state.theme === "dark" ? "Light studio" : "Dark studio";
}

const fromHash = location.hash.replace("#", "");
show(byId.has(fromHash) ? fromHash : "home", { replace: true });
