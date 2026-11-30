package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Agent$a implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Agent b;

    public Agent$a(Agent agent, String str) {
        this.b = agent;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.agentRun(this.a);
    }
}
