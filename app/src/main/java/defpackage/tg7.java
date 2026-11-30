package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tg7 extends yv5 implements vg7 {
    public tg7(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // defpackage.vg7
    public final sg7 t(i52 i52Var, kg7 kg7Var) {
        sg7 sg7Var;
        Parcel parcelY = y();
        l46.b(parcelY, i52Var);
        l46.a(parcelY, kg7Var);
        Parcel parcelZ = z(1, parcelY);
        IBinder strongBinder = parcelZ.readStrongBinder();
        if (strongBinder == null) {
            sg7Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            sg7Var = iInterfaceQueryLocalInterface instanceof sg7 ? (sg7) iInterfaceQueryLocalInterface : new sg7(strongBinder);
        }
        parcelZ.recycle();
        return sg7Var;
    }
}
