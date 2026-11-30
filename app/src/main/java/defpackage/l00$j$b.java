package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l00$j$b implements Runnable {
    public Executor a;
    public boolean b = false;
    public final /* synthetic */ l00$j c;

    public l00$j$b(l00$j l00_j, Executor executor) {
        this.c = l00_j;
        this.a = executor;
    }

    public static /* synthetic */ void a(l00$j$b l00_j_b) {
        if (l00_j_b.b) {
            return;
        }
        hw3.i(l00_j_b.c.f.e == l00$i.REOPENING || l00_j_b.c.f.e == l00$i.REOPENING_QUIRK);
        boolean zF = l00_j_b.c.f();
        l00$j l00_j = l00_j_b.c;
        if (zF) {
            l00_j.f.K0(true);
        } else {
            l00_j.f.L0(true);
        }
    }

    public void b() {
        this.b = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.execute(new p00(this));
    }
}
