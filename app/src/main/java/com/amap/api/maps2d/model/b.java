package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class b implements Parcelable$Creator<CameraPosition> {
    public CameraPosition a(Parcel parcel) {
        float f = parcel.readFloat();
        float f2 = parcel.readFloat();
        float f3 = parcel.readFloat();
        return new CameraPosition(new LatLng(f2, f3), parcel.readFloat(), parcel.readFloat(), f);
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ CameraPosition createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ CameraPosition[] newArray(int i) {
        return a(i);
    }

    public CameraPosition[] a(int i) {
        return new CameraPosition[i];
    }
}
