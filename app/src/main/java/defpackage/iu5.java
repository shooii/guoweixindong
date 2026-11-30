package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class iu5 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        hi0 hi0Var = null;
        int iR = 0;
        ev5 ev5Var = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            int iL = fb4.l(iP);
            if (iL == 1) {
                iR = fb4.r(parcel, iP);
            } else if (iL == 2) {
                hi0Var = (hi0) fb4.e(parcel, iP, hi0.CREATOR);
            } else if (iL != 3) {
                fb4.u(parcel, iP);
            } else {
                ev5Var = (ev5) fb4.e(parcel, iP, ev5.CREATOR);
            }
        }
        fb4.k(parcel, iV);
        return new gu5(iR, hi0Var, ev5Var);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new gu5[i];
    }
}
