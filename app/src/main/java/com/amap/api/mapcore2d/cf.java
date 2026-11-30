package com.amap.api.mapcore2d;

import android.graphics.Matrix;
import android.graphics.Point;
import android.view.animation.Animation$AnimationListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class cf extends e {
    public float c;
    public boolean d;
    private Animation$AnimationListener e;
    private b f;
    private float g;
    private float h;
    private float i;
    private float j;
    private float k;
    private boolean l;
    private boolean m;

    public cf(b bVar, Animation$AnimationListener animation$AnimationListener, int i) {
        super(i < 160 ? 160 : i, 40);
        this.m = false;
        this.c = -1.0f;
        this.d = false;
        this.f = bVar;
        this.e = animation$AnimationListener;
        this.a /= 2;
    }

    public void a(float f, boolean z, float f2, float f3) {
        b bVar = this.f;
        float[] fArr = bVar.c;
        float f4 = fArr[1];
        fArr[0] = f4;
        fArr[1] = f;
        if (f4 == f) {
            return;
        }
        bVar.a().a(this.f.g());
        if (!f()) {
            if (this.a < 160) {
                this.a = 160;
            }
            a(this.f.o(), f, z, f2, f3);
            this.f.a().e.a(true);
            this.f.a().e.b = true;
            this.e.onAnimationStart(null);
            super.d();
            return;
        }
        this.m = true;
        e();
        a(this.j, f, z, f2, f3);
        this.f.a().e.a(true);
        this.f.a().e.b = true;
        this.e.onAnimationStart(null);
        super.d();
        this.m = false;
    }

    @Override // com.amap.api.mapcore2d.e
    public void b() {
        if (this.m) {
            return;
        }
        try {
            b bVar = this.f;
            if (bVar != null && bVar.a() != null) {
                this.f.a().e.b = false;
                if (this.d) {
                    Point point = new Point((int) this.g, (int) this.h);
                    w wVarA = this.f.d().a((int) this.g, (int) this.h);
                    this.f.a().h.l = this.f.a().h.a(wVarA);
                    this.f.a().h.a(point);
                    this.f.a().c.a(false, false);
                }
                this.f.i().c(this.c);
                this.e.onAnimationEnd(null);
                if (this.d) {
                    Point point2 = new Point(this.f.a().c.c() / 2, this.f.a().c.d() / 2);
                    w wVarA2 = this.f.d().a(this.f.a().c.c() / 2, this.f.a().c.d() / 2);
                    this.f.a().h.l = this.f.a().h.a(wVarA2);
                    this.f.a().h.a(point2);
                    this.f.a().c.a(false, false);
                }
                b bVar2 = this.f;
                bVar2.a.h.c = 1.0f;
                bb.j = 1.0f;
                bVar2.a().a(true);
                l.a().b();
                this.a = 160;
            }
        } catch (Exception e) {
            cm.a(e, "ZoomCtlAnim", "onStop");
        }
    }

    @Override // com.amap.api.mapcore2d.e
    public void c() {
        b();
    }

    @Override // com.amap.api.mapcore2d.e
    public void a() {
        az azVar;
        try {
            b bVar = this.f;
            if (bVar != null && (azVar = bVar.a) != null) {
                if (this.l) {
                    azVar.h.c += this.k;
                } else {
                    azVar.h.c -= this.k;
                }
                Matrix matrix = new Matrix();
                float f = this.f.a.h.c;
                matrix.setScale(f, f, this.g, this.h);
                b bVar2 = this.f;
                bVar2.c(bVar2.a.h.c);
                this.f.b(matrix);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void a(float f, float f2, boolean z, float f3, float f4) {
        this.l = z;
        this.g = f3;
        this.h = f4;
        this.i = f;
        this.f.a.h.c = f;
        int i = this.b;
        if (z) {
            this.k = (i * f) / this.a;
            this.j = f * 2.0f;
        } else {
            this.k = ((f * 0.5f) * i) / this.a;
            this.j = f * 0.5f;
        }
    }

    @Override // com.amap.api.mapcore2d.e
    public void a(int i) {
        this.a = i / 2;
    }
}
