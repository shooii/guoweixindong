package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ea7 extends tb6 implements af6 {
    private static final ea7 zzb;

    static {
        ea7 ea7Var = new ea7();
        zzb = ea7Var;
        tb6.y(ea7.class, ea7Var);
    }

    public static /* synthetic */ ea7 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new ea7();
        }
        if (i2 == 4) {
            return new f87(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
