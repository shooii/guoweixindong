package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class f90 implements xp4 {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public f90$b d;
    public long e;
    public long f;
    public long g;

    public f90() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new f90$b(null));
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            this.b.add(new f90$c(new e90(this)));
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // defpackage.ep0
    public /* bridge */ /* synthetic */ Object a() {
        return j();
    }

    @Override // defpackage.xp4
    public void b(long j) {
        this.e = j;
    }

    @Override // defpackage.ep0
    public /* bridge */ /* synthetic */ void c(Object obj) {
        n((aq4) obj);
    }

    @Override // defpackage.ep0
    public final void d(long j) {
        this.g = j;
    }

    @Override // defpackage.ep0
    public /* bridge */ /* synthetic */ Object e() {
        return i();
    }

    @Override // defpackage.ep0
    public void flush() {
        this.f = 0L;
        this.e = 0L;
        while (!this.c.isEmpty()) {
            o((f90$b) f85.h((f90$b) this.c.poll()));
        }
        f90$b f90_b = this.d;
        if (f90_b != null) {
            o(f90_b);
            this.d = null;
        }
    }

    public abstract wp4 g();

    public abstract void h(aq4 aq4Var);

    public aq4 i() {
        fw3.s(this.d == null);
        if (this.a.isEmpty()) {
            return null;
        }
        f90$b f90_b = (f90$b) this.a.pollFirst();
        this.d = f90_b;
        return f90_b;
    }

    public bq4 j() {
        if (this.b.isEmpty()) {
            return null;
        }
        while (!this.c.isEmpty() && ((f90$b) f85.h((f90$b) this.c.peek())).f <= this.e) {
            f90$b f90_b = (f90$b) f85.h((f90$b) this.c.poll());
            if (f90_b.i()) {
                bq4 bq4Var = (bq4) f85.h((bq4) this.b.pollFirst());
                bq4Var.e(4);
                o(f90_b);
                return bq4Var;
            }
            h(f90_b);
            if (m()) {
                wp4 wp4VarG = g();
                bq4 bq4Var2 = (bq4) f85.h((bq4) this.b.pollFirst());
                bq4Var2.u(f90_b.f, wp4VarG, Long.MAX_VALUE);
                o(f90_b);
                return bq4Var2;
            }
            o(f90_b);
        }
        return null;
    }

    public final bq4 k() {
        return (bq4) this.b.pollFirst();
    }

    public final long l() {
        return this.e;
    }

    public abstract boolean m();

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    public void n(aq4 aq4Var) {
        fw3.d(aq4Var == this.d);
        f90$b f90_b = (f90$b) aq4Var;
        if (f90_b.i()) {
            long j = this.f;
            this.f = 1 + j;
            f90$b.z(f90_b, j);
            this.c.add(f90_b);
        } else {
            long j2 = f90_b.f;
            if (j2 != Long.MIN_VALUE) {
                long j3 = this.g;
                if (j3 == -9223372036854775807L || j2 >= j3) {
                    long j4 = this.f;
                    this.f = 1 + j4;
                    f90$b.z(f90_b, j4);
                    this.c.add(f90_b);
                } else {
                    o(f90_b);
                }
            } else {
                long j5 = this.f;
                this.f = 1 + j5;
                f90$b.z(f90_b, j5);
                this.c.add(f90_b);
            }
        }
        this.d = null;
    }

    public final void o(f90$b f90_b) {
        f90_b.f();
        this.a.add(f90_b);
    }

    public void p(bq4 bq4Var) {
        bq4Var.f();
        this.b.add(bq4Var);
    }

    @Override // defpackage.ep0
    public void release() {
    }
}
