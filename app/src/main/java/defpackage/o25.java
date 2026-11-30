package defpackage;

import com.google.common.collect.p;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o25 {
    public static final o25 b = new o25(p.of());
    public static final String c = f85.A0(0);
    public final p a;

    public o25(List list) {
        this.a = p.copyOf(list);
    }

    public p a() {
        return this.a;
    }

    public boolean b() {
        return this.a.isEmpty();
    }

    public boolean c(int i) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            o25$a o25_a = (o25$a) this.a.get(i2);
            if (o25_a.d() && o25_a.c() == i) {
                return true;
            }
        }
        return false;
    }

    public boolean d(int i) {
        return e(i, false);
    }

    public boolean e(int i, boolean z) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            if (((o25$a) this.a.get(i2)).c() == i && ((o25$a) this.a.get(i2)).e(z)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o25.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((o25) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
