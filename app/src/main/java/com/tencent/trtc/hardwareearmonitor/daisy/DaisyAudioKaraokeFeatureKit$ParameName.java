package com.tencent.trtc.hardwareearmonitor.daisy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum DaisyAudioKaraokeFeatureKit$ParameName {
    CMD_SET_AUDIO_EFFECT_MODE_BASE("Karaoke_reverb_mode="),
    CMD_SET_VOCAL_VOLUME_BASE("Karaoke_volume="),
    CMD_SET_VOCAL_EQUALIZER_MODE("Karaoke_eq_mode=");

    private String mParameName;

    DaisyAudioKaraokeFeatureKit$ParameName(String str) {
        this.mParameName = str;
    }

    public final String getParameName() {
        return this.mParameName;
    }
}
