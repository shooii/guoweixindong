package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LLM$LLMOutputImpl implements LLMOutput {
    byte[] bytes;
    final /* synthetic */ LLM this$0;
    String sid = "";
    String role = "";
    String content = "";
    String reasoningContent = "";
    String raw = "";
    String functionCall = "";
    int status = 0;
    int completionTokens = 0;
    int promptTokens = 0;
    int totalTokens = 0;
    int errCode = 0;
    String errMsg = "";

    public LLM$LLMOutputImpl(LLM llm) {
        this.this$0 = llm;
    }

    public void appendContent(String str) {
        this.content += str;
    }

    public void clear() {
        this.sid = "";
        this.role = "";
        this.content = "";
        this.reasoningContent = "";
        this.raw = "";
        this.functionCall = "";
        this.status = 0;
        this.completionTokens = 0;
        this.promptTokens = 0;
        this.totalTokens = 0;
        this.errCode = 0;
        this.errMsg = "";
    }

    @Override // com.iflytek.sparkchain.core.LLMResult
    public int getCompletionTokens() {
        return this.completionTokens;
    }

    @Override // com.iflytek.sparkchain.core.LLMResult
    public String getContent() {
        return this.content;
    }

    @Override // com.iflytek.sparkchain.core.LLMError
    public int getErrCode() {
        return this.errCode;
    }

    @Override // com.iflytek.sparkchain.core.LLMError
    public String getErrMsg() {
        return this.errMsg;
    }

    @Override // com.iflytek.sparkchain.core.LLMResult
    public String getFunctionCall() {
        return this.functionCall;
    }

    @Override // com.iflytek.sparkchain.core.LLMResult
    public byte[] getImage() {
        return this.bytes;
    }

    @Override // com.iflytek.sparkchain.core.LLMResult
    public int getPromptTokens() {
        return this.promptTokens;
    }

    @Override // com.iflytek.sparkchain.core.LLMResult
    public String getRaw() {
        return this.raw;
    }

    @Override // com.iflytek.sparkchain.core.LLMResult
    public String getReasoningContent() {
        return this.reasoningContent;
    }

    @Override // com.iflytek.sparkchain.core.LLMResult
    public String getRole() {
        return this.role;
    }

    @Override // com.iflytek.sparkchain.core.LLMBaseOutput
    public String getSid() {
        return this.sid;
    }

    @Override // com.iflytek.sparkchain.core.LLMResult
    public int getStatus() {
        return this.status;
    }

    @Override // com.iflytek.sparkchain.core.LLMResult
    public int getTotalTokens() {
        return this.totalTokens;
    }

    public void setCompletionTokens(int i) {
        this.completionTokens = i;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setErrCode(int i) {
        this.errCode = i;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setFunctionCall(String str) {
        this.functionCall = str;
    }

    public void setPromptTokens(int i) {
        this.promptTokens = i;
    }

    public void setRaw(String str) {
        this.raw = str;
    }

    public void setReasoningContent(String str) {
        this.reasoningContent = str;
    }

    public void setRole(String str) {
        this.role = str;
    }

    public void setSid(String str) {
        this.sid = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTotalTokens(int i) {
        this.totalTokens = i;
    }
}
