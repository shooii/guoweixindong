package com.amap.api.mapcore2d;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class bs implements Cloneable {
    public int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public PointF g;
    public int h;
    public boolean i;
    private String j;

    public bs(bs bsVar) {
        this.a = 0;
        this.h = -1;
        this.i = false;
        int i = bsVar.b;
        this.b = i;
        int i2 = bsVar.c;
        this.c = i2;
        int i3 = bsVar.d;
        this.d = i3;
        this.e = bsVar.e;
        this.g = bsVar.g;
        this.a = bsVar.a;
        this.f = !cl.a(i, i2, i3);
        b();
    }

    public bs a() {
        return new bs(this);
    }

    public void b() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append("-");
        sb.append(this.c);
        sb.append("-");
        sb.append(this.d);
        if (this.f && q.i == 1) {
            sb.append("-1");
        }
        this.j = sb.toString();
    }

    public String c() {
        return this.j;
    }

    public /* synthetic */ Object clone() throws CloneNotSupportedException {
        return a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bs)) {
            return false;
        }
        bs bsVar = (bs) obj;
        return this.b == bsVar.b && this.c == bsVar.c && this.d == bsVar.d && this.e == bsVar.e;
    }

    public int hashCode() {
        return (this.b * 7) + (this.c * 11) + (this.d * 13) + this.e;
    }

    public String toString() {
        return this.b + "-" + this.c + "-" + this.d + "-" + this.e;
    }

    public bs(int i, int i2, int i3, int i4) {
        this.a = 0;
        this.h = -1;
        this.i = false;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = !cl.a(i, i2, i3);
        b();
    }
}
