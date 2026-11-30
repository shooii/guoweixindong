package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d23 implements wx2$a {
    public final float a;
    public d23$a b;
    public d23$a c;

    public d23(float f, d23$a d23_a, d23$a d23_a2) {
        this.a = f;
        this.b = d23_a;
        this.c = d23_a2;
    }

    public static d23 d(float f, int i, int i2) {
        d23$a d23_aA = d23$a.a(i);
        d23$a d23_aA2 = d23$a.a(i2);
        if (f <= BitmapDescriptorFactory.HUE_RED && d23_aA == null && d23_aA2 == null) {
            return null;
        }
        return new d23(f, d23_aA, d23_aA2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d23)) {
            return false;
        }
        d23 d23Var = (d23) obj;
        return Float.compare(this.a, d23Var.a) == 0 && Objects.equals(this.b, d23Var.b) && Objects.equals(this.c, d23Var.c);
    }

    public int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        d23$a d23_a = this.b;
        int iHashCode2 = (iHashCode + (d23_a != null ? d23_a.hashCode() : 0)) * 31;
        d23$a d23_a2 = this.c;
        return iHashCode2 + (d23_a2 != null ? d23_a2.hashCode() : 0);
    }

    public String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }
}
