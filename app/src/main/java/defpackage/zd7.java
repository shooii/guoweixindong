package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class zd7 extends tb6 implements af6 {
    private static final zd7 zzb;
    private int zzd;
    private jl6 zzf;
    private r86 zze = r86.zzb;
    private int zzg = 1;
    private float zzh = 0.75f;
    private boolean zzi = true;

    static {
        zd7 zd7Var = new zd7();
        zzb = zd7Var;
        tb6.y(zd7.class, zd7Var);
    }

    public static /* synthetic */ zd7 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ည\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ခ\u0003\u0005ဇ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zd7();
        }
        if (i2 == 4) {
            return new qc7(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
