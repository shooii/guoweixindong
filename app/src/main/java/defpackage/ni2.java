package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ni2 {
    public static final String c = f85.A0(0);
    public static final String d = f85.A0(1);
    public final String a;
    public final String b;

    public ni2(String str, String str2) {
        this.a = f85.R0(str);
        this.b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ni2 ni2Var = (ni2) obj;
            if (Objects.equals(this.a, ni2Var.a) && Objects.equals(this.b, ni2Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
