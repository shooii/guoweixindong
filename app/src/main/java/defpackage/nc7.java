package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class nc7 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        double dN = 0.0d;
        int iR = 0;
        int iR2 = 0;
        boolean zM = false;
        String strF = null;
        String strF2 = null;
        Point[] pointArr = null;
        a17 a17Var = null;
        c57 c57Var = null;
        m67 m67Var = null;
        aa7 aa7Var = null;
        b87 b87Var = null;
        i27 i27Var = null;
        vt6 vt6Var = null;
        hw6 hw6Var = null;
        sy6 sy6Var = null;
        byte[] bArrB = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            switch (fb4.l(iP)) {
                case 2:
                    iR = fb4.r(parcel, iP);
                    break;
                case 3:
                    strF = fb4.f(parcel, iP);
                    break;
                case 4:
                    strF2 = fb4.f(parcel, iP);
                    break;
                case 5:
                    iR2 = fb4.r(parcel, iP);
                    break;
                case 6:
                    pointArr = (Point[]) fb4.i(parcel, iP, Point.CREATOR);
                    break;
                case 7:
                    a17Var = (a17) fb4.e(parcel, iP, a17.CREATOR);
                    break;
                case 8:
                    c57Var = (c57) fb4.e(parcel, iP, c57.CREATOR);
                    break;
                case 9:
                    m67Var = (m67) fb4.e(parcel, iP, m67.CREATOR);
                    break;
                case 10:
                    aa7Var = (aa7) fb4.e(parcel, iP, aa7.CREATOR);
                    break;
                case 11:
                    b87Var = (b87) fb4.e(parcel, iP, b87.CREATOR);
                    break;
                case 12:
                    i27Var = (i27) fb4.e(parcel, iP, i27.CREATOR);
                    break;
                case 13:
                    vt6Var = (vt6) fb4.e(parcel, iP, vt6.CREATOR);
                    break;
                case 14:
                    hw6Var = (hw6) fb4.e(parcel, iP, hw6.CREATOR);
                    break;
                case 15:
                    sy6Var = (sy6) fb4.e(parcel, iP, sy6.CREATOR);
                    break;
                case 16:
                    bArrB = fb4.b(parcel, iP);
                    break;
                case 17:
                    zM = fb4.m(parcel, iP);
                    break;
                case 18:
                    dN = fb4.n(parcel, iP);
                    break;
                default:
                    fb4.u(parcel, iP);
                    break;
            }
        }
        fb4.k(parcel, iV);
        return new ib7(iR, strF, strF2, iR2, pointArr, a17Var, c57Var, m67Var, aa7Var, b87Var, i27Var, vt6Var, hw6Var, sy6Var, bArrB, zM, dN);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ib7[i];
    }
}
