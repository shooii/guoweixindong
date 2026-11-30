package com.huawei.hms.support.api.entity.auth;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Scope$a implements Parcelable$Creator<Scope> {
    public Scope a(Parcel parcel) {
        return new Scope(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ Scope createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ Scope[] newArray(int i) {
        return a(i);
    }

    public Scope[] a(int i) {
        return new Scope[i];
    }
}
