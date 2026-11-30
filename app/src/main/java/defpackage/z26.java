package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class z26 extends g16 implements c36 {
    public z26() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    public static c36 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
        return iInterfaceQueryLocalInterface instanceof c36 ? (c36) iInterfaceQueryLocalInterface : new w26(iBinder);
    }

    @Override // defpackage.g16
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        i52 i52VarB = i52$a.b(parcel.readStrongBinder());
        i16 i16Var = (i16) m46.a(parcel, i16.CREATOR);
        m46.b(parcel);
        t26 t26VarNewBarcodeScanner = newBarcodeScanner(i52VarB, i16Var);
        parcel2.writeNoException();
        if (t26VarNewBarcodeScanner == null) {
            parcel2.writeStrongBinder(null);
        } else {
            parcel2.writeStrongBinder(t26VarNewBarcodeScanner.asBinder());
        }
        return true;
    }
}
