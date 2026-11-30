package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum b91 {
    L(1),
    M(0),
    Q(3),
    H(2);

    private static final b91[] FOR_BITS;
    private final int bits;

    static {
        b91 b91Var = L;
        b91 b91Var2 = M;
        b91 b91Var3 = Q;
        FOR_BITS = new b91[]{b91Var2, b91Var, H, b91Var3};
    }

    b91(int i) {
        this.bits = i;
    }

    public static b91 forBits(int i) {
        if (i >= 0) {
            b91[] b91VarArr = FOR_BITS;
            if (i < b91VarArr.length) {
                return b91VarArr[i];
            }
        }
        ce4.a();
        return null;
    }

    public int getBits() {
        return this.bits;
    }
}
