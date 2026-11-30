package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DriveRouteResultV2$1 implements Parcelable$Creator<DriveRouteResultV2> {
    private static DriveRouteResultV2 a(Parcel parcel) {
        return new DriveRouteResultV2(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ DriveRouteResultV2 createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ DriveRouteResultV2[] newArray(int i) {
        return a(i);
    }

    private static DriveRouteResultV2[] a(int i) {
        return new DriveRouteResultV2[i];
    }
}
