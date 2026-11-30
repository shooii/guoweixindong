package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Agent$e implements AgentResult {
    private String a = "";
    private String b = "";
    final /* synthetic */ Agent c;

    public Agent$e(Agent agent) {
        this.c = agent;
    }

    public void a() {
        this.a = "";
        this.b = "";
    }

    public Agent$e b(String str) {
        this.b = str;
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AgentResult
    public String getRequest() {
        return this.a;
    }

    @Override // com.iflytek.sparkchain.core.AgentResult
    public String getResponse() {
        return this.b;
    }

    @Override // com.iflytek.sparkchain.core.AgentBaseOutput
    public String getSid() {
        return Agent.access$100(this.c).getSid();
    }

    public Agent$e a(String str) {
        this.a = str;
        return this;
    }
}
