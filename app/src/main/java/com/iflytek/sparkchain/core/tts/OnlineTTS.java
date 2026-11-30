package com.iflytek.sparkchain.core.tts;

import com.iflytek.sparkchain.core.asr.RegionType;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class OnlineTTS extends TTS {
    public OnlineTTS(RegionType regionType, String str) {
        ((TTS) this).sid = onlineTTSCreateWithRegion(regionType.getValue(), str);
    }

    private native int onlineTTSCreate(String str);

    private native int onlineTTSCreateWithRegion(int i, String str);

    private native int setAue(int i, String str);

    private native int setAuf(int i, String str);

    private native int setSfl(int i, int i2);

    private native int setTte(int i, String str);

    public void aue(String str) {
        setAue(((TTS) this).sid, str);
    }

    public void auf(String str) {
        setAuf(((TTS) this).sid, str);
    }

    public int create(String str) {
        return onlineTTSCreate(str);
    }

    public void sfl(int i) {
        setSfl(((TTS) this).sid, i);
    }

    public void tte(String str) {
        setTte(((TTS) this).sid, str);
    }

    public OnlineTTS(String str) {
        super(str);
    }
}
