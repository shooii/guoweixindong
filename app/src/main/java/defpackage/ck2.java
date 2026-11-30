package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ck2 extends hb5 {
    public static ck2 m;
    public f33 k = new f33();
    public f33 l = new f33();

    public static synchronized ck2 a() {
        ck2 ck2Var;
        ck2Var = m;
        if (ck2Var == null) {
            ck2Var = new ck2();
            m = ck2Var;
        }
        return ck2Var;
    }

    public f33 b() {
        return this.k;
    }

    public void c(List list) {
        this.k.l(list);
    }
}
