package cn.jiguang.commons.p004f;

import cn.jiguang.commons.y.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$a implements Runnable {
    final /* synthetic */ f a;
    final /* synthetic */ e b;

    public e$a(e eVar, f fVar) {
        this.b = eVar;
        this.a = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z = e.a(this.b).get();
        e eVar = this.b;
        if (z) {
            e.a(eVar).set(false);
        } else {
            Object obj = eVar.d.get();
            if (obj == null) {
                this.b.f();
                obj = this.b.d.get();
            }
            if (obj != null) {
                this.a.a(obj);
                if (!a.a(e.c(this.b), this.b.g.get(), this.b.j) || a.a(e.c(this.b), this.b.g.get(), this.b.j, new e$a$a(this))) {
                    return;
                }
            } else {
                cn.jiguang.commons.w.a.a(e.c(this.b), "no cached config, loading from network");
            }
        }
        e.a(this.b, this.a);
    }
}
