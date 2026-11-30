package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class BusPathV2$1 implements Parcelable$Creator<BusPathV2> {
    private static BusPathV2 a(Parcel parcel) {
        return new BusPathV2(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ BusPathV2 createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ BusPathV2[] newArray(int i) {
        return null;
    }
}
