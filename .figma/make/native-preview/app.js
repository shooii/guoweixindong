const screens = [...document.querySelectorAll(".screen")];
const links = [...document.querySelectorAll(".screen-link")];
const statusBar = document.getElementById("statusBar");
const stageTitle = document.getElementById("stageTitle");
const stageNote = document.getElementById("stageNote");
const specTitle = document.getElementById("specTitle");
const specList = document.getElementById("specList");

const specs = {
  splash: [
    "Porcelain canvas, centered mark, no spinner chrome",
    "Wordmark stays bilingual: 果为芯动 + GUOWEI XINDONG",
    "Maps to activity_splash / splash_background",
  ],
  login: [
    "One primary action; secondary is a quiet outline",
    "Fields share the 18dp radius, 54dp row height",
    "Maps to activity_login, text_color_hint, primary_color",
  ],
  home: [
    "Device hero first, then translation entries, then AI",
    "Entry rows use 42dp glyph + 2-line copy",
    "Maps to layout_fragment_home + layout_item_device",
  ],
  face: [
    "Two pickers mirror each other; swap sits on the axis",
    "48dp+ targets on both mic orbs",
    "Maps to activity_face_to_face(_2)",
  ],
  text: [
    "One large card, one divider, one primary CTA",
    "Language rows keep the chevron affordance",
    "Maps to activity_text_translation",
  ],
  photo: [
    "Camera-first: chrome recedes to black",
    "Focus frame uses the same primary teal",
    "Maps to activity_photo_translation",
  ],
  devices: [
    "Empty state replaces a blank screen",
    "One primary and one secondary action",
    "Maps to activity_device_list (empty container)",
  ],
  pairing: [
    "Radar rings, then a single found-device card",
    "Connect is inline and 40dp tall",
    "Maps to activity_device_add / layout_item_device",
  ],
  recordings: [
    "Play orb + title + language pair + duration",
    "Filters are pills, not tabs",
    "Maps to activity_audio_history",
  ],
  ai: [
    "Dark surface, single recording affordance",
    "Recent items reuse the recordings row",
    "Maps to layout_fragment_ai, activity_ai_meeting_list",
  ],
  settings: [
    "Legal links grouped, destructive action isolated",
    "Version row uses muted copy",
    "Maps to activity_setting",
  ],
  personal: [
    "Identity, membership, then account tools",
    "Membership card uses the primary gradient",
    "Maps to layout_fragment_personal",
  ],
};

let current = "home";

function show(id) {
  const target = screens.find((s) => s.dataset.screen === id) || screens[0];
  current = target.dataset.screen;

  screens.forEach((s) => s.classList.toggle("active", s === target));
  links.forEach((l) => l.setAttribute("aria-current", String(l.dataset.go === current)));

  const dark = target.classList.contains("tone-dark");
  statusBar.classList.toggle("tone-dark", dark);
  statusBar.classList.toggle("tone-light", !dark);
  target.querySelector(".home-indicator")?.style.setProperty("color", dark ? "#f5f7f6" : "#1f1d24");

  stageTitle.textContent = target.dataset.title || "";
  stageNote.textContent = target.dataset.note || "";
  specTitle.textContent = target.dataset.title || "";
  specList.innerHTML = (specs[current] || []).map((line) => `<li>${line}</li>`).join("");

  history.replaceState(null, "", `#${current}`);
}

links.forEach((link) => link.addEventListener("click", () => show(link.dataset.go)));

const order = links.map((l) => l.dataset.go);

document.getElementById("prevBtn").addEventListener("click", () => {
  const i = order.indexOf(current);
  show(order[(i - 1 + order.length) % order.length]);
});

document.getElementById("nextBtn").addEventListener("click", () => {
  const i = order.indexOf(current);
  show(order[(i + 1) % order.length]);
});

document.getElementById("themeBtn").addEventListener("click", (event) => {
  const dark = document.documentElement.dataset.theme === "dark";
  document.documentElement.dataset.theme = dark ? "light" : "dark";
  event.currentTarget.setAttribute("aria-pressed", String(!dark));
  event.currentTarget.textContent = dark ? "Dark studio" : "Light studio";
});

window.addEventListener("keydown", (event) => {
  if (event.key !== "ArrowLeft" && event.key !== "ArrowRight") return;
  const i = order.indexOf(current);
  const next = event.key === "ArrowRight" ? i + 1 : i - 1;
  show(order[(next + order.length) % order.length]);
});

const fromHash = location.hash.replace("#", "");
show(specs[fromHash] ? fromHash : "home");
