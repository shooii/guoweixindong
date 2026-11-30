package com.iflytek.sparkchain.core.tts;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class TTS$TTSError {
    private int code;
    private int engineType;
    private String errMsg;
    private String sid;
    final /* synthetic */ TTS this$0;

    public TTS$TTSError(TTS tts) {
        this.this$0 = tts;
    }

    public int getCode() {
        return this.code;
    }

    public int getEngineType() {
        return this.engineType;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public String getSid() {
        return this.sid;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setEngineType(int i) {
        this.engineType = i;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setSid(String str) {
        this.sid = str;
    }
}
