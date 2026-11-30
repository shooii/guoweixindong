package com.amap.api.maps2d.model;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class a implements Parcelable$Creator<BitmapDescriptor> {
    public BitmapDescriptor a(Parcel parcel) {
        BitmapDescriptor bitmapDescriptor = new BitmapDescriptor(null);
        bitmapDescriptor.d = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        bitmapDescriptor.b = parcel.readInt();
        bitmapDescriptor.c = parcel.readInt();
        return bitmapDescriptor;
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ BitmapDescriptor createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ BitmapDescriptor[] newArray(int i) {
        return a(i);
    }

    public BitmapDescriptor[] a(int i) {
        return new BitmapDescriptor[i];
    }
}
