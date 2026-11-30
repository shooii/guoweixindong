package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class yw5 extends tb6 implements af6 {
    private static final yw5 zzb;
    private int zzd;
    private int zze = 4369;
    private String zzf = "";

    static {
        yw5 yw5Var = new yw5();
        zzb = yw5Var;
        tb6.y(yw5.class, yw5Var);
    }

    public static /* synthetic */ yw5 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", d57.a, "zzf"});
        }
        if (i2 == 3) {
            return new yw5();
        }
        if (i2 == 4) {
            return new qw5(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
