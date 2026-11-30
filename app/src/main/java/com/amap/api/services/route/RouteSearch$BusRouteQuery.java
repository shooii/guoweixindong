package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import com.amap.api.col.s.j;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RouteSearch$BusRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable$Creator<RouteSearch$BusRouteQuery> CREATOR = new RouteSearch$BusRouteQuery$1();
    private RouteSearch$FromAndTo a;
    private int b;
    private String c;
    private String d;
    private int e;
    private String f;

    public RouteSearch$BusRouteQuery(Parcel parcel) {
        this.f = "base";
        this.a = (RouteSearch$FromAndTo) parcel.readParcelable(RouteSearch$FromAndTo.class.getClassLoader());
        this.b = parcel.readInt();
        this.c = parcel.readString();
        this.e = parcel.readInt();
        this.d = parcel.readString();
        this.f = parcel.readString();
    }

    public RouteSearch$BusRouteQuery clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "RouteSearch", "BusRouteQueryclone");
        }
        RouteSearch$BusRouteQuery routeSearch$BusRouteQuery = new RouteSearch$BusRouteQuery(this.a, this.b, this.c, this.e);
        routeSearch$BusRouteQuery.setCityd(this.d);
        routeSearch$BusRouteQuery.setExtensions(this.f);
        return routeSearch$BusRouteQuery;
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
        RouteSearch$BusRouteQuery routeSearch$BusRouteQuery = (RouteSearch$BusRouteQuery) obj;
        String str = this.c;
        String str2 = routeSearch$BusRouteQuery.c;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.d;
        String str4 = routeSearch$BusRouteQuery.d;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.f;
        String str6 = routeSearch$BusRouteQuery.f;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        RouteSearch$FromAndTo routeSearch$FromAndTo = this.a;
        RouteSearch$FromAndTo routeSearch$FromAndTo2 = routeSearch$BusRouteQuery.a;
        if (routeSearch$FromAndTo == null) {
            if (routeSearch$FromAndTo2 != null) {
                return false;
            }
        } else if (!routeSearch$FromAndTo.equals(routeSearch$FromAndTo2)) {
            return false;
        }
        return this.b == routeSearch$BusRouteQuery.b && this.e == routeSearch$BusRouteQuery.e;
    }

    public String getCity() {
        return this.c;
    }

    public String getCityd() {
        return this.d;
    }

    public String getExtensions() {
        return this.f;
    }

    public RouteSearch$FromAndTo getFromAndTo() {
        return this.a;
    }

    public int getMode() {
        return this.b;
    }

    public int getNightFlag() {
        return this.e;
    }

    public int hashCode() {
        String str = this.c;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        RouteSearch$FromAndTo routeSearch$FromAndTo = this.a;
        int iHashCode2 = (((((iHashCode + (routeSearch$FromAndTo == null ? 0 : routeSearch$FromAndTo.hashCode())) * 31) + this.b) * 31) + this.e) * 31;
        String str2 = this.d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public void setCityd(String str) {
        this.d = str;
    }

    public void setExtensions(String str) {
        this.f = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.e);
        parcel.writeString(this.d);
        parcel.writeString(this.f);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m15clone() throws CloneNotSupportedException {
        return clone();
    }

    public RouteSearch$BusRouteQuery(RouteSearch$FromAndTo routeSearch$FromAndTo, int i, String str, int i2) {
        this.f = "base";
        this.a = routeSearch$FromAndTo;
        this.b = i;
        this.c = str;
        this.e = i2;
    }

    public RouteSearch$BusRouteQuery() {
        this.f = "base";
    }
}
