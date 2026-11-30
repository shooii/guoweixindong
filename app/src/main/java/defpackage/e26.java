package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class e26 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        xz5 xz5Var = null;
        String strF = null;
        String strF2 = null;
        b06[] b06VarArr = null;
        qz5[] qz5VarArr = null;
        String[] strArrG = null;
        wy5[] wy5VarArr = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            switch (fb4.l(iP)) {
                case 1:
                    xz5Var = (xz5) fb4.e(parcel, iP, xz5.CREATOR);
                    break;
                case 2:
                    strF = fb4.f(parcel, iP);
                    break;
                case 3:
                    strF2 = fb4.f(parcel, iP);
                    break;
                case 4:
                    b06VarArr = (b06[]) fb4.i(parcel, iP, b06.CREATOR);
                    break;
                case 5:
                    qz5VarArr = (qz5[]) fb4.i(parcel, iP, qz5.CREATOR);
                    break;
                case 6:
                    strArrG = fb4.g(parcel, iP);
                    break;
                case 7:
                    wy5VarArr = (wy5[]) fb4.i(parcel, iP, wy5.CREATOR);
                    break;
                default:
                    fb4.u(parcel, iP);
                    break;
            }
        }
        fb4.k(parcel, iV);
        return new kz5(xz5Var, strF, strF2, b06VarArr, qz5VarArr, strArrG, wy5VarArr);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new kz5[i];
    }
}
