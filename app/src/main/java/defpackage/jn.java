package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jn extends tb6 implements af6 {
    private static final jn zzb;
    private int zzd;
    private kn6 zze;
    private tw5 zzf;
    private g57 zzg;

    static {
        jn jnVar = new jn();
        zzb = jnVar;
        tb6.y(jn.class, jnVar);
    }

    public static zt6 F() {
        return (zt6) zzb.j();
    }

    public static /* synthetic */ jn G() {
        return zzb;
    }

    public static /* synthetic */ void H(jn jnVar, kn6 kn6Var) {
        kn6Var.getClass();
        jnVar.zze = kn6Var;
        jnVar.zzd |= 1;
    }

    public static /* synthetic */ void I(jn jnVar, tw5 tw5Var) {
        tw5Var.getClass();
        jnVar.zzf = tw5Var;
        jnVar.zzd |= 2;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new jn();
        }
        if (i2 == 4) {
            return new zt6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
