package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Railway$1 implements Parcelable$Creator<Railway> {
    private static Railway a(Parcel parcel) {
        return new Railway(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Railway createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Railway[] newArray(int i) {
        return a(i);
    }

    private static Railway[] a(int i) {
        return new Railway[i];
    }
}
