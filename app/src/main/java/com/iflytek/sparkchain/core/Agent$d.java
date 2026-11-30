package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Agent$d implements AgentEvent {
    private int a = 0;
    private String b = "";
    final /* synthetic */ Agent c;

    public Agent$d(Agent agent) {
        this.c = agent;
    }

    public void a() {
        this.a = 0;
        this.b = "";
    }

    @Override // com.iflytek.sparkchain.core.AgentEvent
    public int getEventID() {
        return this.a;
    }

    @Override // com.iflytek.sparkchain.core.AgentEvent
    public String getEventMsg() {
        return this.b;
    }

    @Override // com.iflytek.sparkchain.core.AgentBaseOutput
    public String getSid() {
        return Agent.access$100(this.c).getSid();
    }

    public Agent$d a(String str) {
        this.b = str;
        return this;
    }

    public Agent$d a(int i) {
        this.a = i;
        return this;
    }
}
