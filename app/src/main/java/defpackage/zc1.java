package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class zc1 {
    public final List a;
    public final int b;
    public final boolean c;

    public zc1(List list, int i, boolean z) {
        this.a = new ArrayList(list);
        this.b = i;
        this.c = z;
    }

    public List a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public boolean c(List list) {
        return this.a.equals(list);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof zc1)) {
            return false;
        }
        zc1 zc1Var = (zc1) obj;
        return this.a.equals(zc1Var.a) && this.c == zc1Var.c;
    }

    public int hashCode() {
        return Boolean.valueOf(this.c).hashCode() ^ this.a.hashCode();
    }

    public String toString() {
        return "{ " + this.a + " }";
    }
}
