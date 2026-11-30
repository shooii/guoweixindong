package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class gy1 extends xn implements pa$f {
    public final cc0 F;
    public final Set G;
    public final Account H;

    public gy1(Context context, Looper looper, hy1 hy1Var, ky1 ky1Var, int i, cc0 cc0Var, fi0 fi0Var, tl3 tl3Var) {
        super(context, looper, hy1Var, ky1Var, i, fi0Var == null ? null : new xt5(fi0Var), tl3Var != null ? new bu5(tl3Var) : null, cc0Var.h());
        this.F = cc0Var;
        this.H = cc0Var.a();
        this.G = f0(cc0Var.c());
    }

    public final Set f0(Set set) {
        Set setE0 = e0(set);
        Iterator it = setE0.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                uk5.a("Expanding scopes is not permitted, use implied scopes instead");
                return null;
            }
        }
        return setE0;
    }

    @Override // defpackage.pa$f
    public Set i() {
        return f() ? this.G : Collections.EMPTY_SET;
    }

    @Override // defpackage.xn
    public final Account q() {
        return this.H;
    }

    @Override // defpackage.xn
    public Executor s() {
        return null;
    }

    @Override // defpackage.xn
    public final Set y() {
        return this.G;
    }

    public Set e0(Set set) {
        return set;
    }

    public gy1(Context context, Looper looper, int i, cc0 cc0Var, fi0 fi0Var, tl3 tl3Var) {
        this(context, looper, hy1.a(context), ky1.m(), i, cc0Var, (fi0) ew3.k(fi0Var), (tl3) ew3.k(tl3Var));
    }

    public gy1(Context context, Looper looper, int i, cc0 cc0Var, my1$a my1_a, my1$b my1_b) {
        this(context, looper, i, cc0Var, (fi0) my1_a, (tl3) my1_b);
    }
}
