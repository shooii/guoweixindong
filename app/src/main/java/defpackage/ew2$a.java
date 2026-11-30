package defpackage;

import androidx.lifecycle.l;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ew2$a implements aj3 {
    public final l a;
    public final aj3 b;
    public int c = -1;

    public ew2$a(l lVar, aj3 aj3Var) {
        this.a = lVar;
        this.b = aj3Var;
    }

    public void a() {
        this.a.i(this);
    }

    public void b() {
        this.a.m(this);
    }

    @Override // defpackage.aj3
    public void onChanged(Object obj) {
        if (this.c != this.a.f()) {
            this.c = this.a.f();
            this.b.onChanged(obj);
        }
    }
}
