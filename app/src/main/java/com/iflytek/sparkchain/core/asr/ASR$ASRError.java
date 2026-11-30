package com.iflytek.sparkchain.core.asr;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ASR$ASRError {
    private int code;
    private String errMsg;
    private String sid;
    final /* synthetic */ ASR this$0;

    public ASR$ASRError(ASR asr) {
        this.this$0 = asr;
    }

    public int getCode() {
        return this.code;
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

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setSid(String str) {
        this.sid = str;
    }
}
