package com.iflytek.sparkchain.core.ast;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AST$ASTTtsResult {
    private byte[] audio;
    private String engine;
    private String lang;
    private int len;
    private String rawResult;
    private int status;
    final /* synthetic */ AST this$0;

    public AST$ASTTtsResult(AST ast) {
        this.this$0 = ast;
    }

    public byte[] getAudio() {
        return this.audio;
    }

    public String getEngine() {
        return this.engine;
    }

    public String getLang() {
        return this.lang;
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

    public void setAudio(byte[] bArr) {
        this.audio = bArr;
    }

    public void setEngine(String str) {
        this.engine = str;
    }

    public void setLang(String str) {
        this.lang = str;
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
}
