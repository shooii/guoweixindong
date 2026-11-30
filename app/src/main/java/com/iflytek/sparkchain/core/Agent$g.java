package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Agent$g implements PluginResult {
    private String a = "";
    private String b = "";
    private String c = "";
    final /* synthetic */ Agent d;

    public Agent$g(Agent agent) {
        this.d = agent;
    }

    public Agent$g a(String str) {
        this.a = str;
        return this;
    }

    public Agent$g b(String str) {
        this.b = str;
        return this;
    }

    public Agent$g c(String str) {
        this.c = str;
        return this;
    }

    @Override // com.iflytek.sparkchain.core.PluginResult
    public String getName() {
        return this.a;
    }

    @Override // com.iflytek.sparkchain.core.PluginResult
    public String getRequest() {
        return this.b;
    }

    @Override // com.iflytek.sparkchain.core.PluginResult
    public String getResponse() {
        return this.c;
    }
}
