package com.tencent.bugly.crashreport.crash;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CrashDetailBean$1 implements Parcelable$Creator<CrashDetailBean> {
    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ CrashDetailBean createFromParcel(Parcel parcel) {
        return new CrashDetailBean(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ CrashDetailBean[] newArray(int i) {
        return new CrashDetailBean[i];
    }
}
