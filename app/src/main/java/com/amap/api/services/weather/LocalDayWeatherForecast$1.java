package com.amap.api.services.weather;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class LocalDayWeatherForecast$1 implements Parcelable$Creator<LocalDayWeatherForecast> {
    private static LocalDayWeatherForecast a(Parcel parcel) {
        return new LocalDayWeatherForecast(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ LocalDayWeatherForecast createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ LocalDayWeatherForecast[] newArray(int i) {
        return null;
    }
}
