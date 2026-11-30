package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import com.amap.api.col.s.j;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RouteSearchV2$RideRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable$Creator<RouteSearchV2$RideRouteQuery> CREATOR = new RouteSearchV2$RideRouteQuery$1();
    private RouteSearchV2$FromAndTo a;
    private int b;

    public RouteSearchV2$RideRouteQuery(Parcel parcel) {
        this.b = 1;
        this.a = (RouteSearchV2$FromAndTo) parcel.readParcelable(RouteSearch$FromAndTo.class.getClassLoader());
        this.b = parcel.readInt();
    }

    public RouteSearchV2$RideRouteQuery clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "RouteSearchV2", "RideRouteQueryclone");
        }
        RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQuery = new RouteSearchV2$RideRouteQuery(this.a);
        routeSearchV2$RideRouteQuery.setShowFields(this.b);
        return routeSearchV2$RideRouteQuery;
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
        RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQuery = (RouteSearchV2$RideRouteQuery) obj;
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo = this.a;
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo2 = routeSearchV2$RideRouteQuery.a;
        if (routeSearchV2$FromAndTo == null) {
            if (routeSearchV2$FromAndTo2 != null) {
                return false;
            }
        } else if (!routeSearchV2$FromAndTo.equals(routeSearchV2$FromAndTo2)) {
            return false;
        }
        return this.b == routeSearchV2$RideRouteQuery.b;
    }

    public RouteSearchV2$FromAndTo getFromAndTo() {
        return this.a;
    }

    public int getShowFields() {
        return this.b;
    }

    public int hashCode() {
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo = this.a;
        return (((routeSearchV2$FromAndTo == null ? 0 : routeSearchV2$FromAndTo.hashCode()) + 31) * 31) + this.b;
    }

    public void setShowFields(int i) {
        this.b = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.b);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m25clone() throws CloneNotSupportedException {
        return clone();
    }

    public RouteSearchV2$RideRouteQuery(RouteSearchV2$FromAndTo routeSearchV2$FromAndTo) {
        this.b = 1;
        this.a = routeSearchV2$FromAndTo;
    }

    public RouteSearchV2$RideRouteQuery() {
        this.b = 1;
    }
}
