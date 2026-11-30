package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ih7 extends e16 implements iw5 {
    public ih7() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    @Override // defpackage.e16
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            i52 i52VarO = o();
            parcel2.writeNoException();
            k46.c(parcel2, i52VarO);
        } else {
            if (i != 2) {
                return false;
            }
            int iE = e();
            parcel2.writeNoException();
            parcel2.writeInt(iE);
        }
        return true;
    }
}
