package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sm2 {
    public static final sm2$c d = g(false, -9223372036854775807L);
    public static final sm2$c e = g(true, -9223372036854775807L);
    public static final sm2$c f = new sm2$c(2, -9223372036854775807L, null);
    public static final sm2$c g = new sm2$c(3, -9223372036854775807L, null);
    public final d54 a;
    public sm2$d b;
    public IOException c;

    public sm2(String str) {
        this(d54.j(f85.P0("ExoPlayer:Loader:" + str), new rm2()));
    }

    public static /* synthetic */ sm2$d a(sm2 sm2Var) {
        return sm2Var.b;
    }

    public static /* synthetic */ sm2$d b(sm2 sm2Var, sm2$d sm2_d) {
        sm2Var.b = sm2_d;
        return sm2_d;
    }

    public static /* synthetic */ IOException c(sm2 sm2Var, IOException iOException) {
        sm2Var.c = iOException;
        return iOException;
    }

    public static /* synthetic */ d54 d(sm2 sm2Var) {
        return sm2Var.a;
    }

    public static sm2$c g(boolean z, long j) {
        return new sm2$c(z ? 1 : 0, j, null);
    }

    public void e() {
        ((sm2$d) fw3.n(this.b)).a(false);
    }

    public void f() {
        this.c = null;
    }

    public boolean h() {
        return this.c != null;
    }

    public boolean i() {
        return this.b != null;
    }

    public void j(int i) throws IOException {
        IOException iOException = this.c;
        if (iOException != null) {
            throw iOException;
        }
        sm2$d sm2_d = this.b;
        if (sm2_d != null) {
            if (i == Integer.MIN_VALUE) {
                i = sm2_d.a;
            }
            sm2_d.e(i);
        }
    }

    public void k(sm2$f sm2_f) {
        sm2$d sm2_d = this.b;
        if (sm2_d != null) {
            sm2_d.a(true);
        }
        if (sm2_f != null) {
            this.a.execute(new sm2$g(sm2_f));
        }
        this.a.release();
    }

    public long l(sm2$e sm2_e, sm2$b sm2_b, int i) {
        Looper looper = (Looper) fw3.n(Looper.myLooper());
        this.c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new sm2$d(this, looper, sm2_e, sm2_b, i, jElapsedRealtime).f(0L);
        return jElapsedRealtime;
    }

    public sm2(d54 d54Var) {
        this.a = d54Var;
    }
}
