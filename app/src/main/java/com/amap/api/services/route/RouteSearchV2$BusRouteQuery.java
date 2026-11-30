package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import com.amap.api.col.s.j;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RouteSearchV2$BusRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable$Creator<RouteSearchV2$BusRouteQuery> CREATOR = new RouteSearchV2$BusRouteQuery$1();
    private RouteSearchV2$FromAndTo a;
    private int b;
    private String c;
    private String d;
    private String e;
    private String f;
    private int g;
    private String h;
    private String i;
    private String j;
    private String k;
    private int l;
    private int m;
    private int n;
    private int o;

    public RouteSearchV2$BusRouteQuery(Parcel parcel) {
        this.b = 0;
        this.g = 0;
        this.l = 5;
        this.m = 0;
        this.n = 4;
        this.o = 1;
        this.a = (RouteSearchV2$FromAndTo) parcel.readParcelable(RouteSearchV2$FromAndTo.class.getClassLoader());
        this.b = parcel.readInt();
        this.c = parcel.readString();
        this.g = parcel.readInt();
        this.d = parcel.readString();
        this.o = parcel.readInt();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.n = parcel.readInt();
        this.m = parcel.readInt();
        this.l = parcel.readInt();
        this.j = parcel.readString();
        this.k = parcel.readString();
    }

    public RouteSearchV2$BusRouteQuery clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "RouteSearchV2", "BusRouteQueryclone");
        }
        RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery = new RouteSearchV2$BusRouteQuery(this.a, this.b, this.c, this.g);
        routeSearchV2$BusRouteQuery.setCityd(this.d);
        routeSearchV2$BusRouteQuery.setShowFields(this.o);
        routeSearchV2$BusRouteQuery.setDate(this.e);
        routeSearchV2$BusRouteQuery.setTime(this.f);
        routeSearchV2$BusRouteQuery.setAd1(this.j);
        routeSearchV2$BusRouteQuery.setAd2(this.k);
        routeSearchV2$BusRouteQuery.setOriginPoiId(this.h);
        routeSearchV2$BusRouteQuery.setDestinationPoiId(this.i);
        routeSearchV2$BusRouteQuery.setMaxTrans(this.n);
        routeSearchV2$BusRouteQuery.setMultiExport(this.m);
        routeSearchV2$BusRouteQuery.setAlternativeRoute(this.l);
        return routeSearchV2$BusRouteQuery;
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
        RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery = (RouteSearchV2$BusRouteQuery) obj;
        if (this.b == routeSearchV2$BusRouteQuery.b && this.g == routeSearchV2$BusRouteQuery.g && this.h.equals(routeSearchV2$BusRouteQuery.h) && this.i.equals(routeSearchV2$BusRouteQuery.i) && this.l == routeSearchV2$BusRouteQuery.l && this.m == routeSearchV2$BusRouteQuery.m && this.n == routeSearchV2$BusRouteQuery.n && this.o == routeSearchV2$BusRouteQuery.o && this.a.equals(routeSearchV2$BusRouteQuery.a) && this.c.equals(routeSearchV2$BusRouteQuery.c) && this.d.equals(routeSearchV2$BusRouteQuery.d) && this.e.equals(routeSearchV2$BusRouteQuery.e) && this.f.equals(routeSearchV2$BusRouteQuery.f) && this.j.equals(routeSearchV2$BusRouteQuery.j)) {
            return this.k.equals(routeSearchV2$BusRouteQuery.k);
        }
        return false;
    }

    public String getAd1() {
        return this.j;
    }

    public String getAd2() {
        return this.k;
    }

    public int getAlternativeRoute() {
        return this.l;
    }

    public String getCity() {
        return this.c;
    }

    public String getCityd() {
        return this.d;
    }

    public String getDate() {
        return this.e;
    }

    public String getDestinationPoiId() {
        return this.i;
    }

    public RouteSearchV2$FromAndTo getFromAndTo() {
        return this.a;
    }

    public int getMaxTrans() {
        return this.n;
    }

    public int getMode() {
        return this.b;
    }

    public int getMultiExport() {
        return this.m;
    }

    public int getNightFlag() {
        return this.g;
    }

    public String getOriginPoiId() {
        return this.h;
    }

    public int getShowFields() {
        return this.o;
    }

    public String getTime() {
        return this.f;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l) * 31) + this.m) * 31) + this.n) * 31) + this.o;
    }

    public void setAd1(String str) {
        this.j = str;
    }

    public void setAd2(String str) {
        this.k = str;
    }

    public void setAlternativeRoute(int i) {
        this.l = i;
    }

    public void setCityd(String str) {
        this.d = str;
    }

    public void setDate(String str) {
        this.e = str;
    }

    public void setDestinationPoiId(String str) {
        this.i = str;
    }

    public void setMaxTrans(int i) {
        this.n = i;
    }

    public void setMultiExport(int i) {
        this.m = i;
    }

    public void setOriginPoiId(String str) {
        this.h = str;
    }

    public void setShowFields(int i) {
        this.o = i;
    }

    public void setTime(String str) {
        this.f = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.g);
        parcel.writeString(this.d);
        parcel.writeInt(this.o);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.n);
        parcel.writeInt(this.m);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m22clone() throws CloneNotSupportedException {
        return clone();
    }

    public RouteSearchV2$BusRouteQuery(RouteSearchV2$FromAndTo routeSearchV2$FromAndTo, int i, String str, int i2) {
        this.l = 5;
        this.m = 0;
        this.n = 4;
        this.o = 1;
        this.a = routeSearchV2$FromAndTo;
        this.b = i;
        this.c = str;
        this.g = i2;
    }

    public RouteSearchV2$BusRouteQuery() {
        this.b = 0;
        this.g = 0;
        this.l = 5;
        this.m = 0;
        this.n = 4;
        this.o = 1;
    }
}
