package com.amap.api.services.district;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DistrictResult$1 implements Parcelable$Creator<DistrictResult> {
    final /* synthetic */ DistrictResult a;

    public DistrictResult$1(DistrictResult districtResult) {
        this.a = districtResult;
    }

    private static DistrictResult a(Parcel parcel) {
        return new DistrictResult(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ DistrictResult createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ DistrictResult[] newArray(int i) {
        return a(i);
    }

    private static DistrictResult[] a(int i) {
        return new DistrictResult[i];
    }
}
