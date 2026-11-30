# 比特灵动_1.0.58.apk 原生库（.so）完整导出

- 来源 APK：`比特灵动_1.0.58.apk`
- SHA-256：`9af2e9ec37b9c26e5a45cbd3dbc3ebc9ea9180f6aa2ec522bbbbfc6066f1d525`
- 包名：`net.bitdynamic.bitdynamicapp`（versionName 1.0.58 / versionCode 71）
- 提取路径：APK 内 `lib/<ABI>/*.so`

## 数量与体积

| ABI | 数量 | 说明 |
|---|---|---|
| `arm64-v8a` | 34 | 含完整离线大模型栈 |
| `armeabi-v7a` | 27 | 缺 7 个（见下） |
| **合计** | **61** | 约 126 MB |

**仅 arm64-v8a 提供（7 个）**：`libggml.so`、`libggml-base.so`、`libggml-cpu.so`、`libllama.so`、`libllama-common.so`、`liboffline_translation.so`、`libjutils.so`
→ 即**离线大模型/离线翻译仅支持 arm64**，32 位设备无此能力。无「仅 v7a 有」的库。

## 按功能分类

### 1. 端侧大模型 / 离线翻译（arm64 only）
- `libggml.so` / `libggml-base.so` / `libggml-cpu.so`（ggml 张量计算后端）
- `libllama.so` / `libllama-common.so`（llama.cpp 推理）
- `liboffline_translation.so`（离线翻译 JNI 封装）

### 2. 语音识别
- `libsherpa-onnx-c-api.so` / `libsherpa-onnx-cxx-api.so` / `libsherpa-onnx-jni.so`（sherpa-onnx，本地 ASR）
- `libonnxruntime.so`（ONNX Runtime，约 20.7MB / 14.3MB）

### 3. 微软语音（Azure Speech SDK）
- `libMicrosoft.CognitiveServices.Speech.core.so`
- `...extension.audio.sys.so` / `...extension.codec.so` / `...extension.silk_codec.so`
- `...extension.kws.so` / `...extension.kws.ort.so`（关键词唤醒）
- `...java.bindings.so`

### 4. 腾讯音视频（TRTC / liteav）
- `libliteavsdk.so`（约 11.4MB / 7.0MB）
- `libtxffmpeg.so` / `libtxsoundtouch.so`

### 5. 音频编解码
- `libaudio_codec_jni.so`、`libjl_opus.so`、`libjl_speex.so`、`libst_opus.so`、`libst_speex.so`
- `libcbuf.so`、`libjutils.so`（arm64 only）

### 6. 科大讯飞星火
- `libSparkChain.so`、`libspark.so`

### 7. 扫码 / 图像
- `libbarhopper_v3.so`（MLKit 条码识别）、`libimage_processing_util_jni.so`

### 8. 系统与第三方
- `libsurface_util_jni.so`（录屏/屏幕捕获辅助）
- `libBugly_Native.so`（腾讯 Bugly 崩溃上报）、`libumeng-spy.so`（友盟统计）

## 文件

- `lib/arm64-v8a/`：34 个
- `lib/armeabi-v7a/`：27 个
- `so清单.csv`：ABI / 文件名 / 字节数

## 说明

- 这些是**编译后的二进制**，不含源码；Java 侧只能看到 JNI 声明，算法不在此。
- 未做脱壳/反汇编处理，保持 APK 原样提取。
- 如需在 Flutter 中复用，需 `flutter build` 打包进 `android/app/src/main/jniLibs/<ABI>/` 并通过 FFI/Platform Channel 调用。
