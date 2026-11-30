package com.huawei.hms.core.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class IAIDLCallback$a {
    public static /* synthetic */ Object a(Parcel parcel, Parcelable$Creator parcelable$Creator) {
        return b(parcel, parcelable$Creator);
    }

    private static <T extends Parcelable> void b(Parcel parcel, T t, int i) {
        if (t == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            t.writeToParcel(parcel, i);
        }
    }

    public static /* synthetic */ void a(Parcel parcel, Parcelable parcelable, int i) {
        b(parcel, parcelable, i);
    }

    private static <T> T b(Parcel parcel, Parcelable$Creator<T> parcelable$Creator) {
        if (parcel.readInt() != 0) {
            return parcelable$Creator.createFromParcel(parcel);
        }
        return null;
    }
}
