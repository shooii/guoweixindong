package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bx5 extends tb6 implements af6 {
    private static final bx5 zzb;
    private hc6 zzd = tb6.s();

    static {
        bx5 bx5Var = new bx5();
        zzb = bx5Var;
        tb6.y(bx5.class, bx5Var);
    }

    public static /* synthetic */ bx5 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", uw5.class});
        }
        if (i2 == 3) {
            return new bx5();
        }
        if (i2 == 4) {
            return new hw5(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
