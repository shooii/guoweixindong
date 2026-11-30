package com.huawei.hms.push;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RemoteMessage$a implements Parcelable$Creator<RemoteMessage> {
    public RemoteMessage a(Parcel parcel) {
        return new RemoteMessage(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ RemoteMessage createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ RemoteMessage[] newArray(int i) {
        return a(i);
    }

    public RemoteMessage[] a(int i) {
        return new RemoteMessage[i];
    }
}
