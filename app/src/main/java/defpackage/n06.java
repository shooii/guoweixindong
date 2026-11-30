package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class n06 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        String strF = null;
        String strF2 = null;
        byte[] bArrB = null;
        Point[] pointArr = null;
        qz5 qz5Var = null;
        b06 b06Var = null;
        c06 c06Var = null;
        h06 h06Var = null;
        g06 g06Var = null;
        uz5 uz5Var = null;
        gz5 gz5Var = null;
        kz5 kz5Var = null;
        nz5 nz5Var = null;
        int iR = 0;
        int iR2 = 0;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            switch (fb4.l(iP)) {
                case 1:
                    iR = fb4.r(parcel, iP);
                    break;
                case 2:
                    strF = fb4.f(parcel, iP);
                    break;
                case 3:
                    strF2 = fb4.f(parcel, iP);
                    break;
                case 4:
                    bArrB = fb4.b(parcel, iP);
                    break;
                case 5:
                    pointArr = (Point[]) fb4.i(parcel, iP, Point.CREATOR);
                    break;
                case 6:
                    iR2 = fb4.r(parcel, iP);
                    break;
                case 7:
                    qz5Var = (qz5) fb4.e(parcel, iP, qz5.CREATOR);
                    break;
                case 8:
                    b06Var = (b06) fb4.e(parcel, iP, b06.CREATOR);
                    break;
                case 9:
                    c06Var = (c06) fb4.e(parcel, iP, c06.CREATOR);
                    break;
                case 10:
                    h06Var = (h06) fb4.e(parcel, iP, h06.CREATOR);
                    break;
                case 11:
                    g06Var = (g06) fb4.e(parcel, iP, g06.CREATOR);
                    break;
                case 12:
                    uz5Var = (uz5) fb4.e(parcel, iP, uz5.CREATOR);
                    break;
                case 13:
                    gz5Var = (gz5) fb4.e(parcel, iP, gz5.CREATOR);
                    break;
                case 14:
                    kz5Var = (kz5) fb4.e(parcel, iP, kz5.CREATOR);
                    break;
                case 15:
                    nz5Var = (nz5) fb4.e(parcel, iP, nz5.CREATOR);
                    break;
                default:
                    fb4.u(parcel, iP);
                    break;
            }
        }
        fb4.k(parcel, iV);
        return new k06(iR, strF, strF2, bArrB, pointArr, iR2, qz5Var, b06Var, c06Var, h06Var, g06Var, uz5Var, gz5Var, kz5Var, nz5Var);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new k06[i];
    }
}
