package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class vl6 extends tb6 implements af6 {
    private static final vl6 zzb;
    private int zzd;
    private int zze = -1;

    static {
        vl6 vl6Var = new vl6();
        zzb = vl6Var;
        tb6.y(vl6.class, vl6Var);
    }

    public static /* synthetic */ vl6 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new vl6();
        }
        if (i2 == 4) {
            return new sl6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
