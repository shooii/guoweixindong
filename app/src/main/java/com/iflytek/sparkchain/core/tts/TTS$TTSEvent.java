package com.iflytek.sparkchain.core.tts;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TTS$TTSEvent {
    private int engineType;
    private String phoneme;
    private String progressLen;
    private String progressPoi;
    private String sid;
    final /* synthetic */ TTS this$0;
    private int type;

    public TTS$TTSEvent(TTS tts) {
        this.this$0 = tts;
    }

    public int getEngineType() {
        return this.engineType;
    }

    public String getPhoneme() {
        return this.phoneme;
    }

    public String getProgressLen() {
        return this.progressLen;
    }

    public String getProgressPoi() {
        return this.progressPoi;
    }

    public String getSid() {
        return this.sid;
    }

    public int getType() {
        return this.type;
    }

    public void setEngineType(int i) {
        this.engineType = i;
    }

    public void setPhoneme(String str) {
        this.phoneme = str;
    }

    public void setProgressLen(String str) {
        this.progressLen = str;
    }

    public void setProgressPoi(String str) {
        this.progressPoi = str;
    }

    public void setSid(String str) {
        this.sid = str;
    }

    public void setType(int i) {
        this.type = i;
    }
}
