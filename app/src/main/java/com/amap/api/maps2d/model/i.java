package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable$Creator;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class i implements Parcelable$Creator<PolylineOptions> {
    public PolylineOptions a(Parcel parcel) {
        PolylineOptions polylineOptions = new PolylineOptions();
        ArrayList arrayList = new ArrayList();
        parcel.readTypedList(arrayList, LatLng.CREATOR);
        float f = parcel.readFloat();
        int i = parcel.readInt();
        float f2 = parcel.readFloat();
        boolean z = parcel.readByte() == 1;
        polylineOptions.addAll(arrayList);
        polylineOptions.width(f);
        polylineOptions.color(i);
        polylineOptions.zIndex(f2);
        polylineOptions.visible(z);
        polylineOptions.a = parcel.readString();
        boolean z2 = parcel.readByte() == 1;
        boolean z3 = parcel.readByte() == 1;
        polylineOptions.geodesic(z2);
        polylineOptions.setDottedLine(z3);
        return polylineOptions;
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ PolylineOptions createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ PolylineOptions[] newArray(int i) {
        return a(i);
    }

    public PolylineOptions[] a(int i) {
        return new PolylineOptions[i];
    }
}
