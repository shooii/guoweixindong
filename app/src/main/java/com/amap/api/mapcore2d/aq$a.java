package com.amap.api.mapcore2d;

import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class aq$a implements bz {
    final /* synthetic */ aq a;
    private by b;
    private Message c;
    private Runnable d;

    private aq$a(aq aqVar) {
        this.a = aqVar;
        this.b = null;
        this.c = null;
        this.d = null;
    }

    private void d() {
        this.b = null;
        this.c = null;
        this.d = null;
    }

    @Override // com.amap.api.mapcore2d.bz
    public void a(w wVar) {
        if (wVar == null || aq.a(this.a) == null) {
            return;
        }
        if (wVar.d() != Long.MIN_VALUE && wVar.c() != Long.MIN_VALUE) {
            this.a.a(wVar);
        } else {
            this.a.a(aq.a(this.a).h.b(wVar));
        }
    }

    public void b() {
        by byVar = this.b;
        if (byVar != null) {
            byVar.e();
        }
    }

    @Override // com.amap.api.mapcore2d.bz
    public void c() {
        Message message = this.c;
        if (message != null) {
            message.getTarget().sendMessage(this.c);
        }
        Runnable runnable = this.d;
        if (runnable != null) {
            runnable.run();
        }
        d();
        if (aq.a(this.a) == null || aq.a(this.a).d == null) {
            return;
        }
        aq.a(this.a).d.a = false;
    }

    public /* synthetic */ aq$a(aq aqVar, aq$1 aq_1) {
        this(aqVar);
    }

    public void a(w wVar, Message message, Runnable runnable, int i) {
        if (aq.a(this.a) != null) {
            aq.a(this.a).d.a = true;
            aq.a(this.a).h.m = wVar.g();
        }
        by byVarA = a(wVar, i);
        this.b = byVarA;
        this.c = message;
        this.d = runnable;
        if (byVarA != null) {
            byVarA.d();
        }
    }

    private by a(w wVar, int i) {
        int i2 = i < 500 ? 500 : i;
        try {
            return new by(i2, 10, aq.a(this.a).h.l, wVar, i2, this);
        } catch (Throwable th) {
            cm.a(th, "MapController", "makeTransTool");
            return null;
        }
    }

    public boolean a() {
        by byVar = this.b;
        if (byVar != null) {
            return byVar.f();
        }
        return false;
    }
}
