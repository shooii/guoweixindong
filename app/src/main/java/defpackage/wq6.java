package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class wq6 extends tb6 implements af6 {
    private static final wq6 zzb;
    private int zzd;
    private String zze = "";
    private hc6 zzf = tb6.s();

    static {
        wq6 wq6Var = new wq6();
        zzb = wq6Var;
        tb6.y(wq6.class, wq6Var);
    }

    public static /* synthetic */ wq6 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzd", "zze", "zzf", if7.class});
        }
        if (i2 == 3) {
            return new wq6();
        }
        if (i2 == 4) {
            return new nn6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
