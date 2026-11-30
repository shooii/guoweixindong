package com.iflytek.sparkchain.core.vc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class VC$VCResult {
    private String assetId;
    private byte[] audio;
    private String key;
    private int len;
    private String rawResult;
    private int status;
    private String taskId;
    private VC$TextSeg[] textSegs;
    final /* synthetic */ VC this$0;
    private String token;

    public VC$VCResult(VC vc) {
        this.this$0 = vc;
    }

    public String getAssetId() {
        return this.assetId;
    }

    public byte[] getAudio() {
        return this.audio;
    }

    public String getKey() {
        return this.key;
    }

    public int getLen() {
        return this.len;
    }

    public String getRawResult() {
        return this.rawResult;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public VC$TextSeg[] getTextSegs() {
        return this.textSegs;
    }

    public String getToken() {
        return this.token;
    }

    public void setAssetId(String str) {
        this.assetId = str;
    }

    public void setAudio(byte[] bArr) {
        this.audio = bArr;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setLen(int i) {
        this.len = i;
    }

    public void setRawResult(String str) {
        this.rawResult = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setTextSegs(VC$TextSeg[] vC$TextSegArr) {
        this.textSegs = vC$TextSegArr;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
