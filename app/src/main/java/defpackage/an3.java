package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class an3 extends Thread {
    public final ao a;
    public final jm3 b;
    public final lm3 c;
    public final Handler d;

    public an3(String str, ao aoVar, jm3 jm3Var, lm3 lm3Var) {
        super(str);
        this.d = new Handler(Looper.getMainLooper());
        this.a = aoVar;
        this.b = jm3Var;
        this.c = lm3Var;
    }

    public static /* synthetic */ void a(jm3 jm3Var, int i, String str) {
        jm3Var.onError(i, str);
    }

    public static /* synthetic */ void b(an3 an3Var, lm3 lm3Var) {
        lm3Var.a(an3Var.getId());
    }

    public void c(int i) {
        d(i, z81.a(i));
    }

    public void d(int i, String str) {
        jm3 jm3Var = this.b;
        if (jm3Var != null) {
            this.d.post(new zm3(jm3Var, i, str));
        }
    }

    public void e() {
        lm3 lm3Var = this.c;
        if (lm3Var == null) {
            return;
        }
        this.d.post(new ym3(this, lm3Var));
    }
}
