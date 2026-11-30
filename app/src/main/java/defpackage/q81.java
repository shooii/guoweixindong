package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q81 implements u64 {
    public final boolean a;
    public final boolean b;
    public final u64 c;
    public final q81$a d;
    public final fi2 e;
    public int f;
    public boolean g;

    public q81(u64 u64Var, boolean z, boolean z2, fi2 fi2Var, q81$a q81_a) {
        this.c = (u64) cw3.d(u64Var);
        this.a = z;
        this.b = z2;
        this.e = fi2Var;
        this.d = (q81$a) cw3.d(q81_a);
    }

    public synchronized void a() {
        if (this.g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f++;
    }

    public u64 b() {
        return this.c;
    }

    public boolean c() {
        return this.a;
    }

    public void d() {
        boolean z;
        synchronized (this) {
            int i = this.f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.d.b(this.e, this);
        }
    }

    @Override // defpackage.u64
    public Object get() {
        return this.c.get();
    }

    @Override // defpackage.u64
    public int m() {
        return this.c.m();
    }

    @Override // defpackage.u64
    public synchronized void n() {
        if (this.f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.g = true;
        if (this.b) {
            this.c.n();
        }
    }

    @Override // defpackage.u64
    public Class o() {
        return this.c.o();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.a + ", listener=" + this.d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", resource=" + this.c + '}';
    }
}
