package com.amap.api.mapcore2d;

import android.graphics.Point;
import android.graphics.PointF;
import android.os.RemoteException;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class az$d implements bh {
    final /* synthetic */ az a;
    private float b = BitmapDescriptorFactory.HUE_RED;
    private HashMap<Float, Float> c = new HashMap<>();

    public az$d(az azVar) {
        this.a = azVar;
    }

    @Override // com.amap.api.mapcore2d.bh
    public Point a(w wVar, Point point) {
        boolean zIsZoomGesturesEnabled;
        int i;
        int i2;
        if (wVar == null) {
            return null;
        }
        av avVar = this.a.h;
        PointF pointFB = avVar.b(wVar, avVar.l, avVar.n, avVar.k);
        bb bbVarL = az$c.a(this.a.c).l();
        Point point2 = az$c.a(this.a.c).a().h.n;
        boolean z = bbVarL.m;
        az azVar = this.a;
        if (z) {
            try {
                zIsZoomGesturesEnabled = azVar.g.h.isZoomGesturesEnabled();
            } catch (RemoteException e) {
                e.printStackTrace();
                zIsZoomGesturesEnabled = true;
            }
            if (bbVarL.l && zIsZoomGesturesEnabled) {
                float f = bb.j;
                float f2 = (int) pointFB.x;
                PointF pointF = bbVarL.f;
                float f3 = pointF.x;
                PointF pointF2 = bbVarL.g;
                float f4 = ((f2 - f3) * f) + f3 + (pointF2.x - f3);
                float f5 = (int) pointFB.y;
                float f6 = pointF.y;
                float f7 = (f * (f5 - f6)) + f6 + (pointF2.y - f6);
                i2 = (int) f4;
                i = (int) f7;
                if (f4 >= ((double) i2) + 0.5d) {
                    i2++;
                }
                if (f7 >= ((double) i) + 0.5d) {
                    i++;
                }
            } else {
                int i3 = (int) pointFB.x;
                i = (int) pointFB.y;
                i2 = i3;
            }
        } else {
            float f8 = azVar.h.c;
            int i4 = (int) pointFB.x;
            int i5 = point2.x;
            float f9 = ((i4 - i5) * f8) + i5;
            int i6 = (int) pointFB.y;
            int i7 = point2.y;
            float f10 = (f8 * (i6 - i7)) + i7;
            i2 = (int) f9;
            int i8 = (int) f10;
            if (f9 >= ((double) i2) + 0.5d) {
                i2++;
            }
            i = ((double) f10) >= ((double) i8) + 0.5d ? i8 + 1 : i8;
        }
        Point point3 = new Point(i2, i);
        if (point != null) {
            point.x = point3.x;
            point.y = point3.y;
        }
        return point3;
    }

    public int b(int i, int i2, int i3) {
        return a(i, i2, i3, true);
    }

    @Override // com.amap.api.mapcore2d.bh
    public w a(int i, int i2) {
        PointF pointF = new PointF(i, i2);
        av avVar = this.a.h;
        return avVar.a(pointF, avVar.l, avVar.n, avVar.k, avVar.o);
    }

    public float a(float f) {
        float fE = this.a.c.e();
        if (this.c.size() > 30 || fE != this.b) {
            this.b = fE;
            this.c.clear();
        }
        if (!this.c.containsKey(Float.valueOf(f))) {
            float fA = this.a.h.a(a(0, 0), a(0, 100));
            if (fA <= BitmapDescriptorFactory.HUE_RED) {
                return BitmapDescriptorFactory.HUE_RED;
            }
            this.c.put(Float.valueOf(f), Float.valueOf((f / fA) * 100.0f));
        }
        return this.c.get(Float.valueOf(f)).floatValue();
    }

    public int a(int i, int i2, int i3) {
        return a(i, i2, i3, false);
    }

    private int a(int i, int i2, int i3, boolean z) {
        if (i <= 0) {
            i = this.a.c.c();
        }
        if (i2 <= 0) {
            i2 = this.a.c.d();
        }
        w wVarA = a(i3, i2 - i3);
        w wVarA2 = a(i - i3, i3);
        if (z) {
            return Math.abs(wVarA.a() - wVarA2.a());
        }
        return Math.abs(wVarA.b() - wVarA2.b());
    }
}
