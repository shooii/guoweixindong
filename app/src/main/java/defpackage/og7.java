package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class og7 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        xf7 xf7Var = null;
        String strF = null;
        String strF2 = null;
        yf7[] yf7VarArr = null;
        vf7[] vf7VarArr = null;
        String[] strArrG = null;
        qf7[] qf7VarArr = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            switch (fb4.l(iP)) {
                case 1:
                    xf7Var = (xf7) fb4.e(parcel, iP, xf7.CREATOR);
                    break;
                case 2:
                    strF = fb4.f(parcel, iP);
                    break;
                case 3:
                    strF2 = fb4.f(parcel, iP);
                    break;
                case 4:
                    yf7VarArr = (yf7[]) fb4.i(parcel, iP, yf7.CREATOR);
                    break;
                case 5:
                    vf7VarArr = (vf7[]) fb4.i(parcel, iP, vf7.CREATOR);
                    break;
                case 6:
                    strArrG = fb4.g(parcel, iP);
                    break;
                case 7:
                    qf7VarArr = (qf7[]) fb4.i(parcel, iP, qf7.CREATOR);
                    break;
                default:
                    fb4.u(parcel, iP);
                    break;
            }
        }
        fb4.k(parcel, iV);
        return new tf7(xf7Var, strF, strF2, yf7VarArr, vf7VarArr, strArrG, qf7VarArr);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new tf7[i];
    }
}
