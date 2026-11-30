package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable$Creator;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class y06 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        String strF = null;
        hi0 hi0Var = null;
        int iR = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            int iL = fb4.l(iP);
            if (iL == 1) {
                iR = fb4.r(parcel, iP);
            } else if (iL == 2) {
                strF = fb4.f(parcel, iP);
            } else if (iL == 3) {
                pendingIntent = (PendingIntent) fb4.e(parcel, iP, PendingIntent.CREATOR);
            } else if (iL != 4) {
                fb4.u(parcel, iP);
            } else {
                hi0Var = (hi0) fb4.e(parcel, iP, hi0.CREATOR);
            }
        }
        fb4.k(parcel, iV);
        return new Status(iR, strF, pendingIntent, hi0Var);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new Status[i];
    }
}
