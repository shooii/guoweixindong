package com.amap.api.maps2d.model;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable$Creator;
import com.amap.api.mapcore2d.cm;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class l implements Parcelable$Creator<VisibleRegion> {
    public VisibleRegion a(Parcel parcel) {
        BadParcelableException badParcelableException;
        LatLng latLng;
        LatLng latLng2;
        LatLng latLng3;
        LatLng latLng4;
        LatLngBounds latLngBounds;
        int i = parcel.readInt();
        try {
            latLng = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
            try {
                latLng2 = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
                try {
                    latLng3 = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
                    try {
                        latLng4 = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
                        try {
                            latLngBounds = (LatLngBounds) parcel.readParcelable(LatLngBounds.class.getClassLoader());
                        } catch (BadParcelableException e) {
                            badParcelableException = e;
                            cm.a(badParcelableException, "VisibleRegionCreator", "createFromParcel");
                            latLngBounds = null;
                        }
                    } catch (BadParcelableException e2) {
                        badParcelableException = e2;
                        latLng4 = null;
                    }
                } catch (BadParcelableException e3) {
                    badParcelableException = e3;
                    latLng3 = null;
                    latLng4 = latLng3;
                    cm.a(badParcelableException, "VisibleRegionCreator", "createFromParcel");
                    latLngBounds = null;
                    return new VisibleRegion(i, latLng, latLng2, latLng3, latLng4, latLngBounds);
                }
            } catch (BadParcelableException e4) {
                badParcelableException = e4;
                latLng2 = null;
                latLng3 = latLng2;
                latLng4 = latLng3;
                cm.a(badParcelableException, "VisibleRegionCreator", "createFromParcel");
                latLngBounds = null;
                return new VisibleRegion(i, latLng, latLng2, latLng3, latLng4, latLngBounds);
            }
        } catch (BadParcelableException e5) {
            badParcelableException = e5;
            latLng = null;
            latLng2 = null;
        }
        return new VisibleRegion(i, latLng, latLng2, latLng3, latLng4, latLngBounds);
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ VisibleRegion createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ VisibleRegion[] newArray(int i) {
        return a(i);
    }

    public VisibleRegion[] a(int i) {
        return new VisibleRegion[i];
    }

    public static void a(VisibleRegion visibleRegion, Parcel parcel, int i) {
        parcel.writeInt(visibleRegion.a());
        parcel.writeParcelable(visibleRegion.nearLeft, i);
        parcel.writeParcelable(visibleRegion.nearRight, i);
        parcel.writeParcelable(visibleRegion.farLeft, i);
        parcel.writeParcelable(visibleRegion.farRight, i);
        parcel.writeParcelable(visibleRegion.latLngBounds, i);
    }
}
