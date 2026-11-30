package com.amap.api.col.s;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.RouteSearch$FromAndTo;
import com.amap.api.services.route.RouteSearchV2$FromAndTo;
import defpackage.zi5;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class al {
    private static volatile al r;
    boolean a = true;
    boolean b = true;
    boolean c = true;
    boolean d = true;
    boolean e = true;
    boolean f = true;
    boolean g = true;
    int h = 25;
    int i = 100;
    int j = 100;
    int k = 100;
    int l = 6;
    int m = 100;
    int n = 5000;
    int o = AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS;
    int p = 100000000;
    int q = 16;

    public final void a(RouteSearch$FromAndTo routeSearch$FromAndTo, List<LatLonPoint> list) throws AMapException {
        double dA;
        if (!this.c || routeSearch$FromAndTo == null || routeSearch$FromAndTo.getFrom() == null || routeSearch$FromAndTo.getTo() == null) {
            return;
        }
        if (list == null || list.size() == 0) {
            dA = j.a(routeSearch$FromAndTo.getFrom(), routeSearch$FromAndTo.getTo());
        } else {
            LatLonPoint from = routeSearch$FromAndTo.getFrom();
            LatLonPoint to = routeSearch$FromAndTo.getTo();
            double dA2 = 0.0d;
            for (LatLonPoint latLonPoint : list) {
                dA2 += (double) j.a(from, latLonPoint);
                from = latLonPoint;
            }
            dA = dA2 + ((double) j.a(from, to));
        }
        if (this.n >= dA / 1000.0d) {
            return;
        }
        zi5.a(AMapException.AMAP_OVER_DIRECTION_RANGE);
    }

    public final void b(List<List<LatLonPoint>> list) throws AMapException {
        if (this.a && list != null) {
            if (this.j < list.size()) {
                zi5.a(AMapException.AMAP_CLIENT_OVER_PASSAREA_MAX_COUNT_EXCEPTION);
                return;
            }
            for (List<LatLonPoint> list2 : list) {
                double dB = j.b(list2);
                if (this.q < list2.size()) {
                    zi5.a(AMapException.AMAP_CLIENT_OVER_PASSAREA_ITEM_POINT_COUNT_EXCEPTION);
                    return;
                } else if (this.p < dB) {
                    zi5.a(AMapException.AMAP_CLIENT_OVER_PASSAREA_MAX_AREA_EXCEPTION);
                    return;
                }
            }
        }
    }

    public final void c(boolean z) {
        this.d = z;
    }

    public final void d(boolean z) {
        this.e = z;
    }

    public final void e(boolean z) {
        this.f = z;
    }

    public final void f(boolean z) {
        this.g = z;
    }

    public final void g(boolean z) {
        this.b = z;
    }

    public final void h(int i) {
        this.o = i;
    }

    public final void i(int i) {
        this.p = i;
    }

    public final void j(int i) {
        this.q = i;
    }

    public final int k(int i) {
        int i2;
        return (this.d && (i2 = this.m) < i) ? i2 : i;
    }

    public final int l(int i) {
        int i2;
        return (this.d && (i2 = this.h) < i) ? i2 : i;
    }

    public final void c(int i) {
        this.j = i;
    }

    public final void d(int i) {
        this.k = i;
    }

    public final void e(int i) {
        this.l = i;
    }

    public final void f(int i) {
        this.m = i;
    }

    public final void g(int i) {
        this.n = i;
    }

    public final void b(int i) {
        this.i = i;
    }

    public final void b(RouteSearch$FromAndTo routeSearch$FromAndTo) throws AMapException {
        if (!this.f || routeSearch$FromAndTo == null || routeSearch$FromAndTo.getFrom() == null || routeSearch$FromAndTo.getTo() == null) {
            return;
        }
        if (this.k >= ((double) j.a(routeSearch$FromAndTo.getFrom(), routeSearch$FromAndTo.getTo())) / 1000.0d) {
            return;
        }
        zi5.a(AMapException.AMAP_OVER_DIRECTION_RANGE);
    }

    public final void b(RouteSearchV2$FromAndTo routeSearchV2$FromAndTo) throws AMapException {
        if (!this.f || routeSearchV2$FromAndTo == null || routeSearchV2$FromAndTo.getFrom() == null || routeSearchV2$FromAndTo.getTo() == null) {
            return;
        }
        if (this.k >= ((double) j.a(routeSearchV2$FromAndTo.getFrom(), routeSearchV2$FromAndTo.getTo())) / 1000.0d) {
            return;
        }
        zi5.a(AMapException.AMAP_OVER_DIRECTION_RANGE);
    }

    public final void b(boolean z) {
        this.c = z;
    }

    public final void a(boolean z) {
        this.a = z;
    }

    public final void a(int i) {
        this.h = i;
    }

    public static al a() {
        if (r == null) {
            synchronized (al.class) {
                try {
                    if (r == null) {
                        r = new al();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return r;
    }

    public final void a(RouteSearch$FromAndTo routeSearch$FromAndTo) throws AMapException {
        if (!this.e || routeSearch$FromAndTo == null || routeSearch$FromAndTo.getFrom() == null || routeSearch$FromAndTo.getTo() == null) {
            return;
        }
        if (this.o >= ((double) j.a(routeSearch$FromAndTo.getFrom(), routeSearch$FromAndTo.getTo())) / 1000.0d) {
            return;
        }
        zi5.a(AMapException.AMAP_OVER_DIRECTION_RANGE);
    }

    public final void a(RouteSearchV2$FromAndTo routeSearchV2$FromAndTo) throws AMapException {
        if (!this.e || routeSearchV2$FromAndTo == null || routeSearchV2$FromAndTo.getFrom() == null || routeSearchV2$FromAndTo.getTo() == null) {
            return;
        }
        if (this.o >= ((double) j.a(routeSearchV2$FromAndTo.getFrom(), routeSearchV2$FromAndTo.getTo())) / 1000.0d) {
            return;
        }
        zi5.a(AMapException.AMAP_OVER_DIRECTION_RANGE);
    }

    public final void a(List<LatLonPoint> list) throws AMapException {
        if (this.g && list != null) {
            if (this.l >= list.size()) {
                return;
            }
            zi5.a(AMapException.AMAP_CLIENT_OVER_PASSBY_MAX_COUNT_EXCEPTION);
        }
    }

    public final void a(String str) throws AMapException {
        if (str != null && this.b && str.length() > this.i) {
            zi5.a(AMapException.AMAP_CLIENT_OVER_KEYWORD_LEN_MAX_COUNT_EXCEPTION);
        }
    }
}
