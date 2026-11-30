package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class q91$a {
    public final q91$a a(String str, int i) {
        e().put(str, String.valueOf(i));
        return this;
    }

    public final q91$a b(String str, long j) {
        e().put(str, String.valueOf(j));
        return this;
    }

    public final q91$a c(String str, String str2) {
        e().put(str, str2);
        return this;
    }

    public abstract q91 d();

    public abstract Map e();

    public abstract q91$a f(Map map);

    public abstract q91$a g(Integer num);

    public abstract q91$a h(c81 c81Var);

    public abstract q91$a i(long j);

    public abstract q91$a j(String str);

    public abstract q91$a k(long j);
}
