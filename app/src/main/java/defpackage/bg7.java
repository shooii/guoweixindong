package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bg7 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        s37 s37Var = null;
        String strF = null;
        String strF2 = null;
        c57[] c57VarArr = null;
        a17[] a17VarArr = null;
        String[] strArrG = null;
        gn6[] gn6VarArr = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            switch (fb4.l(iP)) {
                case 2:
                    s37Var = (s37) fb4.e(parcel, iP, s37.CREATOR);
                    break;
                case 3:
                    strF = fb4.f(parcel, iP);
                    break;
                case 4:
                    strF2 = fb4.f(parcel, iP);
                    break;
                case 5:
                    c57VarArr = (c57[]) fb4.i(parcel, iP, c57.CREATOR);
                    break;
                case 6:
                    a17VarArr = (a17[]) fb4.i(parcel, iP, a17.CREATOR);
                    break;
                case 7:
                    strArrG = fb4.g(parcel, iP);
                    break;
                case 8:
                    gn6VarArr = (gn6[]) fb4.i(parcel, iP, gn6.CREATOR);
                    break;
                default:
                    fb4.u(parcel, iP);
                    break;
            }
        }
        fb4.k(parcel, iV);
        return new hw6(s37Var, strF, strF2, c57VarArr, a17VarArr, strArrG, gn6VarArr);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hw6[i];
    }
}
