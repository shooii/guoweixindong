package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class hi3 implements ti3 {
    public static int a() {
        return sq1.a();
    }

    public static hi3 b(ti3... ti3VarArr) {
        Objects.requireNonNull(ti3VarArr, "sources is null");
        if (ti3VarArr.length == 0) {
            return f();
        }
        return ti3VarArr.length == 1 ? q(ti3VarArr[0]) : ca4.k(new ii3(g(ti3VarArr), iw1.a(), a(), e91.BOUNDARY));
    }

    public static hi3 c(qi3 qi3Var) {
        Objects.requireNonNull(qi3Var, "source is null");
        return ca4.k(new ji3(qi3Var));
    }

    public static hi3 f() {
        return ca4.k(li3.a);
    }

    public static hi3 g(Object... objArr) {
        Objects.requireNonNull(objArr, "items is null");
        if (objArr.length == 0) {
            return f();
        }
        return objArr.length == 1 ? h(objArr[0]) : ca4.k(new mi3(objArr));
    }

    public static hi3 h(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return ca4.k(new oi3(obj));
    }

    public static hi3 i() {
        return ca4.k(pi3.a);
    }

    public static hi3 o(long j, TimeUnit timeUnit, zc4 zc4Var) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(zc4Var, "scheduler is null");
        return ca4.k(new wi3(Math.max(j, 0L), timeUnit, zc4Var));
    }

    public static hi3 q(ti3 ti3Var) {
        Objects.requireNonNull(ti3Var, "source is null");
        return ti3Var instanceof hi3 ? ca4.k((hi3) ti3Var) : ca4.k(new ni3(ti3Var));
    }

    public final hi3 d() {
        return e(iw1.a());
    }

    public final hi3 e(vv1 vv1Var) {
        Objects.requireNonNull(vv1Var, "keySelector is null");
        return ca4.k(new ki3(this, vv1Var, i63.a()));
    }

    public final ei0 j() {
        return ca4.j(new ri3(this));
    }

    public final hi3 k() {
        return j().r();
    }

    public final hi3 l(Object obj) {
        return b(h(obj), this);
    }

    public final hi3 m(zc4 zc4Var) {
        Objects.requireNonNull(zc4Var, "scheduler is null");
        return ca4.k(new ui3(this, zc4Var));
    }

    public final hi3 n(long j) {
        if (j >= 0) {
            return ca4.k(new vi3(this, j));
        }
        fi3.a("count >= 0 required but it was ", j);
        return null;
    }

    public final hi3 p(zc4 zc4Var) {
        Objects.requireNonNull(zc4Var, "scheduler is null");
        return ca4.k(new yi3(this, zc4Var));
    }
}
