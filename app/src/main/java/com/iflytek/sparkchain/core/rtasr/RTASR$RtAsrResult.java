package com.iflytek.sparkchain.core.rtasr;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RTASR$RtAsrResult {
    private String OstContextId;
    private String data;
    private String rawResult;
    private String sid;
    private int status;
    final /* synthetic */ RTASR this$0;
    private RTASR$RtTransResult transResult;

    public RTASR$RtAsrResult(RTASR rtasr) {
        this.this$0 = rtasr;
    }

    public String getData() {
        return this.data;
    }

    public String getOstContextId() {
        return this.OstContextId;
    }

    public String getRawResult() {
        return this.rawResult;
    }

    public String getSid() {
        return this.sid;
    }

    public int getStatus() {
        return this.status;
    }

    public RTASR$RtTransResult getTransResult() {
        return this.transResult;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setOstContextId(String str) {
        this.OstContextId = str;
    }

    public void setRawResult(String str) {
        this.rawResult = str;
    }

    public void setSid(String str) {
        this.sid = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTransResult(RTASR$RtTransResult rTASR$RtTransResult) {
        this.transResult = rTASR$RtTransResult;
    }
}
