package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import com.amap.api.col.s.j;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RouteSearch$DriveRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable$Creator<RouteSearch$DriveRouteQuery> CREATOR = new RouteSearch$DriveRouteQuery$1();
    private RouteSearch$FromAndTo a;
    private int b;
    private List<LatLonPoint> c;
    private List<List<LatLonPoint>> d;
    private String e;
    private boolean f;
    private int g;
    private String h;
    private String i;

    public RouteSearch$DriveRouteQuery(Parcel parcel) {
        this.f = true;
        this.g = 0;
        this.h = null;
        this.i = "base";
        this.a = (RouteSearch$FromAndTo) parcel.readParcelable(RouteSearch$FromAndTo.class.getClassLoader());
        this.b = parcel.readInt();
        this.c = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        int i = parcel.readInt();
        if (i == 0) {
            this.d = null;
        } else {
            this.d = new ArrayList();
        }
        for (int i2 = 0; i2 < i; i2++) {
            this.d.add(parcel.createTypedArrayList(LatLonPoint.CREATOR));
        }
        this.e = parcel.readString();
        this.f = parcel.readInt() == 1;
        this.g = parcel.readInt();
        this.h = parcel.readString();
        this.i = parcel.readString();
    }

    public RouteSearch$DriveRouteQuery clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "RouteSearch", "DriveRouteQueryclone");
        }
        RouteSearch$DriveRouteQuery routeSearch$DriveRouteQuery = new RouteSearch$DriveRouteQuery(this.a, this.b, this.c, this.d, this.e);
        routeSearch$DriveRouteQuery.setUseFerry(this.f);
        routeSearch$DriveRouteQuery.setCarType(this.g);
        routeSearch$DriveRouteQuery.setExclude(this.h);
        routeSearch$DriveRouteQuery.setExtensions(this.i);
        return routeSearch$DriveRouteQuery;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouteSearch$DriveRouteQuery routeSearch$DriveRouteQuery = (RouteSearch$DriveRouteQuery) obj;
        String str = this.e;
        String str2 = routeSearch$DriveRouteQuery.e;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        List<List<LatLonPoint>> list = this.d;
        List<List<LatLonPoint>> list2 = routeSearch$DriveRouteQuery.d;
        if (list == null) {
            if (list2 != null) {
                return false;
            }
        } else if (!list.equals(list2)) {
            return false;
        }
        RouteSearch$FromAndTo routeSearch$FromAndTo = this.a;
        RouteSearch$FromAndTo routeSearch$FromAndTo2 = routeSearch$DriveRouteQuery.a;
        if (routeSearch$FromAndTo == null) {
            if (routeSearch$FromAndTo2 != null) {
                return false;
            }
        } else if (!routeSearch$FromAndTo.equals(routeSearch$FromAndTo2)) {
            return false;
        }
        if (this.b != routeSearch$DriveRouteQuery.b) {
            return false;
        }
        List<LatLonPoint> list3 = this.c;
        List<LatLonPoint> list4 = routeSearch$DriveRouteQuery.c;
        if (list3 == null) {
            if (list4 != null) {
                return false;
            }
        } else if (!list3.equals(list4) || this.f != routeSearch$DriveRouteQuery.isUseFerry() || this.g != routeSearch$DriveRouteQuery.g) {
            return false;
        }
        String str3 = this.i;
        String str4 = routeSearch$DriveRouteQuery.i;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        return true;
    }

    public String getAvoidRoad() {
        return this.e;
    }

    public List<List<LatLonPoint>> getAvoidpolygons() {
        return this.d;
    }

    public String getAvoidpolygonsStr() {
        StringBuffer stringBuffer = new StringBuffer();
        List<List<LatLonPoint>> list = this.d;
        if (list == null || list.size() == 0) {
            return null;
        }
        for (int i = 0; i < this.d.size(); i++) {
            List<LatLonPoint> list2 = this.d.get(i);
            for (int i2 = 0; i2 < list2.size(); i2++) {
                LatLonPoint latLonPoint = list2.get(i2);
                stringBuffer.append(latLonPoint.getLongitude());
                stringBuffer.append(",");
                stringBuffer.append(latLonPoint.getLatitude());
                if (i2 < list2.size() - 1) {
                    stringBuffer.append(";");
                }
            }
            if (i < this.d.size() - 1) {
                stringBuffer.append("|");
            }
        }
        return stringBuffer.toString();
    }

    public int getCarType() {
        return this.g;
    }

    public String getExclude() {
        return this.h;
    }

    public String getExtensions() {
        return this.i;
    }

    public RouteSearch$FromAndTo getFromAndTo() {
        return this.a;
    }

    public int getMode() {
        return this.b;
    }

    public List<LatLonPoint> getPassedByPoints() {
        return this.c;
    }

    public String getPassedPointStr() {
        StringBuffer stringBuffer = new StringBuffer();
        List<LatLonPoint> list = this.c;
        if (list == null || list.size() == 0) {
            return null;
        }
        for (int i = 0; i < this.c.size(); i++) {
            LatLonPoint latLonPoint = this.c.get(i);
            stringBuffer.append(latLonPoint.getLongitude());
            stringBuffer.append(",");
            stringBuffer.append(latLonPoint.getLatitude());
            if (i < this.c.size() - 1) {
                stringBuffer.append(";");
            }
        }
        return stringBuffer.toString();
    }

    public boolean hasAvoidRoad() {
        return !j.a(getAvoidRoad());
    }

    public boolean hasAvoidpolygons() {
        return !j.a(getAvoidpolygonsStr());
    }

    public boolean hasPassPoint() {
        return !j.a(getPassedPointStr());
    }

    public int hashCode() {
        String str = this.e;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        List<List<LatLonPoint>> list = this.d;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        RouteSearch$FromAndTo routeSearch$FromAndTo = this.a;
        int iHashCode3 = (((iHashCode2 + (routeSearch$FromAndTo == null ? 0 : routeSearch$FromAndTo.hashCode())) * 31) + this.b) * 31;
        List<LatLonPoint> list2 = this.c;
        return ((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.g;
    }

    public boolean isUseFerry() {
        return this.f;
    }

    public void setCarType(int i) {
        this.g = i;
    }

    public void setExclude(String str) {
        this.h = str;
    }

    public void setExtensions(String str) {
        this.i = str;
    }

    public void setUseFerry(boolean z) {
        this.f = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.b);
        parcel.writeTypedList(this.c);
        List<List<LatLonPoint>> list = this.d;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(list.size());
            Iterator<List<LatLonPoint>> it = this.d.iterator();
            while (it.hasNext()) {
                parcel.writeTypedList(it.next());
            }
        }
        parcel.writeString(this.e);
        parcel.writeInt(this.f ? 1 : 0);
        parcel.writeInt(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m17clone() throws CloneNotSupportedException {
        return clone();
    }

    public RouteSearch$DriveRouteQuery(RouteSearch$FromAndTo routeSearch$FromAndTo, int i, List<LatLonPoint> list, List<List<LatLonPoint>> list2, String str) {
        this.f = true;
        this.g = 0;
        this.h = null;
        this.i = "base";
        this.a = routeSearch$FromAndTo;
        this.b = i;
        this.c = list;
        this.d = list2;
        this.e = str;
    }

    public RouteSearch$DriveRouteQuery() {
        this.f = true;
        this.g = 0;
        this.h = null;
        this.i = "base";
    }
}
