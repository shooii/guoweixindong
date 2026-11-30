package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class qy6 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        a94 a94Var = null;
        int[] iArrD = null;
        int[] iArrD2 = null;
        boolean zM = false;
        boolean zM2 = false;
        int iR = 0;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            switch (fb4.l(iP)) {
                case 1:
                    a94Var = (a94) fb4.e(parcel, iP, a94.CREATOR);
                    break;
                case 2:
                    zM = fb4.m(parcel, iP);
                    break;
                case 3:
                    zM2 = fb4.m(parcel, iP);
                    break;
                case 4:
                    iArrD = fb4.d(parcel, iP);
                    break;
                case 5:
                    iR = fb4.r(parcel, iP);
                    break;
                case 6:
                    iArrD2 = fb4.d(parcel, iP);
                    break;
                default:
                    fb4.u(parcel, iP);
                    break;
            }
        }
        fb4.k(parcel, iV);
        return new ji0(a94Var, zM, zM2, iArrD, iR, iArrD2);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ji0[i];
    }
}
