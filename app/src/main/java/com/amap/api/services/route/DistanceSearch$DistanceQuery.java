package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import com.amap.api.col.s.j;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DistanceSearch$DistanceQuery implements Parcelable, Cloneable {
    public static final Parcelable$Creator<DistanceSearch$DistanceQuery> CREATOR = new DistanceSearch$DistanceQuery$1();
    private int a;
    private List<LatLonPoint> b;
    private LatLonPoint c;
    private String d;
    private int e;

    public DistanceSearch$DistanceQuery(Parcel parcel) {
        this.a = 1;
        this.b = new ArrayList();
        this.d = "base";
        this.e = 4;
        this.a = parcel.readInt();
        this.b = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.c = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.d = parcel.readString();
        this.e = parcel.readInt();
    }

    public void addOrigins(LatLonPoint... latLonPointArr) {
        for (LatLonPoint latLonPoint : latLonPointArr) {
            if (latLonPoint != null) {
                this.b.add(latLonPoint);
            }
        }
    }

    public DistanceSearch$DistanceQuery clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "DistanceSearch", "DistanceQueryclone");
        }
        DistanceSearch$DistanceQuery distanceSearch$DistanceQuery = new DistanceSearch$DistanceQuery();
        distanceSearch$DistanceQuery.setType(this.a);
        distanceSearch$DistanceQuery.setOrigins(this.b);
        distanceSearch$DistanceQuery.setDestination(this.c);
        distanceSearch$DistanceQuery.setExtensions(this.d);
        distanceSearch$DistanceQuery.setMode(this.e);
        return distanceSearch$DistanceQuery;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLonPoint getDestination() {
        return this.c;
    }

    public String getExtensions() {
        return this.d;
    }

    public int getMode() {
        return this.e;
    }

    public List<LatLonPoint> getOrigins() {
        return this.b;
    }

    public int getType() {
        return this.a;
    }

    public void setDestination(LatLonPoint latLonPoint) {
        this.c = latLonPoint;
    }

    public void setExtensions(String str) {
        this.d = str;
    }

    public void setMode(int i) {
        this.e = i;
    }

    public void setOrigins(List<LatLonPoint> list) {
        if (list != null) {
            this.b = list;
        }
    }

    public void setType(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeTypedList(this.b);
        parcel.writeParcelable(this.c, i);
        parcel.writeString(this.d);
        parcel.writeInt(this.e);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m14clone() throws CloneNotSupportedException {
        return clone();
    }

    public DistanceSearch$DistanceQuery() {
        this.a = 1;
        this.b = new ArrayList();
        this.d = "base";
        this.e = 4;
    }
}
