package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ov4$d {
    public final String a;
    public final boolean b;
    public final List c;
    public final List d;

    public ov4$d(String str, boolean z, List list, List list2) {
        this.a = str;
        this.b = z;
        this.c = list;
        this.d = (list2 == null || list2.size() == 0) ? Collections.nCopies(list.size(), w82.ASC.name()) : list2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov4$d)) {
            return false;
        }
        ov4$d ov4_d = (ov4$d) obj;
        if (this.b == ov4_d.b && this.c.equals(ov4_d.c) && this.d.equals(ov4_d.d)) {
            return this.a.startsWith("index_") ? ov4_d.a.startsWith("index_") : this.a.equals(ov4_d.a);
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.a.startsWith("index_") ? -1184239155 : this.a.hashCode()) * 31) + (this.b ? 1 : 0)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public String toString() {
        return "Index{name='" + this.a + "', unique=" + this.b + ", columns=" + this.c + ", orders=" + this.d + '}';
    }
}
