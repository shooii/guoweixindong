package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class k43 {
    public static k43 d;
    public int a = 0;
    public long b = 0;
    public m3 c = null;

    public static /* bridge */ /* synthetic */ long a(k43 k43Var) {
        return k43Var.b;
    }

    public static /* bridge */ /* synthetic */ int b(k43 k43Var) {
        return k43Var.a;
    }

    public static /* bridge */ /* synthetic */ void c(k43 k43Var, long j) {
        k43Var.b = j;
    }

    public static /* bridge */ /* synthetic */ void d(k43 k43Var, int i) {
        k43Var.a = i;
    }

    public static synchronized k43 e() {
        k43 k43Var;
        k43Var = d;
        if (k43Var == null) {
            k43Var = new k43();
            d = k43Var;
        }
        return k43Var;
    }

    public void f(Context context) {
        m3 m3Var = new m3(new k43$a(this, context));
        this.c = m3Var;
        m3Var.p();
    }

    public void g() {
        m3 m3Var = this.c;
        if (m3Var != null) {
            m3Var.q();
            this.c = null;
        }
    }
}
