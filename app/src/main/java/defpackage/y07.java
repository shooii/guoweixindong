package defpackage;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable$Creator;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class y07 implements Parcelable$Creator {
    public static void a(hx1 hx1Var, Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, hx1Var.a);
        gb4.j(parcel, 2, hx1Var.b);
        gb4.j(parcel, 3, hx1Var.c);
        gb4.n(parcel, 4, hx1Var.d, false);
        gb4.i(parcel, 5, hx1Var.e, false);
        gb4.q(parcel, 6, hx1Var.f, i, false);
        gb4.d(parcel, 7, hx1Var.g, false);
        gb4.m(parcel, 8, hx1Var.h, i, false);
        gb4.q(parcel, 10, hx1Var.i, i, false);
        gb4.q(parcel, 11, hx1Var.j, i, false);
        gb4.c(parcel, 12, hx1Var.k);
        gb4.j(parcel, 13, hx1Var.l);
        gb4.c(parcel, 14, hx1Var.m);
        gb4.n(parcel, 15, hx1Var.a(), false);
        gb4.b(parcel, iA);
    }

    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        Scope[] scopeArr = hx1.o;
        Bundle bundle = new Bundle();
        uh1[] uh1VarArr = hx1.p;
        uh1[] uh1VarArr2 = uh1VarArr;
        String strF = null;
        IBinder iBinderQ = null;
        Account account = null;
        String strF2 = null;
        int iR = 0;
        int iR2 = 0;
        int iR3 = 0;
        boolean zM = false;
        int iR4 = 0;
        boolean zM2 = false;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            switch (fb4.l(iP)) {
                case 1:
                    iR = fb4.r(parcel, iP);
                    break;
                case 2:
                    iR2 = fb4.r(parcel, iP);
                    break;
                case 3:
                    iR3 = fb4.r(parcel, iP);
                    break;
                case 4:
                    strF = fb4.f(parcel, iP);
                    break;
                case 5:
                    iBinderQ = fb4.q(parcel, iP);
                    break;
                case 6:
                    scopeArr = (Scope[]) fb4.i(parcel, iP, Scope.CREATOR);
                    break;
                case 7:
                    bundle = fb4.a(parcel, iP);
                    break;
                case 8:
                    account = (Account) fb4.e(parcel, iP, Account.CREATOR);
                    break;
                case 9:
                default:
                    fb4.u(parcel, iP);
                    break;
                case 10:
                    uh1VarArr = (uh1[]) fb4.i(parcel, iP, uh1.CREATOR);
                    break;
                case 11:
                    uh1VarArr2 = (uh1[]) fb4.i(parcel, iP, uh1.CREATOR);
                    break;
                case 12:
                    zM = fb4.m(parcel, iP);
                    break;
                case 13:
                    iR4 = fb4.r(parcel, iP);
                    break;
                case 14:
                    zM2 = fb4.m(parcel, iP);
                    break;
                case 15:
                    strF2 = fb4.f(parcel, iP);
                    break;
            }
        }
        fb4.k(parcel, iV);
        return new hx1(iR, iR2, iR3, strF, iBinderQ, scopeArr, bundle, account, uh1VarArr, uh1VarArr2, zM, iR4, zM2, strF2);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new hx1[i];
    }
}
