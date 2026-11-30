package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.amap.api.maps2d.model.TileProvider;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class an extends ao {
    av a;
    private String r = "LayerPropertys";
    public String b = "";
    public int c = 19;
    public int d = 3;
    public boolean e = true;
    private boolean s = false;
    public boolean f = false;
    public boolean g = false;
    public boolean h = true;
    public long i = 0;
    public cb j = null;
    TileProvider k = null;
    public int l = -1;
    public String m = "";
    ba n = null;
    u o = null;
    bn<bs> p = null;

    public an(av avVar) {
        this.a = avVar;
    }

    public void a(Canvas canvas) {
        int i;
        try {
            bn<bs> bnVar = this.p;
            if (bnVar == null) {
                return;
            }
            for (bs bsVar : bnVar) {
                if (bsVar != null && (i = bsVar.h) >= 0) {
                    Bitmap bitmapA = this.n.a(i);
                    PointF pointFA = this.a.a(bsVar.b, bsVar.c);
                    if (bitmapA != null && pointFA != null) {
                        float f = pointFA.x;
                        int i2 = this.a.a;
                        canvas.drawBitmap(bitmapA, (Rect) null, new RectF(pointFA.x, pointFA.y, f + i2, pointFA.y + i2), (Paint) null);
                    }
                }
            }
        } catch (Throwable th) {
            cm.a(th, this.r, "drawLayer");
        }
    }

    public void b() {
        this.q.e();
        this.o.a((ba) null);
        this.n.c();
        this.p.clear();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof an) {
            return this.b.equals(((an) obj).b);
        }
        return false;
    }

    public int hashCode() {
        return this.l;
    }

    public String toString() {
        return this.b;
    }

    public boolean a() {
        return this.s;
    }

    public void a(boolean z) {
        this.s = z;
        if (z) {
            this.q.d();
        } else {
            this.n.c();
            this.q.c();
        }
    }
}
