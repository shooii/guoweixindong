package com.amap.api.services.road;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Road$1 implements Parcelable$Creator<Road> {
    private static Road a(Parcel parcel) {
        return new Road(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Road createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Road[] newArray(int i) {
        return null;
    }
}
