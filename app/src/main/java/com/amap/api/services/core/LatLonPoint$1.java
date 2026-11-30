package com.amap.api.services.core;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class LatLonPoint$1 implements Parcelable$Creator<LatLonPoint> {
    private static LatLonPoint a(Parcel parcel) {
        return new LatLonPoint(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ LatLonPoint createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ LatLonPoint[] newArray(int i) {
        return a(i);
    }

    private static LatLonPoint[] a(int i) {
        return new LatLonPoint[i];
    }
}
