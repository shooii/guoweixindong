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
public class RouteSearchV2$DriveRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable$Creator<RouteSearchV2$DriveRouteQuery> CREATOR = new RouteSearchV2$DriveRouteQuery$1();
    private RouteSearchV2$FromAndTo a;
    private RouteSearchV2$NewEnergy b;
    private int c;
    private List<LatLonPoint> d;
    private List<List<LatLonPoint>> e;
    private String f;
    private boolean g;
    private int h;
    private String i;
    private int j;

    public RouteSearchV2$DriveRouteQuery(Parcel parcel) {
        this.c = RouteSearchV2$DrivingStrategy.DEFAULT.getValue();
        this.g = true;
        this.h = 0;
        this.i = null;
        this.j = 1;
        this.a = (RouteSearchV2$FromAndTo) parcel.readParcelable(RouteSearchV2$FromAndTo.class.getClassLoader());
        this.c = parcel.readInt();
        this.d = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        int i = parcel.readInt();
        if (i == 0) {
            this.e = null;
        } else {
            this.e = new ArrayList();
        }
        for (int i2 = 0; i2 < i; i2++) {
            this.e.add(parcel.createTypedArrayList(LatLonPoint.CREATOR));
        }
        this.f = parcel.readString();
        this.g = parcel.readInt() == 1;
        this.h = parcel.readInt();
        this.i = parcel.readString();
        this.j = parcel.readInt();
    }

    public RouteSearchV2$DriveRouteQuery clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "RouteSearchV2", "DriveRouteQueryclone");
        }
        RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQuery = new RouteSearchV2$DriveRouteQuery(this.a, RouteSearchV2$DrivingStrategy.fromValue(this.c), this.d, this.e, this.f);
        routeSearchV2$DriveRouteQuery.setUseFerry(this.g);
        routeSearchV2$DriveRouteQuery.setCarType(this.h);
        routeSearchV2$DriveRouteQuery.setExclude(this.i);
        routeSearchV2$DriveRouteQuery.setShowFields(this.j);
        routeSearchV2$DriveRouteQuery.setNewEnergy(this.b);
        return routeSearchV2$DriveRouteQuery;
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
        RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQuery = (RouteSearchV2$DriveRouteQuery) obj;
        String str = this.f;
        String str2 = routeSearchV2$DriveRouteQuery.f;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        List<List<LatLonPoint>> list = this.e;
        List<List<LatLonPoint>> list2 = routeSearchV2$DriveRouteQuery.e;
        if (list == null) {
            if (list2 != null) {
                return false;
            }
        } else if (!list.equals(list2)) {
            return false;
        }
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo = this.a;
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo2 = routeSearchV2$DriveRouteQuery.a;
        if (routeSearchV2$FromAndTo == null) {
            if (routeSearchV2$FromAndTo2 != null) {
                return false;
            }
        } else if (!routeSearchV2$FromAndTo.equals(routeSearchV2$FromAndTo2)) {
            return false;
        }
        if (this.c != routeSearchV2$DriveRouteQuery.c) {
            return false;
        }
        List<LatLonPoint> list3 = this.d;
        List<LatLonPoint> list4 = routeSearchV2$DriveRouteQuery.d;
        if (list3 == null) {
            if (list4 != null) {
                return false;
            }
        } else if (!list3.equals(list4) || this.g != routeSearchV2$DriveRouteQuery.isUseFerry() || this.h != routeSearchV2$DriveRouteQuery.h || this.j != routeSearchV2$DriveRouteQuery.j) {
            return false;
        }
        return true;
    }

    public String getAvoidRoad() {
        return this.f;
    }

    public List<List<LatLonPoint>> getAvoidpolygons() {
        return this.e;
    }

    public String getAvoidpolygonsStr() {
        StringBuffer stringBuffer = new StringBuffer();
        List<List<LatLonPoint>> list = this.e;
        if (list == null || list.size() == 0) {
            return null;
        }
        for (int i = 0; i < this.e.size(); i++) {
            List<LatLonPoint> list2 = this.e.get(i);
            for (int i2 = 0; i2 < list2.size(); i2++) {
                LatLonPoint latLonPoint = list2.get(i2);
                stringBuffer.append(latLonPoint.getLongitude());
                stringBuffer.append(",");
                stringBuffer.append(latLonPoint.getLatitude());
                if (i2 < list2.size() - 1) {
                    stringBuffer.append(";");
                }
            }
            if (i < this.e.size() - 1) {
                stringBuffer.append("|");
            }
        }
        return stringBuffer.toString();
    }

    public int getCarType() {
        return this.h;
    }

    public String getExclude() {
        return this.i;
    }

    public RouteSearchV2$FromAndTo getFromAndTo() {
        return this.a;
    }

    public RouteSearchV2$DrivingStrategy getMode() {
        return RouteSearchV2$DrivingStrategy.fromValue(this.c);
    }

    public RouteSearchV2$NewEnergy getNewEnergy() {
        return this.b;
    }

    public List<LatLonPoint> getPassedByPoints() {
        return this.d;
    }

    public String getPassedPointStr() {
        StringBuffer stringBuffer = new StringBuffer();
        List<LatLonPoint> list = this.d;
        if (list == null || list.size() == 0) {
            return null;
        }
        for (int i = 0; i < this.d.size(); i++) {
            LatLonPoint latLonPoint = this.d.get(i);
            stringBuffer.append(latLonPoint.getLongitude());
            stringBuffer.append(",");
            stringBuffer.append(latLonPoint.getLatitude());
            if (i < this.d.size() - 1) {
                stringBuffer.append(";");
            }
        }
        return stringBuffer.toString();
    }

    public int getShowFields() {
        return this.j;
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
        String str = this.f;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        List<List<LatLonPoint>> list = this.e;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo = this.a;
        int iHashCode3 = (((iHashCode2 + (routeSearchV2$FromAndTo == null ? 0 : routeSearchV2$FromAndTo.hashCode())) * 31) + this.c) * 31;
        List<LatLonPoint> list2 = this.d;
        return ((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.h;
    }

    public boolean isUseFerry() {
        return this.g;
    }

    public void setCarType(int i) {
        this.h = i;
    }

    public void setExclude(String str) {
        this.i = str;
    }

    public void setNewEnergy(RouteSearchV2$NewEnergy routeSearchV2$NewEnergy) {
        this.b = routeSearchV2$NewEnergy;
    }

    public void setShowFields(int i) {
        this.j = i;
    }

    public void setUseFerry(boolean z) {
        this.g = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.c);
        parcel.writeTypedList(this.d);
        List<List<LatLonPoint>> list = this.e;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(list.size());
            Iterator<List<LatLonPoint>> it = this.e.iterator();
            while (it.hasNext()) {
                parcel.writeTypedList(it.next());
            }
        }
        parcel.writeString(this.f);
        parcel.writeInt(this.g ? 1 : 0);
        parcel.writeInt(this.h);
        parcel.writeString(this.i);
        parcel.writeInt(this.j);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m23clone() throws CloneNotSupportedException {
        return clone();
    }

    public RouteSearchV2$DriveRouteQuery(RouteSearchV2$FromAndTo routeSearchV2$FromAndTo, RouteSearchV2$DrivingStrategy routeSearchV2$DrivingStrategy, List<LatLonPoint> list, List<List<LatLonPoint>> list2, String str) {
        this.c = RouteSearchV2$DrivingStrategy.DEFAULT.getValue();
        this.g = true;
        this.h = 0;
        this.i = null;
        this.j = 1;
        this.a = routeSearchV2$FromAndTo;
        this.c = routeSearchV2$DrivingStrategy.getValue();
        this.d = list;
        this.e = list2;
        this.f = str;
    }

    public RouteSearchV2$DriveRouteQuery() {
        this.c = RouteSearchV2$DrivingStrategy.DEFAULT.getValue();
        this.g = true;
        this.h = 0;
        this.i = null;
        this.j = 1;
    }
}
