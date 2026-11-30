package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class iy {
    public static yl2 a(iy$c iy_c) {
        iy$a iy_a = new iy$a();
        iy$d iy_d = new iy$d(iy_a);
        iy_a.b = iy_d;
        iy_a.a = iy_c.getClass();
        try {
            Object objA = iy_c.a(iy_a);
            if (objA == null) {
                return iy_d;
            }
            iy_a.a = objA;
            return iy_d;
        } catch (Exception e) {
            iy_d.d(e);
            return iy_d;
        }
    }
}
