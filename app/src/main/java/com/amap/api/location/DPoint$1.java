package com.amap.api.location;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DPoint$1 implements Parcelable$Creator<DPoint> {
    private static DPoint a(Parcel parcel) {
        return new DPoint(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ DPoint createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ DPoint[] newArray(int i) {
        return a(i);
    }

    private static DPoint[] a(int i) {
        return new DPoint[i];
    }
}
