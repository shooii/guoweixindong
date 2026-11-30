package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b26 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        String strF5 = null;
        bz5 bz5Var = null;
        bz5 bz5Var2 = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            switch (fb4.l(iP)) {
                case 1:
                    strF = fb4.f(parcel, iP);
                    break;
                case 2:
                    strF2 = fb4.f(parcel, iP);
                    break;
                case 3:
                    strF3 = fb4.f(parcel, iP);
                    break;
                case 4:
                    strF4 = fb4.f(parcel, iP);
                    break;
                case 5:
                    strF5 = fb4.f(parcel, iP);
                    break;
                case 6:
                    bz5Var = (bz5) fb4.e(parcel, iP, bz5.CREATOR);
                    break;
                case 7:
                    bz5Var2 = (bz5) fb4.e(parcel, iP, bz5.CREATOR);
                    break;
                default:
                    fb4.u(parcel, iP);
                    break;
            }
        }
        fb4.k(parcel, iV);
        return new gz5(strF, strF2, strF3, strF4, strF5, bz5Var, bz5Var2);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new gz5[i];
    }
}
