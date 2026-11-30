package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class tq1 implements Iterable {
    public final dn3 a = dn3.absent();

    public static tq1 a(Iterable iterable, Iterable iterable2) {
        return c(iterable, iterable2);
    }

    public static tq1 c(Iterable... iterableArr) {
        for (Iterable iterable : iterableArr) {
            fw3.n(iterable);
        }
        return new tq1$a(iterableArr);
    }

    public final Iterable d() {
        return (Iterable) this.a.or(this);
    }

    public String toString() {
        return hd2.o(d());
    }
}
