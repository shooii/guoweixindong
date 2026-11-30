package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SpokenLanguageIdentificationKt {
    public static final SpokenLanguageIdentificationConfig getSpokenLanguageIdentificationConfig(int i, int i2) {
        if (i == 0) {
            return new SpokenLanguageIdentificationConfig(new SpokenLanguageIdentificationWhisperConfig("sherpa-onnx-whisper-tiny/tiny-encoder.int8.onnx", "sherpa-onnx-whisper-tiny/tiny-decoder.int8.onnx", 0, 4, null), i2, true, null, 8, null);
        }
        if (i != 1) {
            return null;
        }
        return new SpokenLanguageIdentificationConfig(new SpokenLanguageIdentificationWhisperConfig("sherpa-onnx-whisper-base/base-encoder.int8.onnx", "sherpa-onnx-whisper-base/base-decoder.int8.onnx", 0, 4, null), 1, true, null, 8, null);
    }

    public static /* synthetic */ SpokenLanguageIdentificationConfig getSpokenLanguageIdentificationConfig$default(int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        return getSpokenLanguageIdentificationConfig(i, i2);
    }
}
