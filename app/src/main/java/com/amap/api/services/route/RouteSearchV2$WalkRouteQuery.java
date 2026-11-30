package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import com.amap.api.col.s.j;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RouteSearchV2$WalkRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable$Creator<RouteSearchV2$WalkRouteQuery> CREATOR = new RouteSearchV2$WalkRouteQuery$1();
    private RouteSearchV2$FromAndTo a;
    private int b;
    private boolean c;
    private int d;

    public RouteSearchV2$WalkRouteQuery(Parcel parcel) {
        this.b = 1;
        this.c = false;
        this.d = 1;
        this.a = (RouteSearchV2$FromAndTo) parcel.readParcelable(RouteSearchV2$FromAndTo.class.getClassLoader());
        this.c = parcel.readBoolean();
        this.d = parcel.readInt();
        this.b = parcel.readInt();
    }

    public RouteSearchV2$WalkRouteQuery clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "RouteSearchV2", "WalkRouteQueryclone");
        }
        RouteSearchV2$WalkRouteQuery routeSearchV2$WalkRouteQuery = new RouteSearchV2$WalkRouteQuery(this.a);
        routeSearchV2$WalkRouteQuery.setShowFields(this.b);
        routeSearchV2$WalkRouteQuery.setIndoor(this.c);
        routeSearchV2$WalkRouteQuery.setAlternativeRoute(this.d);
        return routeSearchV2$WalkRouteQuery;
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
        RouteSearchV2$WalkRouteQuery routeSearchV2$WalkRouteQuery = (RouteSearchV2$WalkRouteQuery) obj;
        if (this.b == routeSearchV2$WalkRouteQuery.b && this.c == routeSearchV2$WalkRouteQuery.c && this.d == routeSearchV2$WalkRouteQuery.d) {
            return this.a.equals(routeSearchV2$WalkRouteQuery.a);
        }
        return false;
    }

    public int getAlternativeRoute() {
        return this.d;
    }

    public RouteSearchV2$FromAndTo getFromAndTo() {
        return this.a;
    }

    public int getShowFields() {
        return this.b;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b) * 31) + (this.c ? 1 : 0)) * 31) + this.d;
    }

    public boolean isIndoor() {
        return this.c;
    }

    public void setAlternativeRoute(int i) {
        this.d = i;
    }

    public void setIndoor(boolean z) {
        this.c = z;
    }

    public void setShowFields(int i) {
        this.b = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeBoolean(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.b);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m26clone() throws CloneNotSupportedException {
        return clone();
    }

    public RouteSearchV2$WalkRouteQuery(RouteSearchV2$FromAndTo routeSearchV2$FromAndTo) {
        this.b = 1;
        this.c = false;
        this.d = 1;
        this.a = routeSearchV2$FromAndTo;
    }

    public RouteSearchV2$WalkRouteQuery() {
        this.b = 1;
        this.c = false;
        this.d = 1;
    }
}
