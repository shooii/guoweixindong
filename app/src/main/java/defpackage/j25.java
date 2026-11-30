package defpackage;

import com.google.common.collect.p;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class j25 {
    public static final String c = f85.A0(0);
    public static final String d = f85.A0(1);
    public final d25 a;
    public final p b;

    public j25(d25 d25Var, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= d25Var.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = d25Var;
        this.b = p.copyOf(list);
    }

    public int a() {
        return this.a.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j25.class == obj.getClass()) {
            j25 j25Var = (j25) obj;
            if (this.a.equals(j25Var.a) && this.b.equals(j25Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }
}
