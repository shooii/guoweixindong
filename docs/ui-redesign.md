# 果为芯动 · UI 改版说明

## 目标
面向美国 / 西欧市场的翻译耳机 App 视觉升级：保留全部业务逻辑、资源 ID、绑定关系与多语言，只重构视觉层。

## 设计系统
| Token | Light | Night |
| --- | --- | --- |
| 画布 primary_background | `#FAF8F4` 暖瓷白 | `#121717` 石墨青 |
| 主色 primary_color | `#0E6E74` 深青 | `#128A90` |
| 按压态 | `#0A555A` | `#0A5F63` |
| 主文字 | `#1F1D24` | `#F5F7F6` |
| 次文字 | `#4A4752` | `#C9D2D1` |
| 弱文字 | `#6E6A73` | `#A9B4B3` |
| 卡片 / 浮层 | `#FFFDF9` | `#1C2323` |
| 选中导航 | `#0E6E74` | `#5FD3D8` |
| 成功 / 警示 / 错误 | `#18794E` / 琥珀 / `#C63F4D` | 同源加深 |

主色与耳机产品图标的青色统一，避免"青色硬件 + 靛蓝 UI"的割裂感；圆角 20dp、卡片 1dp 描边、8/16/24dp 间距节奏、关键控件 ≥48dp。

## 范围
- 46 个 app-owned 布局（首页 / AI / 我的、设备、面对面、同传、文本 / 拍照 / 离线、字幕、会议、设置、售后等）
- 14 个共享 drawable（卡片、输入框、按钮、弹窗、语言选择器、底部弹层）
- `values/colors.xml`、`values-night/colors.xml`

## 构建
```powershell
$env:JAVA_HOME="D:\android-build\tools\jdk-17.0.21.1+2"
$env:ANDROID_HOME="D:\android-build\sdk"
.\gradlew.bat :app:assembleDebug
```
产物：`app/build/outputs/apk/debug/app-debug.apk`

> 说明：仓库路径含中文，`gradle.properties` 已加入 `android.overridePathCheck=true`；wrapper 已回退到与 AGP 8.2.2 兼容的 Gradle 8.7。

## 已验证
- `assembleDebug` 成功（JDK 17 + SDK 36 + build-tools 36.0.0）
- 模拟器 Android 11（1080×2400 / 420dpi）安装运行
- 登录、面对面（双布局）、文本翻译、拍照翻译、多语言、设备列表、设置、录音历史、AI 会议、售后等页面逐一启动截图

## 已知限制
- Figma Make 的浏览器运行时无法渲染原生 APK，只能编辑源码；最终以 APK 为准
- 首次进入首页会弹出"选择对话模式"引导层，该层在无账号/无设备状态下不可关闭，属现有业务逻辑，未在本次改版中修改
