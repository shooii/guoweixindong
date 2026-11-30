package com.amap.api.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AMapLocation$1 implements Parcelable$Creator<AMapLocation> {
    private static AMapLocation a(Parcel parcel) {
        AMapLocation aMapLocation = new AMapLocation((Location) Location.CREATOR.createFromParcel(parcel));
        AMapLocation.a(aMapLocation, parcel.readString());
        AMapLocation.b(aMapLocation, parcel.readString());
        AMapLocation.c(aMapLocation, parcel.readString());
        aMapLocation.a = parcel.readString();
        AMapLocation.d(aMapLocation, parcel.readString());
        AMapLocation.e(aMapLocation, parcel.readString());
        AMapLocation.f(aMapLocation, parcel.readString());
        AMapLocation.g(aMapLocation, parcel.readString());
        AMapLocation.a(aMapLocation, parcel.readInt());
        AMapLocation.h(aMapLocation, parcel.readString());
        aMapLocation.b = parcel.readString();
        AMapLocation.a(aMapLocation, parcel.readInt() != 0);
        AMapLocation.b(aMapLocation, parcel.readInt() != 0);
        AMapLocation.a(aMapLocation, parcel.readDouble());
        AMapLocation.i(aMapLocation, parcel.readString());
        AMapLocation.b(aMapLocation, parcel.readInt());
        AMapLocation.b(aMapLocation, parcel.readDouble());
        AMapLocation.c(aMapLocation, parcel.readInt() != 0);
        AMapLocation.j(aMapLocation, parcel.readString());
        AMapLocation.k(aMapLocation, parcel.readString());
        AMapLocation.l(aMapLocation, parcel.readString());
        AMapLocation.m(aMapLocation, parcel.readString());
        AMapLocation.c(aMapLocation, parcel.readInt());
        AMapLocation.d(aMapLocation, parcel.readInt());
        AMapLocation.n(aMapLocation, parcel.readString());
        AMapLocation.o(aMapLocation, parcel.readString());
        AMapLocation.p(aMapLocation, parcel.readString());
        AMapLocation.e(aMapLocation, parcel.readInt());
        AMapLocation.f(aMapLocation, parcel.readInt());
        return aMapLocation;
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ AMapLocation createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ AMapLocation[] newArray(int i) {
        return a(i);
    }

    private static AMapLocation[] a(int i) {
        return new AMapLocation[i];
    }
}
