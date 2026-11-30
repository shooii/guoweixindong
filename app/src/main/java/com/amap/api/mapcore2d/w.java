package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class w {
    private long a;
    private long b;
    private double c;
    private double d;

    public w(double d, double d2, boolean z) {
        this.a = Long.MIN_VALUE;
        this.b = Long.MIN_VALUE;
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        if (z) {
            this.a = (long) (d * 1000000.0d);
            this.b = (long) (d2 * 1000000.0d);
        } else {
            this.c = d;
            this.d = d2;
        }
    }

    public int a() {
        return (int) this.b;
    }

    public int b() {
        return (int) this.a;
    }

    public long c() {
        return this.b;
    }

    public long d() {
        return this.a;
    }

    public double e() {
        if (Double.doubleToLongBits(this.d) == Double.doubleToLongBits(Double.MIN_VALUE)) {
            this.d = (r.a(this.b) * 2.003750834E7d) / 180.0d;
        }
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        return this.a == wVar.a && this.b == wVar.b && Double.doubleToLongBits(this.c) == Double.doubleToLongBits(wVar.c) && Double.doubleToLongBits(this.d) == Double.doubleToLongBits(wVar.d);
    }

    public double f() {
        if (Double.doubleToLongBits(this.c) == Double.doubleToLongBits(Double.MIN_VALUE)) {
            this.c = ((Math.log(Math.tan(((r.a(this.a) + 90.0d) * 3.141592653589793d) / 360.0d)) / 0.017453292519943295d) * 2.003750834E7d) / 180.0d;
        }
        return this.c;
    }

    public w g() {
        return new w(this.c, this.d, this.a, this.b);
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = ((((int) (j ^ (j >>> 32))) + 31) * 31) + ((int) (j2 ^ (j2 >>> 32)));
        long jDoubleToLongBits = Double.doubleToLongBits(this.c);
        int i2 = (i * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.d);
        return (i2 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public void a(double d) {
        this.d = d;
    }

    public void b(double d) {
        this.c = d;
    }

    public w(int i, int i2) {
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.a = i;
        this.b = i2;
    }

    public w() {
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.a = 0L;
        this.b = 0L;
    }

    private w(double d, double d2, long j, long j2) {
        this.c = d;
        this.d = d2;
        this.a = j;
        this.b = j2;
    }
}
