package com.amap.api.services.poisearch;

import com.amap.api.col.s.j;
import com.amap.api.services.core.LatLonPoint;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PoiSearch$SearchBound implements Cloneable {
    public static final String BOUND_SHAPE = "Bound";
    public static final String ELLIPSE_SHAPE = "Ellipse";
    public static final String POLYGON_SHAPE = "Polygon";
    public static final String RECTANGLE_SHAPE = "Rectangle";
    private LatLonPoint a;
    private LatLonPoint b;
    private int c;
    private LatLonPoint d;
    private String e;
    private boolean f;
    private List<LatLonPoint> g;

    public PoiSearch$SearchBound(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        this.c = 1500;
        this.f = true;
        this.e = "Rectangle";
        a(latLonPoint, latLonPoint2);
    }

    private void a(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        this.a = latLonPoint;
        this.b = latLonPoint2;
        if (latLonPoint.getLatitude() >= this.b.getLatitude() || this.a.getLongitude() >= this.b.getLongitude()) {
            new IllegalArgumentException("invalid rect ").printStackTrace();
        }
        this.d = new LatLonPoint((this.a.getLatitude() + this.b.getLatitude()) / 2.0d, (this.a.getLongitude() + this.b.getLongitude()) / 2.0d);
    }

    public PoiSearch$SearchBound clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "PoiSearch", "SearchBoundClone");
        }
        return new PoiSearch$SearchBound(this.a, this.b, this.c, this.d, this.e, this.g, this.f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PoiSearch$SearchBound poiSearch$SearchBound = (PoiSearch$SearchBound) obj;
        LatLonPoint latLonPoint = this.d;
        LatLonPoint latLonPoint2 = poiSearch$SearchBound.d;
        if (latLonPoint == null) {
            if (latLonPoint2 != null) {
                return false;
            }
        } else if (!latLonPoint.equals(latLonPoint2)) {
            return false;
        }
        if (this.f != poiSearch$SearchBound.f) {
            return false;
        }
        LatLonPoint latLonPoint3 = this.a;
        LatLonPoint latLonPoint4 = poiSearch$SearchBound.a;
        if (latLonPoint3 == null) {
            if (latLonPoint4 != null) {
                return false;
            }
        } else if (!latLonPoint3.equals(latLonPoint4)) {
            return false;
        }
        LatLonPoint latLonPoint5 = this.b;
        LatLonPoint latLonPoint6 = poiSearch$SearchBound.b;
        if (latLonPoint5 == null) {
            if (latLonPoint6 != null) {
                return false;
            }
        } else if (!latLonPoint5.equals(latLonPoint6)) {
            return false;
        }
        List<LatLonPoint> list = this.g;
        List<LatLonPoint> list2 = poiSearch$SearchBound.g;
        if (list == null) {
            if (list2 != null) {
                return false;
            }
        } else if (!list.equals(list2)) {
            return false;
        }
        if (this.c != poiSearch$SearchBound.c) {
            return false;
        }
        String str = this.e;
        String str2 = poiSearch$SearchBound.e;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public LatLonPoint getCenter() {
        return this.d;
    }

    public LatLonPoint getLowerLeft() {
        return this.a;
    }

    public List<LatLonPoint> getPolyGonList() {
        return this.g;
    }

    public int getRange() {
        return this.c;
    }

    public String getShape() {
        return this.e;
    }

    public LatLonPoint getUpperRight() {
        return this.b;
    }

    public int hashCode() {
        LatLonPoint latLonPoint = this.d;
        int iHashCode = ((((latLonPoint == null ? 0 : latLonPoint.hashCode()) + 31) * 31) + (this.f ? 1231 : 1237)) * 31;
        LatLonPoint latLonPoint2 = this.a;
        int iHashCode2 = (iHashCode + (latLonPoint2 == null ? 0 : latLonPoint2.hashCode())) * 31;
        LatLonPoint latLonPoint3 = this.b;
        int iHashCode3 = (iHashCode2 + (latLonPoint3 == null ? 0 : latLonPoint3.hashCode())) * 31;
        List<LatLonPoint> list = this.g;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.c) * 31;
        String str = this.e;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public boolean isDistanceSort() {
        return this.f;
    }

    public PoiSearch$SearchBound(LatLonPoint latLonPoint, int i, boolean z) {
        this.e = "Bound";
        this.c = i;
        this.d = latLonPoint;
        this.f = z;
    }

    public PoiSearch$SearchBound(LatLonPoint latLonPoint, int i) {
        this.f = true;
        this.e = "Bound";
        this.c = i;
        this.d = latLonPoint;
    }

    public PoiSearch$SearchBound(List<LatLonPoint> list) {
        this.c = 1500;
        this.f = true;
        this.e = "Polygon";
        this.g = list;
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m11clone() throws CloneNotSupportedException {
        return clone();
    }

    private PoiSearch$SearchBound(LatLonPoint latLonPoint, LatLonPoint latLonPoint2, int i, LatLonPoint latLonPoint3, String str, List<LatLonPoint> list, boolean z) {
        this.a = latLonPoint;
        this.b = latLonPoint2;
        this.c = i;
        this.d = latLonPoint3;
        this.e = str;
        this.g = list;
        this.f = z;
    }
}
