package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class mu5 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        int iR = -1;
        int iR2 = 0;
        int iR3 = 0;
        int iR4 = 0;
        int iR5 = 0;
        String strF = null;
        String strF2 = null;
        long jS = 0;
        long jS2 = 0;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            switch (fb4.l(iP)) {
                case 1:
                    iR2 = fb4.r(parcel, iP);
                    break;
                case 2:
                    iR3 = fb4.r(parcel, iP);
                    break;
                case 3:
                    iR4 = fb4.r(parcel, iP);
                    break;
                case 4:
                    jS = fb4.s(parcel, iP);
                    break;
                case 5:
                    jS2 = fb4.s(parcel, iP);
                    break;
                case 6:
                    strF = fb4.f(parcel, iP);
                    break;
                case 7:
                    strF2 = fb4.f(parcel, iP);
                    break;
                case 8:
                    iR5 = fb4.r(parcel, iP);
                    break;
                case 9:
                    iR = fb4.r(parcel, iP);
                    break;
                default:
                    fb4.u(parcel, iP);
                    break;
            }
        }
        fb4.k(parcel, iV);
        return new ty2(iR2, iR3, iR4, jS, jS2, strF, strF2, iR5, iR);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ty2[i];
    }
}
