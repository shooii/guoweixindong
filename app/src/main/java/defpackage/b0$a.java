package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b0$a {
    public final String a;
    public final String b;
    public final String[] c;
    public int d;

    public b0$a(String str, String str2, Class[] clsArr) {
        this.a = str;
        this.b = str2;
        this.c = new String[clsArr.length];
        for (int i = 0; i < clsArr.length; i++) {
            this.c[i] = clsArr[i].getName();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b0$a b0_a = (b0$a) obj;
            if (Objects.equals(this.a, b0_a.a) && Objects.equals(this.b, b0_a.b) && Arrays.equals(this.c, b0_a.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.d;
        if (i != 0) {
            return i;
        }
        int iHash = (Objects.hash(this.a, this.b) * 31) + Arrays.hashCode(this.c);
        this.d = iHash;
        return iHash;
    }

    public b0$a(String str, String str2, String[] strArr) {
        this.a = str;
        this.b = str2;
        this.c = strArr;
    }
}
