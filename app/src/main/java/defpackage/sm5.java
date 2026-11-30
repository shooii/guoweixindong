package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sm5 {
    public static volatile sm5 g;
    public static Object h = new Object();
    public long c;
    public go5 d;
    public go5 f = new go5();
    public rm5 a = new rm5();
    public tm5 b = new tm5();
    public om5 e = new om5();

    public static sm5 a() {
        if (g == null) {
            synchronized (h) {
                try {
                    if (g == null) {
                        g = new sm5();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return g;
    }

    public final um5 b(sm5$a sm5_a) {
        um5 um5Var = null;
        if (sm5_a == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        go5 go5Var = this.d;
        if (go5Var != null && sm5_a.a.a(go5Var) < 10.0d) {
            return null;
        }
        rm5$a rm5_aA = this.a.a(sm5_a.a, sm5_a.j, sm5_a.g, sm5_a.h, sm5_a.i);
        List listA = this.b.a(sm5_a.a, sm5_a.b, sm5_a.e, sm5_a.d, jCurrentTimeMillis);
        if (rm5_aA != null || listA != null) {
            vn5.a(this.f, sm5_a.a, sm5_a.f, jCurrentTimeMillis);
            um5Var = new um5(0, this.e.f(this.f, rm5_aA, sm5_a.c, listA));
        }
        this.d = sm5_a.a;
        this.c = jElapsedRealtime;
        return um5Var;
    }
}
