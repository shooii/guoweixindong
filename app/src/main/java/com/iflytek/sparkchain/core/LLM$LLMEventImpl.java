package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LLM$LLMEventImpl implements LLMEvent {
    final /* synthetic */ LLM this$0;
    String sid = "";
    int eventID = 0;
    String eventMsg = "";

    public LLM$LLMEventImpl(LLM llm) {
        this.this$0 = llm;
    }

    public void clear() {
        this.sid = "";
        this.eventID = 0;
        this.eventMsg = "";
    }

    @Override // com.iflytek.sparkchain.core.LLMEvent
    public int getEventID() {
        return this.eventID;
    }

    @Override // com.iflytek.sparkchain.core.LLMEvent
    public String getEventMsg() {
        return this.eventMsg;
    }

    @Override // com.iflytek.sparkchain.core.LLMBaseOutput
    public String getSid() {
        return this.sid;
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
}
