package defpackage;

import java.io.Serializable;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class dn3 implements Serializable {
    private static final long serialVersionUID = 0;

    public static <T> dn3 absent() {
        return f0.withType();
    }

    public static <T> dn3 fromNullable(@CheckForNull T t) {
        return t == null ? absent() : new sw3(t);
    }

    public static <T> dn3 of(T t) {
        return new sw3(fw3.n(t));
    }

    public static <T> Iterable<T> presentInstances(Iterable<? extends dn3> iterable) {
        fw3.n(iterable);
        return new dn3$a(iterable);
    }

    public abstract Set<Object> asSet();

    public abstract boolean equals(@CheckForNull Object obj);

    public abstract Object get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract dn3 or(dn3 dn3Var);

    public abstract Object or(Object obj);

    public abstract Object or(mr4 mr4Var);

    @CheckForNull
    public abstract Object orNull();

    public abstract String toString();

    public abstract <V> dn3 transform(uv1 uv1Var);
}
