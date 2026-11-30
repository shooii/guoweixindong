package com.huawei.hms.common;

import android.os.Parcel;
import android.os.Parcelable$Creator;
import com.huawei.hms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class FeatureCreator implements Parcelable$Creator<Feature> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable$Creator
    public final Feature createFromParcel(Parcel parcel) {
        String strCreateString = null;
        if (parcel == null) {
            return null;
        }
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        int i = 0;
        long j = -1;
        int i2 = 0;
        while (i <= iValidateObjectHeader && parcel.dataPosition() < iValidateObjectHeader) {
            i++;
            int header = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(header);
            if (fieldId == 1) {
                strCreateString = SafeParcelReader.createString(parcel, header);
            } else if (fieldId == 2) {
                i2 = SafeParcelReader.readInt(parcel, header);
            } else if (fieldId != 3) {
                SafeParcelReader.skipUnknownField(parcel, header);
            } else {
                j = SafeParcelReader.readLong(parcel, header);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new Feature(strCreateString, i2, j);
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ Feature[] newArray(int i) {
        return newArray(i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable$Creator
    public final Feature[] newArray(int i) {
        return new Feature[i];
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ Feature createFromParcel(Parcel parcel) {
        return createFromParcel(parcel);
    }
}
