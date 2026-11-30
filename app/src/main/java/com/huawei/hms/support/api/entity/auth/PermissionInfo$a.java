package com.huawei.hms.support.api.entity.auth;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PermissionInfo$a implements Parcelable$Creator<PermissionInfo> {
    public PermissionInfo a(Parcel parcel) {
        return new PermissionInfo(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ PermissionInfo createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ PermissionInfo[] newArray(int i) {
        return a(i);
    }

    public PermissionInfo[] a(int i) {
        return new PermissionInfo[i];
    }
}
