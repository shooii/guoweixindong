package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sg7 extends yv5 implements IInterface {
    public sg7(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    public final List B(i52 i52Var, bh7 bh7Var) {
        Parcel parcelY = y();
        l46.b(parcelY, i52Var);
        l46.a(parcelY, bh7Var);
        Parcel parcelZ = z(3, parcelY);
        ArrayList arrayListCreateTypedArrayList = parcelZ.createTypedArrayList(ig7.CREATOR);
        parcelZ.recycle();
        return arrayListCreateTypedArrayList;
    }

    public final void C() {
        A(1, y());
    }

    public final void p() {
        A(2, y());
    }
}
