package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f implements Parcelable$Creator<LatLng> {
    public LatLng a(Parcel parcel) {
        return new LatLng(parcel.readDouble(), parcel.readDouble());
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ LatLng createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ LatLng[] newArray(int i) {
        return a(i);
    }

    public LatLng[] a(int i) {
        return new LatLng[i];
    }
}
