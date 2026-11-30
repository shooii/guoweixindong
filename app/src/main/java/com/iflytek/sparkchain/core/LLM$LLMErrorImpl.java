package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LLM$LLMErrorImpl implements LLMError {
    final /* synthetic */ LLM this$0;
    String sid = "";
    int errCode = 0;
    String errMsg = "";

    public LLM$LLMErrorImpl(LLM llm) {
        this.this$0 = llm;
    }

    public void clear() {
        this.sid = "";
        this.errCode = 0;
        this.errMsg = "";
    }

    @Override // com.iflytek.sparkchain.core.LLMError
    public int getErrCode() {
        return this.errCode;
    }

    @Override // com.iflytek.sparkchain.core.LLMError
    public String getErrMsg() {
        return this.errMsg;
    }

    @Override // com.iflytek.sparkchain.core.LLMBaseOutput
    public String getSid() {
        return this.sid;
    }

    public void setErrCode(int i) {
        this.errCode = i;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setSid(String str) {
        this.sid = str;
    }
}
