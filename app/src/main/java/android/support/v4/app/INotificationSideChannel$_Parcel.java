package android.support.v4.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class INotificationSideChannel$_Parcel {
    public static /* synthetic */ Object access$000(Parcel parcel, Parcelable$Creator parcelable$Creator) {
        return readTypedObject(parcel, parcelable$Creator);
    }

    public static /* synthetic */ void access$100(Parcel parcel, Parcelable parcelable, int i) {
        writeTypedObject(parcel, parcelable, i);
    }

    private static <T> T readTypedObject(Parcel parcel, Parcelable$Creator<T> parcelable$Creator) {
        if (parcel.readInt() != 0) {
            return parcelable$Creator.createFromParcel(parcel);
        }
        return null;
    }

    private static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
        if (t == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            t.writeToParcel(parcel, i);
        }
    }
}
