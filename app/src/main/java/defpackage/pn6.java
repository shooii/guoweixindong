package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pn6 extends tb6 implements af6 {
    private static final pn6 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private hc6 zzg = tb6.s();
    private int zzh;

    static {
        pn6 pn6Var = new pn6();
        zzb = pn6Var;
        tb6.y(pn6.class, pn6Var);
    }

    public static /* synthetic */ pn6 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002င\u0001\u0003\u001a\u0004င\u0002", new Object[]{"zzd", "zze", cn6.a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new pn6();
        }
        if (i2 == 4) {
            return new zm6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
