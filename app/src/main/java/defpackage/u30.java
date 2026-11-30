package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface u30 extends p34 {
    public static final bi0$a a = bi0$a.a("camerax.core.camera.useCaseConfigFactory", k75.class);
    public static final bi0$a b = bi0$a.a("camerax.core.camera.compatibilityId", w52.class);
    public static final bi0$a c = bi0$a.a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);
    public static final bi0$a d = bi0$a.a("camerax.core.camera.SessionProcessor", of4.class);
    public static final bi0$a e = bi0$a.a("camerax.core.camera.isZslDisabled", Boolean.class);
    public static final bi0$a f = bi0$a.a("camerax.core.camera.isPostviewSupported", Boolean.class);
    public static final bi0$a g = bi0$a.a("camerax.core.camera.PostviewFormatSelector", u30$a.class);
    public static final bi0$a h = bi0$a.a("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);
    public static final u30$a i = new t30();

    default boolean O() {
        return ((Boolean) b(f, Boolean.FALSE)).booleanValue();
    }

    w52 X();

    default boolean Z() {
        return ((Boolean) b(h, Boolean.FALSE)).booleanValue();
    }

    default of4 d0(of4 of4Var) {
        ch5.a(b(d, of4Var));
        return null;
    }

    default k75 j() {
        return (k75) b(a, k75.a);
    }

    default int s() {
        return ((Integer) b(c, 0)).intValue();
    }
}
