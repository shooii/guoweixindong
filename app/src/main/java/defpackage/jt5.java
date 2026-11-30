package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class jt5 extends wr5 implements nt5 {
    public jt5() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // defpackage.wr5
    public final boolean y(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 3:
                rs5.b(parcel);
                break;
            case 4:
                rs5.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                rs5.b(parcel);
                break;
            case 7:
                rs5.b(parcel);
                break;
            case 8:
                gu5 gu5Var = (gu5) rs5.a(parcel, gu5.CREATOR);
                rs5.b(parcel);
                c(gu5Var);
                break;
            case 9:
                rs5.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
