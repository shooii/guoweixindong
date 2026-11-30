package defpackage;

import android.util.Size;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ps4 {
    public static final ps4$a e = new ps4$a(null);
    public static final rn4 f = rn4.DEFAULT;
    public static final ps4$b[] g = {ps4$b.S720P_16_9, ps4$b.S1080P_4_3, ps4$b.S1080P_16_9, ps4$b.S1440P_16_9, ps4$b.UHD, ps4$b.X_VGA};
    public static final Map h;
    public static final Map i;
    public final ps4$d a;
    public final ps4$b b;
    public final rn4 c;
    public final int d;

    static {
        Map mapH = lr2.h(new ep3[]{q45.a(ps4$d.YUV, 35), q45.a(ps4$d.JPEG, 256), q45.a(ps4$d.JPEG_R, 4101), q45.a(ps4$d.RAW, 32), q45.a(ps4$d.PRIV, 34)});
        h = mapH;
        Set<Map$Entry> setEntrySet = mapH.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(l34.b(kr2.d(if0.u(setEntrySet, 10)), 16));
        for (Map$Entry map$Entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) map$Entry.getValue()).intValue()), (ps4$d) map$Entry.getKey());
        }
        i = linkedHashMap;
    }

    public ps4(ps4$d ps4_d, ps4$b ps4_b, rn4 rn4Var) {
        ps4_d.getClass();
        ps4_b.getClass();
        rn4Var.getClass();
        this.a = ps4_d;
        this.b = ps4_b;
        this.c = rn4Var;
        Integer num = (Integer) h.get(ps4_d);
        this.d = num != null ? num.intValue() : 0;
    }

    public static final /* synthetic */ Map a() {
        return i;
    }

    public static final /* synthetic */ ps4$b[] b() {
        return g;
    }

    public static final ps4 c(ps4$d ps4_d, ps4$b ps4_b) {
        return e.a(ps4_d, ps4_b);
    }

    public static final ps4 d(ps4$d ps4_d, ps4$b ps4_b, rn4 rn4Var) {
        return e.b(ps4_d, ps4_b, rn4Var);
    }

    public static final ps4$d f(int i2) {
        return e.d(i2);
    }

    public static final ps4 k(int i2, Size size, xt4 xt4Var) {
        return e.e(i2, size, xt4Var);
    }

    public static final ps4 l(int i2, Size size, xt4 xt4Var, int i3, ps4$c ps4_c, rn4 rn4Var) {
        return e.f(i2, size, xt4Var, i3, ps4_c, rn4Var);
    }

    public final ps4$b e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ps4)) {
            return false;
        }
        ps4 ps4Var = (ps4) obj;
        return this.a == ps4Var.a && this.b == ps4Var.b && this.c == ps4Var.c;
    }

    public final int g() {
        return this.d;
    }

    public final Size h(xt4 xt4Var) {
        Size sizeI;
        xt4Var.getClass();
        switch (ps4$e.a[this.b.ordinal()]) {
            case 1:
                sizeI = xt4Var.i();
                break;
            case 2:
                sizeI = xt4Var.j();
                break;
            case 3:
                sizeI = xt4Var.g(this.d);
                break;
            case 4:
                sizeI = xt4Var.e(this.d);
                break;
            case 5:
                sizeI = xt4Var.c(this.d);
                break;
            case 6:
                sizeI = xt4Var.o(this.d);
                break;
            case 7:
                uk5.a("Not supported config size");
                return null;
            default:
                sizeI = this.b.getRelatedFixedSize();
                break;
        }
        sizeI.getClass();
        return sizeI;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public final rn4 i() {
        return this.c;
    }

    public final boolean j(ps4 ps4Var) {
        rn4 rn4Var;
        ps4Var.getClass();
        if (ps4Var.b.getId() > this.b.getId() || ps4Var.a != this.a) {
            return false;
        }
        rn4 rn4Var2 = this.c;
        rn4 rn4Var3 = rn4.DEFAULT;
        return rn4Var2 == rn4Var3 || (rn4Var = ps4Var.c) == rn4Var3 || rn4Var == rn4Var2;
    }

    public String toString() {
        return "SurfaceConfig(configType=" + this.a + ", configSize=" + this.b + ", streamUseCase=" + this.c + ')';
    }
}
