package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import com.amap.api.col.s.j;
import com.amap.api.services.core.LatLonPoint;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RouteSearch$TruckRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable$Creator<RouteSearch$TruckRouteQuery> CREATOR = new RouteSearch$TruckRouteQuery$1();
    private RouteSearch$FromAndTo a;
    private int b;
    private int c;
    private List<LatLonPoint> d;
    private float e;
    private float f;
    private float g;
    private float h;
    private float i;
    private String j;

    public RouteSearch$TruckRouteQuery(Parcel parcel) {
        this.b = 2;
        this.j = "base";
        this.a = (RouteSearch$FromAndTo) parcel.readParcelable(RouteSearch$FromAndTo.class.getClassLoader());
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.e = parcel.readFloat();
        this.f = parcel.readFloat();
        this.g = parcel.readFloat();
        this.h = parcel.readFloat();
        this.i = parcel.readFloat();
        this.j = parcel.readString();
    }

    public RouteSearch$TruckRouteQuery clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "RouteSearch", "TruckRouteQueryclone");
        }
        RouteSearch$TruckRouteQuery routeSearch$TruckRouteQuery = new RouteSearch$TruckRouteQuery(this.a, this.c, this.d, this.b);
        routeSearch$TruckRouteQuery.setExtensions(this.j);
        return routeSearch$TruckRouteQuery;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getExtensions() {
        return this.j;
    }

    public RouteSearch$FromAndTo getFromAndTo() {
        return this.a;
    }

    public int getMode() {
        return this.c;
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

    public float getTruckAxis() {
        return this.i;
    }

    public float getTruckHeight() {
        return this.e;
    }

    public float getTruckLoad() {
        return this.g;
    }

    public int getTruckSize() {
        return this.b;
    }

    public float getTruckWeight() {
        return this.h;
    }

    public float getTruckWidth() {
        return this.f;
    }

    public boolean hasPassPoint() {
        return !j.a(getPassedPointStr());
    }

    public void setExtensions(String str) {
        this.j = str;
    }

    public void setMode(int i) {
        this.c = i;
    }

    public void setTruckAxis(float f) {
        this.i = f;
    }

    public void setTruckHeight(float f) {
        this.e = f;
    }

    public void setTruckLoad(float f) {
        this.g = f;
    }

    public void setTruckSize(int i) {
        this.b = i;
    }

    public void setTruckWeight(float f) {
        this.h = f;
    }

    public void setTruckWidth(float f) {
        this.f = f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeTypedList(this.d);
        parcel.writeFloat(this.e);
        parcel.writeFloat(this.f);
        parcel.writeFloat(this.g);
        parcel.writeFloat(this.h);
        parcel.writeFloat(this.i);
        parcel.writeString(this.j);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m20clone() throws CloneNotSupportedException {
        return clone();
    }

    public RouteSearch$TruckRouteQuery(RouteSearch$FromAndTo routeSearch$FromAndTo, int i, List<LatLonPoint> list, int i2) {
        this.j = "base";
        this.a = routeSearch$FromAndTo;
        this.c = i;
        this.d = list;
        this.b = i2;
    }
}
