package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class BusRouteResultV2 extends RouteResult implements Parcelable {
    public static final Parcelable$Creator<BusRouteResultV2> CREATOR = new BusRouteResultV2$1();
    private float a;
    private List<BusPathV2> b;
    private RouteSearchV2$BusRouteQuery c;
    private float d;

    public BusRouteResultV2(Parcel parcel) {
        super(parcel);
        this.b = new ArrayList();
        this.a = parcel.readFloat();
        this.b = parcel.createTypedArrayList(BusPathV2.CREATOR);
        this.c = (RouteSearchV2$BusRouteQuery) parcel.readParcelable(RouteSearchV2$BusRouteQuery.class.getClassLoader());
        this.d = parcel.readFloat();
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RouteSearchV2$BusRouteQuery getBusQuery() {
        return this.c;
    }

    public float getDistance() {
        return this.d;
    }

    public List<BusPathV2> getPaths() {
        return this.b;
    }

    public float getTaxiCost() {
        return this.a;
    }

    public void setBusQuery(RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery) {
        this.c = routeSearchV2$BusRouteQuery;
    }

    public void setDistance(float f) {
        this.d = f;
    }

    public void setPaths(List<BusPathV2> list) {
        this.b = list;
    }

    public void setTaxiCost(float f) {
        this.a = f;
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.a);
        parcel.writeTypedList(this.b);
        parcel.writeParcelable(this.c, i);
        parcel.writeFloat(this.d);
    }

    public BusRouteResultV2() {
        this.b = new ArrayList();
    }
}
