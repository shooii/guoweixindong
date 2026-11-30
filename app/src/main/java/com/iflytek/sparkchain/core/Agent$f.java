package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Agent$f implements AgentSyncOutput {
    final /* synthetic */ Agent a;

    private Agent$f(Agent agent) {
        this.a = agent;
    }

    @Override // com.iflytek.sparkchain.core.AgentError
    public int getErrCode() {
        return Agent.access$200(this.a).getErrCode();
    }

    @Override // com.iflytek.sparkchain.core.AgentError
    public String getErrMsg() {
        return Agent.access$200(this.a).getErrMsg();
    }

    @Override // com.iflytek.sparkchain.core.AgentResult
    public String getRequest() {
        return Agent.access$300(this.a).getRequest();
    }

    @Override // com.iflytek.sparkchain.core.AgentResult
    public String getResponse() {
        return Agent.access$300(this.a).getResponse();
    }

    @Override // com.iflytek.sparkchain.core.AgentBaseOutput
    public String getSid() {
        return Agent.access$100(this.a).getSid();
    }

    public /* synthetic */ Agent$f(Agent agent, Agent$a agent$a) {
        this(agent);
    }
}
