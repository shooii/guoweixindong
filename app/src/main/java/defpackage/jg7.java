package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jg7 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        String strF = null;
        String strF2 = null;
        byte[] bArrB = null;
        Point[] pointArr = null;
        vf7 vf7Var = null;
        yf7 yf7Var = null;
        zf7 zf7Var = null;
        hg7 hg7Var = null;
        ag7 ag7Var = null;
        wf7 wf7Var = null;
        sf7 sf7Var = null;
        tf7 tf7Var = null;
        uf7 uf7Var = null;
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
                    vf7Var = (vf7) fb4.e(parcel, iP, vf7.CREATOR);
                    break;
                case 8:
                    yf7Var = (yf7) fb4.e(parcel, iP, yf7.CREATOR);
                    break;
                case 9:
                    zf7Var = (zf7) fb4.e(parcel, iP, zf7.CREATOR);
                    break;
                case 10:
                    hg7Var = (hg7) fb4.e(parcel, iP, hg7.CREATOR);
                    break;
                case 11:
                    ag7Var = (ag7) fb4.e(parcel, iP, ag7.CREATOR);
                    break;
                case 12:
                    wf7Var = (wf7) fb4.e(parcel, iP, wf7.CREATOR);
                    break;
                case 13:
                    sf7Var = (sf7) fb4.e(parcel, iP, sf7.CREATOR);
                    break;
                case 14:
                    tf7Var = (tf7) fb4.e(parcel, iP, tf7.CREATOR);
                    break;
                case 15:
                    uf7Var = (uf7) fb4.e(parcel, iP, uf7.CREATOR);
                    break;
                default:
                    fb4.u(parcel, iP);
                    break;
            }
        }
        fb4.k(parcel, iV);
        return new ig7(iR, strF, strF2, bArrB, pointArr, iR2, vf7Var, yf7Var, zf7Var, hg7Var, ag7Var, wf7Var, sf7Var, tf7Var, uf7Var);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ig7[i];
    }
}
