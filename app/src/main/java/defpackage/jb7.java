package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jb7 extends tb6 implements af6 {
    private static final jb7 zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private jt6 zzg;
    private byte zzh = 2;

    static {
        jb7 jb7Var = new jb7();
        zzb = jb7Var;
        tb6.y(jb7.class, jb7Var);
        tb6.l(jt6.H(), jb7Var, jb7Var, null, 13258261, uk6.zzk, jb7.class);
    }

    public static /* synthetic */ jb7 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔅ\u0000\u0002ᔅ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new jb7();
        }
        if (i2 == 4) {
            return new ba7(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
