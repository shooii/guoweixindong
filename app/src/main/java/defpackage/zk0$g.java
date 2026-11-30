package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class zk0$g implements yr2$c {
    public final /* synthetic */ zk0 a;

    public zk0$g(zk0 zk0Var) {
        this.a = zk0Var;
    }

    @Override // defpackage.yr2$c
    public /* bridge */ /* synthetic */ void a(yr2 yr2Var, b53 b53Var) {
        b(yr2Var, (fx4) b53Var);
    }

    public void b(yr2 yr2Var, fx4 fx4Var) {
        String strM = fx4Var.m();
        yr2Var.builder().d(strM);
        if (zk0.l(this.a).isEmpty()) {
            return;
        }
        yr2Var.length();
        strM.length();
        Iterator it = zk0.l(this.a).iterator();
        if (it.hasNext()) {
            ch5.a(it.next());
            throw null;
        }
    }
}
