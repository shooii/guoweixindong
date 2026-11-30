package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface w62 extends p34 {
    public static final bi0$a j;
    public static final bi0$a k;
    public static final bi0$a l;

    static {
        Class cls = Integer.TYPE;
        j = bi0$a.a("camerax.core.imageInput.inputFormat", cls);
        k = bi0$a.a("camerax.core.imageInput.secondaryInputFormat", cls);
        l = bi0$a.a("camerax.core.imageInput.inputDynamicRange", l51.class);
    }

    default l51 H() {
        return (l51) hw3.g((l51) b(l, l51.c));
    }

    default boolean K() {
        return e(l);
    }

    default int U() {
        return ((Integer) b(k, 0)).intValue();
    }

    default int o() {
        return ((Integer) d(j)).intValue();
    }
}
