package com.amap.api.services.cloud;

import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CloudSearch$SearchBound implements Cloneable {
    public static final String BOUND_SHAPE = "Bound";
    public static final String LOCAL_SHAPE = "Local";
    public static final String POLYGON_SHAPE = "Polygon";
    public static final String RECTANGLE_SHAPE = "Rectangle";
    private LatLonPoint a;
    private LatLonPoint b;
    private int c;
    private LatLonPoint d;
    private String e;
    private List<LatLonPoint> f;
    private String g;

    public CloudSearch$SearchBound(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        this.e = "Rectangle";
        if (a(latLonPoint, latLonPoint2)) {
            return;
        }
        new IllegalArgumentException("invalid rect ").printStackTrace();
    }

    private static boolean a(List<LatLonPoint> list, List<LatLonPoint> list2) {
        if (list == null && list2 == null) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!list.get(i).equals(list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    public CloudSearch$SearchBound clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        if (getShape().equals("Bound")) {
            return new CloudSearch$SearchBound(this.d, this.c);
        }
        if (getShape().equals("Polygon")) {
            return new CloudSearch$SearchBound(a());
        }
        return getShape().equals(LOCAL_SHAPE) ? new CloudSearch$SearchBound(this.g) : new CloudSearch$SearchBound(this.a, this.b);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof CloudSearch$SearchBound)) {
            CloudSearch$SearchBound cloudSearch$SearchBound = (CloudSearch$SearchBound) obj;
            if (!getShape().equalsIgnoreCase(cloudSearch$SearchBound.getShape())) {
                return false;
            }
            if (getShape().equals("Bound")) {
                return cloudSearch$SearchBound.d.equals(this.d) && cloudSearch$SearchBound.c == this.c;
            }
            if (getShape().equals("Polygon")) {
                return a(cloudSearch$SearchBound.f, this.f);
            }
            if (getShape().equals(LOCAL_SHAPE)) {
                return cloudSearch$SearchBound.g.equals(this.g);
            }
            if (cloudSearch$SearchBound.a.equals(this.a) && cloudSearch$SearchBound.b.equals(this.b)) {
                return true;
            }
        }
        return false;
    }

    public LatLonPoint getCenter() {
        return this.d;
    }

    public String getCity() {
        return this.g;
    }

    public LatLonPoint getLowerLeft() {
        return this.a;
    }

    public List<LatLonPoint> getPolyGonList() {
        return this.f;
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
        int iHashCode = ((latLonPoint == null ? 0 : latLonPoint.hashCode()) + 31) * 31;
        LatLonPoint latLonPoint2 = this.a;
        int iHashCode2 = (iHashCode + (latLonPoint2 == null ? 0 : latLonPoint2.hashCode())) * 31;
        LatLonPoint latLonPoint3 = this.b;
        int iHashCode3 = (iHashCode2 + (latLonPoint3 == null ? 0 : latLonPoint3.hashCode())) * 31;
        List<LatLonPoint> list = this.f;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.c) * 31;
        String str = this.e;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public CloudSearch$SearchBound(LatLonPoint latLonPoint, int i) {
        this.e = "Bound";
        this.c = i;
        this.d = latLonPoint;
    }

    public CloudSearch$SearchBound(List<LatLonPoint> list) {
        this.e = "Polygon";
        this.f = list;
    }

    public CloudSearch$SearchBound(String str) {
        this.e = LOCAL_SHAPE;
        this.g = str;
    }

    private boolean a(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        this.a = latLonPoint;
        this.b = latLonPoint2;
        return latLonPoint != null && latLonPoint2 != null && latLonPoint.getLatitude() < this.b.getLatitude() && this.a.getLongitude() < this.b.getLongitude();
    }

    private List<LatLonPoint> a() {
        if (this.f == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (LatLonPoint latLonPoint : this.f) {
            arrayList.add(new LatLonPoint(latLonPoint.getLatitude(), latLonPoint.getLongitude()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m8clone() throws CloneNotSupportedException {
        return clone();
    }
}
