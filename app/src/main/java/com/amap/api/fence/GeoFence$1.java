package com.amap.api.fence;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class GeoFence$1 implements Parcelable$Creator<GeoFence> {
    private static GeoFence a(Parcel parcel) {
        return new GeoFence(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ GeoFence createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ GeoFence[] newArray(int i) {
        return a(i);
    }

    private static GeoFence[] a(int i) {
        return new GeoFence[i];
    }
}
