package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gy5 extends yv5 implements IInterface {
    public gy5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
    }

    public final ib7[] B(i52 i52Var, az5 az5Var) {
        Parcel parcelY = y();
        l46.b(parcelY, i52Var);
        l46.a(parcelY, az5Var);
        Parcel parcelZ = z(1, parcelY);
        ib7[] ib7VarArr = (ib7[]) parcelZ.createTypedArray(ib7.CREATOR);
        parcelZ.recycle();
        return ib7VarArr;
    }

    public final ib7[] C(i52 i52Var, az5 az5Var) {
        Parcel parcelY = y();
        l46.b(parcelY, i52Var);
        l46.a(parcelY, az5Var);
        Parcel parcelZ = z(2, parcelY);
        ib7[] ib7VarArr = (ib7[]) parcelZ.createTypedArray(ib7.CREATOR);
        parcelZ.recycle();
        return ib7VarArr;
    }

    public final void o() {
        A(3, y());
    }
}
