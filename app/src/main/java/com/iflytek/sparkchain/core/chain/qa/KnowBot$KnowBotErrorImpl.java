package com.iflytek.sparkchain.core.chain.qa;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KnowBot$KnowBotErrorImpl implements KnowBotError {
    final /* synthetic */ KnowBot this$0;
    String sid = "";
    int errCode = 0;
    String errMsg = "";
    Object userContext = null;

    public KnowBot$KnowBotErrorImpl(KnowBot knowBot) {
        this.this$0 = knowBot;
    }

    public void clear() {
        this.sid = "";
        this.errCode = 0;
        this.errMsg = "";
        this.userContext = null;
    }

    @Override // com.iflytek.sparkchain.core.chain.qa.KnowBotError
    public int getErrCode() {
        return this.errCode;
    }

    @Override // com.iflytek.sparkchain.core.chain.qa.KnowBotError
    public String getErrMsg() {
        return this.errMsg;
    }

    @Override // com.iflytek.sparkchain.core.AgentBaseOutput
    public String getSid() {
        return this.sid;
    }

    @Override // com.iflytek.sparkchain.core.chain.qa.KnowBotError
    public Object getUserContext() {
        return this.userContext;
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

    public void setUserContext(int i) {
        this.userContext = Integer.valueOf(i);
    }
}
