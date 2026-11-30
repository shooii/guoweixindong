package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class v21 {
    public final int a;
    public final int b;
    public final String c;

    public v21(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public static v21 a(op3 op3Var) {
        String str;
        op3Var.g0(2);
        int iQ = op3Var.Q();
        int i = iQ >> 1;
        int iQ2 = ((op3Var.Q() >> 3) & 31) | ((iQ & 1) << 5);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        sb.append(iQ2 < 10 ? ".0" : ".");
        sb.append(iQ2);
        return new v21(i, iQ2, sb.toString());
    }
}
