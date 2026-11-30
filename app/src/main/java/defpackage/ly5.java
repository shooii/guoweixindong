package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ly5 extends yv5 implements vy5 {
    public ly5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
    }

    @Override // defpackage.vy5
    public final gy5 w(i52 i52Var, ux5 ux5Var) {
        gy5 gy5Var;
        Parcel parcelY = y();
        l46.b(parcelY, i52Var);
        l46.a(parcelY, ux5Var);
        Parcel parcelZ = z(1, parcelY);
        IBinder strongBinder = parcelZ.readStrongBinder();
        if (strongBinder == null) {
            gy5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            gy5Var = iInterfaceQueryLocalInterface instanceof gy5 ? (gy5) iInterfaceQueryLocalInterface : new gy5(strongBinder);
        }
        parcelZ.recycle();
        return gy5Var;
    }
}
