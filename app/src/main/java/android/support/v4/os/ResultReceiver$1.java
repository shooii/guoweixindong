package android.support.v4.os;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ResultReceiver$1 implements Parcelable$Creator<ResultReceiver> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable$Creator
    public ResultReceiver createFromParcel(Parcel parcel) {
        return new ResultReceiver(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ ResultReceiver[] newArray(int i) {
        return newArray(i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable$Creator
    public ResultReceiver[] newArray(int i) {
        return new ResultReceiver[i];
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ ResultReceiver createFromParcel(Parcel parcel) {
        return createFromParcel(parcel);
    }
}
