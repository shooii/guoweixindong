package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tm6 extends tb6 implements af6 {
    private static final tm6 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh = 2;

    static {
        tm6 tm6Var = new tm6();
        zzb = tm6Var;
        tb6.y(tm6.class, tm6Var);
    }

    public static /* synthetic */ tm6 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", qm6.a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new tm6();
        }
        if (i2 == 4) {
            return new nm6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
