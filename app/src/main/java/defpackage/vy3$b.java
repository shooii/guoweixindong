package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vy3$b extends rs1 {
    public final jb4 b;
    public final c21 c;
    public final AtomicReference d;

    public vy3$b(jb4 jb4Var) {
        super(jb4Var);
        this.b = jb4Var;
        this.c = new c21();
        this.d = new AtomicReference(vy3$b$a.PASS_THROUGH);
    }

    @Override // defpackage.g25
    public void a(op3 op3Var, int i) {
        h().a(op3Var, i);
    }

    @Override // defpackage.g25
    public void b(long j, int i, int i2, int i3, g25$a g25_a) {
        h().b(j, i, i2, i3, g25_a);
        if (this.d.get() == vy3$b$a.DISCARD_AFTER_NEXT_SAMPLE_METADATA) {
            this.b.P();
            this.d.set(vy3$b$a.DISCARDING);
        }
    }

    @Override // defpackage.g25
    public void c(op3 op3Var, int i, int i2) {
        h().c(op3Var, i, i2);
    }

    @Override // defpackage.g25
    public int d(ln0 ln0Var, int i, boolean z) {
        return h().d(ln0Var, i, z);
    }

    @Override // defpackage.g25
    public int f(ln0 ln0Var, int i, boolean z, int i2) {
        return h().f(ln0Var, i, z, i2);
    }

    public final g25 h() {
        return this.d.get() == vy3$b$a.DISCARDING ? this.c : this.b;
    }

    public boolean i() {
        return this.d.get() == vy3$b$a.PASS_THROUGH;
    }

    public void j(boolean z) {
        this.d.set(z ? vy3$b$a.PASS_THROUGH : vy3$b$a.DISCARD_AFTER_NEXT_SAMPLE_METADATA);
        if (z) {
            return;
        }
        this.b.q();
    }
}
