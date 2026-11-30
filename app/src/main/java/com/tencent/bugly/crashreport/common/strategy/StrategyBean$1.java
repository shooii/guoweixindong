package com.tencent.bugly.crashreport.common.strategy;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class StrategyBean$1 implements Parcelable$Creator<StrategyBean> {
    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ StrategyBean createFromParcel(Parcel parcel) {
        return new StrategyBean(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ StrategyBean[] newArray(int i) {
        return new StrategyBean[i];
    }
}
