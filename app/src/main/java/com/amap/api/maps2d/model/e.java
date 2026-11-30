package com.amap.api.maps2d.model;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable$Creator;
import com.amap.api.mapcore2d.cm;
import com.amap.api.maps2d.AMapException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class e implements Parcelable$Creator<LatLngBounds> {
    public LatLngBounds a(Parcel parcel) {
        LatLng latLng;
        LatLng latLng2;
        int i = parcel.readInt();
        try {
            latLng = (LatLng) parcel.readParcelable(LatLngBounds.class.getClassLoader());
            try {
                latLng2 = (LatLng) parcel.readParcelable(LatLngBounds.class.getClassLoader());
            } catch (BadParcelableException e) {
                e = e;
                cm.a(e, "LatLngBoundsCreator", "createFromParcel");
                latLng2 = null;
            }
        } catch (BadParcelableException e2) {
            e = e2;
            latLng = null;
        }
        try {
            return new LatLngBounds(i, latLng, latLng2);
        } catch (AMapException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ LatLngBounds createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ LatLngBounds[] newArray(int i) {
        return a(i);
    }

    public LatLngBounds[] a(int i) {
        return new LatLngBounds[i];
    }

    public static void a(LatLngBounds latLngBounds, Parcel parcel, int i) {
        parcel.writeInt(latLngBounds.a());
        parcel.writeParcelable(latLngBounds.southwest, i);
        parcel.writeParcelable(latLngBounds.northeast, i);
    }
}
