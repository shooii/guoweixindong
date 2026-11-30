package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import com.amap.api.col.s.j;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RouteSearch$DrivePlanQuery implements Parcelable, Cloneable {
    public static final Parcelable$Creator<RouteSearch$DrivePlanQuery> CREATOR = new RouteSearch$DrivePlanQuery$1();
    private RouteSearch$FromAndTo a;
    private String b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;

    public RouteSearch$DrivePlanQuery(Parcel parcel) {
        this.c = 1;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 48;
        this.a = (RouteSearch$FromAndTo) parcel.readParcelable(RouteSearch$FromAndTo.class.getClassLoader());
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
    }

    public RouteSearch$DrivePlanQuery clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "RouteSearch", "DriveRouteQueryclone");
        }
        RouteSearch$DrivePlanQuery routeSearch$DrivePlanQuery = new RouteSearch$DrivePlanQuery(this.a, this.e, this.f, this.g);
        routeSearch$DrivePlanQuery.setDestParentPoiID(this.b);
        routeSearch$DrivePlanQuery.setMode(this.c);
        routeSearch$DrivePlanQuery.setCarType(this.d);
        return routeSearch$DrivePlanQuery;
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
        RouteSearch$DrivePlanQuery routeSearch$DrivePlanQuery = (RouteSearch$DrivePlanQuery) obj;
        RouteSearch$FromAndTo routeSearch$FromAndTo = this.a;
        RouteSearch$FromAndTo routeSearch$FromAndTo2 = routeSearch$DrivePlanQuery.a;
        if (routeSearch$FromAndTo == null) {
            if (routeSearch$FromAndTo2 != null) {
                return false;
            }
        } else if (!routeSearch$FromAndTo.equals(routeSearch$FromAndTo2)) {
            return false;
        }
        String str = this.b;
        String str2 = routeSearch$DrivePlanQuery.b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return this.c == routeSearch$DrivePlanQuery.c && this.d == routeSearch$DrivePlanQuery.d && this.e == routeSearch$DrivePlanQuery.e && this.f == routeSearch$DrivePlanQuery.f && this.g == routeSearch$DrivePlanQuery.g;
    }

    public int getCarType() {
        return this.d;
    }

    public int getCount() {
        return this.g;
    }

    public String getDestParentPoiID() {
        return this.b;
    }

    public int getFirstTime() {
        return this.e;
    }

    public RouteSearch$FromAndTo getFromAndTo() {
        return this.a;
    }

    public int getInterval() {
        return this.f;
    }

    public int getMode() {
        return this.c;
    }

    public int hashCode() {
        RouteSearch$FromAndTo routeSearch$FromAndTo = this.a;
        int iHashCode = ((routeSearch$FromAndTo == null ? 0 : routeSearch$FromAndTo.hashCode()) + 31) * 31;
        String str = this.b;
        return ((((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g;
    }

    public void setCarType(int i) {
        this.d = i;
    }

    public void setDestParentPoiID(String str) {
        this.b = str;
    }

    public void setMode(int i) {
        this.c = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m16clone() throws CloneNotSupportedException {
        return clone();
    }

    public RouteSearch$DrivePlanQuery() {
        this.c = 1;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 48;
    }

    public RouteSearch$DrivePlanQuery(RouteSearch$FromAndTo routeSearch$FromAndTo, int i, int i2, int i3) {
        this.c = 1;
        this.d = 0;
        this.a = routeSearch$FromAndTo;
        this.e = i;
        this.f = i2;
        this.g = i3;
    }
}
