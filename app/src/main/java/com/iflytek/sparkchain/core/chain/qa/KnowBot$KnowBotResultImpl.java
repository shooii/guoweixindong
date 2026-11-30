package com.iflytek.sparkchain.core.chain.qa;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KnowBot$KnowBotResultImpl implements KnowBotResult {
    final /* synthetic */ KnowBot this$0;
    String sid = "";
    String result = "";
    int status = 0;
    String msg = "";
    Object userContext = null;

    public KnowBot$KnowBotResultImpl(KnowBot knowBot) {
        this.this$0 = knowBot;
    }

    public void clear() {
        this.sid = "";
        this.result = "";
        this.status = 0;
        this.msg = "";
        this.userContext = null;
    }

    @Override // com.iflytek.sparkchain.core.chain.qa.KnowBotResult
    public String getMsg() {
        return this.msg;
    }

    @Override // com.iflytek.sparkchain.core.chain.qa.KnowBotResult
    public String getResult() {
        return this.result;
    }

    @Override // com.iflytek.sparkchain.core.AgentBaseOutput
    public String getSid() {
        return this.sid;
    }

    @Override // com.iflytek.sparkchain.core.chain.qa.KnowBotResult
    public int getStatus() {
        return this.status;
    }

    @Override // com.iflytek.sparkchain.core.chain.qa.KnowBotResult
    public Object getUserContext() {
        return this.userContext;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public void setSid(String str) {
        this.sid = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setUserContext(Object obj) {
        this.userContext = obj;
    }
}
