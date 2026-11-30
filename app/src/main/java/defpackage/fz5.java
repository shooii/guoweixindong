package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class fz5 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        int iR = 0;
        int iR2 = 0;
        int iR3 = 0;
        int iR4 = 0;
        long jS = 0;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            int iL = fb4.l(iP);
            if (iL == 2) {
                iR = fb4.r(parcel, iP);
            } else if (iL == 3) {
                iR2 = fb4.r(parcel, iP);
            } else if (iL == 4) {
                iR3 = fb4.r(parcel, iP);
            } else if (iL == 5) {
                jS = fb4.s(parcel, iP);
            } else if (iL != 6) {
                fb4.u(parcel, iP);
            } else {
                iR4 = fb4.r(parcel, iP);
            }
        }
        fb4.k(parcel, iV);
        return new az5(iR, iR2, iR3, jS, iR4);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new az5[i];
    }
}
