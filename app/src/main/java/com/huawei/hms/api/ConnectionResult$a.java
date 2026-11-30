package com.huawei.hms.api;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConnectionResult$a implements Parcelable$Creator<ConnectionResult> {
    public ConnectionResult a(Parcel parcel) {
        return new ConnectionResult(parcel, (ConnectionResult$a) null);
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ ConnectionResult createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ ConnectionResult[] newArray(int i) {
        return a(i);
    }

    public ConnectionResult[] a(int i) {
        return new ConnectionResult[i];
    }
}
