package defpackage;

import androidx.lifecycle.w;
import androidx.lifecycle.w$c;
import androidx.lifecycle.w$e;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jb5 {
    public final nb5 a;
    public final w$c b;
    public final kl0 c;
    public final zu4 d;

    public jb5(nb5 nb5Var, w$c w_c, kl0 kl0Var) {
        nb5Var.getClass();
        w_c.getClass();
        kl0Var.getClass();
        this.a = nb5Var;
        this.b = w_c;
        this.c = kl0Var;
        this.d = new zu4();
    }

    public static final /* synthetic */ kl0 a(jb5 jb5Var) {
        return jb5Var.c;
    }

    public static final /* synthetic */ w$c b(jb5 jb5Var) {
        return jb5Var.b;
    }

    public static final /* synthetic */ nb5 c(jb5 jb5Var) {
        return jb5Var.a;
    }

    public static /* synthetic */ hb5 e(jb5 jb5Var, uh2 uh2Var, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = lb5.a.c(uh2Var);
        }
        return jb5Var.d(uh2Var, str);
    }

    public final hb5 d(uh2 uh2Var, String str) {
        hb5 hb5VarB;
        uh2Var.getClass();
        str.getClass();
        synchronized (this.d) {
            try {
                hb5VarB = c(this).b(str);
                if (uh2Var.a(hb5VarB)) {
                    if (b(this) instanceof w$e) {
                        w$e w_e = (w$e) b(this);
                        hb5VarB.getClass();
                        w_e.d(hb5VarB);
                    }
                    hb5VarB.getClass();
                } else {
                    e33 e33Var = new e33(a(this));
                    e33Var.c(w.c, str);
                    hb5VarB = kb5.a(b(this), uh2Var, e33Var);
                    c(this).d(str, hb5VarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hb5VarB;
    }
}
