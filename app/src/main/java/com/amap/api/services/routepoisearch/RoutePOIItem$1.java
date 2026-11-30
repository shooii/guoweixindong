package com.amap.api.services.routepoisearch;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RoutePOIItem$1 implements Parcelable$Creator<RoutePOIItem> {
    private static RoutePOIItem a(Parcel parcel) {
        return new RoutePOIItem(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ RoutePOIItem createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ RoutePOIItem[] newArray(int i) {
        return a(i);
    }

    private static RoutePOIItem[] a(int i) {
        return new RoutePOIItem[i];
    }
}
