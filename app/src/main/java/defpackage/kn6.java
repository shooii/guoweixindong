package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class kn6 extends tb6 implements af6 {
    private static final kn6 zzb;
    private int zzd;
    private hd6 zzj;
    private jl6 zzl;
    private String zze = "";
    private r86 zzf = r86.zzb;
    private int zzg = 10;
    private float zzh = 0.5f;
    private float zzi = 0.05f;
    private int zzk = 1;
    private int zzm = 320;
    private int zzn = 4;
    private int zzo = 2;

    static {
        kn6 kn6Var = new kn6();
        zzb = kn6Var;
        tb6.y(kn6.class, kn6Var);
    }

    public static zj6 F() {
        return (zj6) zzb.j();
    }

    public static /* synthetic */ kn6 G() {
        return zzb;
    }

    public static /* synthetic */ void H(kn6 kn6Var, hd6 hd6Var) {
        hd6Var.getClass();
        kn6Var.zzj = hd6Var;
        kn6Var.zzd |= 32;
    }

    public static /* synthetic */ void I(kn6 kn6Var, r86 r86Var) {
        r86Var.getClass();
        kn6Var.zzd |= 2;
        kn6Var.zzf = r86Var;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u000b\u0000\u0001\u0001\f\u000b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဋ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ဉ\u0005\bင\u0006\tဉ\u0007\nင\b\u000bင\t\fင\n", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i2 == 3) {
            return new kn6();
        }
        if (i2 == 4) {
            return new zj6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
