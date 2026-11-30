package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LLM$LLMBaseOutputImpl implements LLMBaseOutput {
    String sid = "";
    final /* synthetic */ LLM this$0;

    public LLM$LLMBaseOutputImpl(LLM llm) {
        this.this$0 = llm;
    }

    public void clear() {
        this.sid = "";
    }

    @Override // com.iflytek.sparkchain.core.LLMBaseOutput
    public String getSid() {
        return this.sid;
    }

    public LLM$LLMBaseOutputImpl setSid(String str) {
        this.sid = str;
        return this;
    }
}
