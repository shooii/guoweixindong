package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class IndoorData$1 implements Parcelable$Creator<IndoorData> {
    private static IndoorData a(Parcel parcel) {
        return new IndoorData(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ IndoorData createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ IndoorData[] newArray(int i) {
        return a(i);
    }

    private static IndoorData[] a(int i) {
        return new IndoorData[i];
    }
}
