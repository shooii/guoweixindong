package defpackage;

import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class q26 extends g16 implements t26 {
    public q26() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    @Override // defpackage.g16
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            o();
            parcel2.writeNoException();
        } else if (i == 2) {
            p();
            parcel2.writeNoException();
        } else if (i == 3) {
            i52 i52VarB = i52$a.b(parcel.readStrongBinder());
            y46 y46Var = (y46) m46.a(parcel, y46.CREATOR);
            m46.b(parcel);
            List listS = s(i52VarB, y46Var);
            parcel2.writeNoException();
            parcel2.writeTypedList(listS);
        } else if (i == 4) {
            i52 i52VarB2 = i52$a.b(parcel.readStrongBinder());
            y46 y46Var2 = (y46) m46.a(parcel, y46.CREATOR);
            o16 o16Var = (o16) m46.a(parcel, o16.CREATOR);
            m46.b(parcel);
            List listQ = q(i52VarB2, y46Var2, o16Var);
            parcel2.writeNoException();
            parcel2.writeTypedList(listQ);
        } else {
            if (i != 5) {
                return false;
            }
            s16 s16Var = (s16) m46.a(parcel, s16.CREATOR);
            m46.b(parcel);
            r(s16Var);
            parcel2.writeNoException();
        }
        return true;
    }
}
