package com.iflytek.sparkchain.core.chain.qa;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KnowBot$KnowBotEventImpl implements KnowBotEvent {
    final /* synthetic */ KnowBot this$0;
    String sid = "";
    int eventID = 0;
    String eventMsg = "";
    Object userContext = null;

    public KnowBot$KnowBotEventImpl(KnowBot knowBot) {
        this.this$0 = knowBot;
    }

    public void clear() {
        this.sid = "";
        this.eventID = 0;
        this.eventMsg = "";
        this.userContext = null;
    }

    @Override // com.iflytek.sparkchain.core.chain.qa.KnowBotEvent
    public int getEventID() {
        return this.eventID;
    }

    @Override // com.iflytek.sparkchain.core.chain.qa.KnowBotEvent
    public String getEventMsg() {
        return this.eventMsg;
    }

    @Override // com.iflytek.sparkchain.core.AgentBaseOutput
    public String getSid() {
        return this.sid;
    }

    @Override // com.iflytek.sparkchain.core.chain.qa.KnowBotEvent
    public Object getUserContext() {
        return this.userContext;
    }

    public void setEventID(int i) {
        this.eventID = i;
    }

    public void setEventMsg(String str) {
        this.eventMsg = str;
    }

    public void setSid(String str) {
        this.sid = str;
    }

    public void setUserContext(Object obj) {
        this.userContext = obj;
    }
}
