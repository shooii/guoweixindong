package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jt6 extends mb6 implements af6 {
    private static final jt6 zzd;
    private byte zze = 2;

    static {
        jt6 jt6Var = new jt6();
        zzd = jt6Var;
        tb6.y(jt6.class, jt6Var);
    }

    public static /* synthetic */ jt6 G() {
        return zzd;
    }

    public static jt6 H() {
        return zzd;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        if (i2 == 2) {
            return tb6.v(zzd, "\u0003\u0000", null);
        }
        if (i2 == 3) {
            return new jt6();
        }
        if (i2 == 4) {
            return new gt6(null);
        }
        if (i2 == 5) {
            return zzd;
        }
        this.zze = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
