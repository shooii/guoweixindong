package defpackage;

import androidx.lifecycle.e;
import androidx.lifecycle.w$c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lb5 {
    public static final lb5 a = new lb5();

    public final kl0 a(ob5 ob5Var) {
        ob5Var.getClass();
        return ob5Var instanceof e ? ((e) ob5Var).r() : kl0$b.c;
    }

    public final w$c b(ob5 ob5Var) {
        ob5Var.getClass();
        return ob5Var instanceof e ? ((e) ob5Var).q() : vw0.b;
    }

    public final String c(uh2 uh2Var) {
        uh2Var.getClass();
        String strA = mb5.a(uh2Var);
        if (strA != null) {
            return "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strA);
        }
        xm5.a("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public final hb5 d() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
