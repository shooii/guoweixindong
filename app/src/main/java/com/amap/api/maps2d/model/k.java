package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class k implements Parcelable$Creator<TileOverlayOptions> {
    public TileOverlayOptions a(Parcel parcel) {
        int i = parcel.readInt();
        TileProvider tileProvider = (TileProvider) parcel.readValue(TileProvider.class.getClassLoader());
        boolean z = parcel.readByte() != 0;
        float f = parcel.readFloat();
        int i2 = parcel.readInt();
        int i3 = parcel.readInt();
        String string = parcel.readString();
        boolean z2 = parcel.readByte() != 0;
        boolean z3 = parcel.readByte() != 0;
        TileOverlayOptions tileOverlayOptions = new TileOverlayOptions(i, null, z, f);
        if (tileProvider != null) {
            tileOverlayOptions.tileProvider(tileProvider);
        }
        tileOverlayOptions.memCacheSize(i2);
        tileOverlayOptions.diskCacheSize(i3);
        tileOverlayOptions.diskCacheDir(string);
        tileOverlayOptions.memoryCacheEnabled(z2);
        tileOverlayOptions.diskCacheEnabled(z3);
        return tileOverlayOptions;
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ TileOverlayOptions createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ TileOverlayOptions[] newArray(int i) {
        return a(i);
    }

    public TileOverlayOptions[] a(int i) {
        return new TileOverlayOptions[i];
    }
}
