package com.iflytek.sparkchain.core;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Embedding$EmbeddingOutputImpl implements EmbeddingOutput {
    int errCode;
    String errMsg;
    String raw;
    ArrayList<Float> resultArray;
    String sid;
    final /* synthetic */ Embedding this$0;

    public Embedding$EmbeddingOutputImpl(Embedding embedding) {
        this.this$0 = embedding;
    }

    @Override // com.iflytek.sparkchain.core.EmbeddingOutput
    public int getErrCode() {
        return this.errCode;
    }

    @Override // com.iflytek.sparkchain.core.EmbeddingOutput
    public String getErrMsg() {
        return this.errMsg;
    }

    @Override // com.iflytek.sparkchain.core.EmbeddingOutput
    public String getRaw() {
        return this.raw;
    }

    @Override // com.iflytek.sparkchain.core.EmbeddingOutput
    public ArrayList<Float> getResultArray() {
        return this.resultArray;
    }

    @Override // com.iflytek.sparkchain.core.EmbeddingOutput
    public String getSid() {
        return this.sid;
    }

    public void setErrCode(int i) {
        this.errCode = i;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setRaw(String str) {
        this.raw = str;
    }

    public void setResultArray(ArrayList<Float> arrayList) {
        this.resultArray = arrayList;
    }

    public void setSid(String str) {
        this.sid = str;
    }
}
