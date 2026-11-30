package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xc1$a {
    public final d25 a;
    public final int[] b;
    public final int c;

    public xc1$a(d25 d25Var, int[] iArr, int i) {
        if (iArr.length == 0) {
            nn2.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = d25Var;
        this.b = iArr;
        this.c = i;
    }

    public xc1$a(d25 d25Var, int... iArr) {
        this(d25Var, iArr, 0);
    }
}
