package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mn2 implements u64, hh1$f {
    public static final rv3 e = hh1.d(20, new mn2$a());
    public final pm4 a = pm4.a();
    public u64 b;
    public boolean c;
    public boolean d;

    public static mn2 b(u64 u64Var) {
        mn2 mn2Var = (mn2) cw3.d((mn2) e.acquire());
        mn2Var.a(u64Var);
        return mn2Var;
    }

    private void c() {
        this.b = null;
        e.a(this);
    }

    public final void a(u64 u64Var) {
        this.d = false;
        this.c = true;
        this.b = u64Var;
    }

    @Override // defpackage.hh1$f
    public pm4 d() {
        return this.a;
    }

    public synchronized void e() {
        this.a.c();
        if (!this.c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.c = false;
        if (this.d) {
            n();
        }
    }

    @Override // defpackage.u64
    public Object get() {
        return this.b.get();
    }

    @Override // defpackage.u64
    public int m() {
        return this.b.m();
    }

    @Override // defpackage.u64
    public synchronized void n() {
        this.a.c();
        this.d = true;
        if (!this.c) {
            this.b.n();
            c();
        }
    }

    @Override // defpackage.u64
    public Class o() {
        return this.b.o();
    }
}
