package com.amap.api.services.cloud;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CloudItemDetail$1 implements Parcelable$Creator<CloudItemDetail> {
    private static CloudItemDetail a(Parcel parcel) {
        return new CloudItemDetail(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ CloudItemDetail createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ CloudItemDetail[] newArray(int i) {
        return a(i);
    }

    private static CloudItemDetail[] a(int i) {
        return new CloudItemDetail[i];
    }
}
