package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class by extends e {
    private w c;
    private w d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private bz l;
    private long m;
    private int n;

    public by(int i, int i2, w wVar, w wVar2, int i3, bz bzVar) {
        super(i, i2);
        this.c = wVar;
        this.d = wVar2;
        this.e = (int) wVar.e();
        this.f = (int) this.c.f();
        this.l = bzVar;
        this.i = (int) Math.abs(wVar2.e() - this.c.e());
        this.j = (int) Math.abs(wVar2.f() - this.c.f());
        this.m = System.currentTimeMillis();
        this.n = i;
    }

    private void b(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = (int) (jCurrentTimeMillis - this.m);
        this.m = jCurrentTimeMillis;
        float f = i2 / i;
        this.g = (int) (this.i * f);
        this.h = (int) (this.j * f);
    }

    @Override // com.amap.api.mapcore2d.e
    public void a() {
        b(this.n);
        int iE = (int) this.d.e();
        int iF = (int) this.d.f();
        if (!f()) {
            this.e = iE;
            this.f = iF;
            this.l.a(new w(iF, iE, false));
            return;
        }
        this.k++;
        this.e = a(this.e, iE, this.g);
        int iA = a(this.f, iF, this.h);
        this.f = iA;
        this.l.a(new w(iA, this.e, false));
        if (this.e == iE && this.f == iF) {
            a(false);
            b(true);
            g();
        }
    }

    @Override // com.amap.api.mapcore2d.e
    public void c() {
        this.l.c();
        l.a().b();
    }

    public void g() {
        bm.a().b();
    }

    @Override // com.amap.api.mapcore2d.e
    public void b() {
        this.l.c();
        n.a().b();
    }

    private int a(int i, int i2, int i3) {
        if (i2 > i) {
            int i4 = i + i3;
            if (i4 < i2) {
                return i4;
            }
            this.k = 0;
            return i2;
        }
        int i5 = i - i3;
        if (i5 > i2) {
            return i5;
        }
        this.k = 0;
        return i2;
    }
}
