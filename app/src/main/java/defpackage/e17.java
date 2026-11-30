package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class e17 extends tb6 implements af6 {
    private static final e17 zzb;
    private int zzd = 0;
    private Object zze;

    static {
        e17 e17Var = new e17();
        zzb = e17Var;
        tb6.y(e17.class, e17Var);
    }

    public static /* synthetic */ e17 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zze", "zzd", ea7.class, gh7.class, zd7.class});
        }
        if (i2 == 3) {
            return new e17();
        }
        if (i2 == 4) {
            return new wy6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
