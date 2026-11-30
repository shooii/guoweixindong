package defpackage;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class vm0$b {
    public final qg0 a;
    public final Set b = new HashSet();
    public final Set c = new HashSet();

    public vm0$b(qg0 qg0Var) {
        this.a = qg0Var;
    }

    public void a(vm0$b vm0_b) {
        this.b.add(vm0_b);
    }

    public void b(vm0$b vm0_b) {
        this.c.add(vm0_b);
    }

    public qg0 c() {
        return this.a;
    }

    public Set d() {
        return this.b;
    }

    public boolean e() {
        return this.b.isEmpty();
    }

    public boolean f() {
        return this.c.isEmpty();
    }

    public void g(vm0$b vm0_b) {
        this.c.remove(vm0_b);
    }
}
