package com.amap.api.services.district;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DistrictSearchQuery$1 implements Parcelable$Creator<DistrictSearchQuery> {
    private static DistrictSearchQuery a(Parcel parcel) {
        DistrictSearchQuery districtSearchQuery = new DistrictSearchQuery();
        districtSearchQuery.setKeywords(parcel.readString());
        districtSearchQuery.setKeywordsLevel(parcel.readString());
        districtSearchQuery.setPageNum(parcel.readInt());
        districtSearchQuery.setPageSize(parcel.readInt());
        districtSearchQuery.setShowChild(parcel.readByte() == 1);
        districtSearchQuery.setShowBoundary(parcel.readByte() == 1);
        districtSearchQuery.setShowBusinessArea(parcel.readByte() == 1);
        districtSearchQuery.setSubDistrict(parcel.readInt());
        return districtSearchQuery;
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ DistrictSearchQuery createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ DistrictSearchQuery[] newArray(int i) {
        return a(i);
    }

    private static DistrictSearchQuery[] a(int i) {
        return new DistrictSearchQuery[i];
    }
}
