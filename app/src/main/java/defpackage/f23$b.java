package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f23$b extends f23 {
    public final long b;
    public final List c;
    public final List d;

    public f23$b(int i, long j) {
        super(i, null);
        this.b = j;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    public void b(f23$b f23_b) {
        this.d.add(f23_b);
    }

    public void c(f23$c f23_c) {
        this.c.add(f23_c);
    }

    public f23$b d(int i) {
        int size = this.d.size();
        for (int i2 = 0; i2 < size; i2++) {
            f23$b f23_b = (f23$b) this.d.get(i2);
            if (f23_b.a == i) {
                return f23_b;
            }
        }
        return null;
    }

    public f23$c e(int i) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            f23$c f23_c = (f23$c) this.c.get(i2);
            if (f23_c.a == i) {
                return f23_c;
            }
        }
        return null;
    }

    @Override // defpackage.f23
    public String toString() {
        return f23.a(this.a) + " leaves: " + Arrays.toString(this.c.toArray()) + " containers: " + Arrays.toString(this.d.toArray());
    }
}
