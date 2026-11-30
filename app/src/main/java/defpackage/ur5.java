package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ur5 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            if (fb4.l(iP) != 1) {
                fb4.u(parcel, iP);
            } else {
                pendingIntent = (PendingIntent) fb4.e(parcel, iP, PendingIntent.CREATOR);
            }
        }
        fb4.k(parcel, iV);
        return new p03(pendingIntent);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new p03[i];
    }
}
