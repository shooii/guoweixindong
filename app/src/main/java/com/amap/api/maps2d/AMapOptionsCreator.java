package com.amap.api.maps2d;

import android.os.Parcel;
import android.os.Parcelable$Creator;
import com.amap.api.maps2d.model.CameraPosition;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AMapOptionsCreator implements Parcelable$Creator<AMapOptions> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable$Creator
    public AMapOptions createFromParcel(Parcel parcel) {
        AMapOptions aMapOptions = new AMapOptions();
        CameraPosition cameraPosition = (CameraPosition) parcel.readParcelable(CameraPosition.class.getClassLoader());
        aMapOptions.mapType(parcel.readInt());
        aMapOptions.camera(cameraPosition);
        boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
        if (zArrCreateBooleanArray != null && zArrCreateBooleanArray.length >= 6) {
            aMapOptions.scrollGesturesEnabled(zArrCreateBooleanArray[0]);
            aMapOptions.zoomGesturesEnabled(zArrCreateBooleanArray[1]);
            aMapOptions.zoomControlsEnabled(zArrCreateBooleanArray[2]);
            aMapOptions.zOrderOnTop(zArrCreateBooleanArray[3]);
            aMapOptions.compassEnabled(zArrCreateBooleanArray[4]);
            aMapOptions.scaleControlsEnabled(zArrCreateBooleanArray[5]);
        }
        return aMapOptions;
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ AMapOptions[] newArray(int i) {
        return newArray(i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable$Creator
    public AMapOptions[] newArray(int i) {
        return new AMapOptions[i];
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ AMapOptions createFromParcel(Parcel parcel) {
        return createFromParcel(parcel);
    }
}
