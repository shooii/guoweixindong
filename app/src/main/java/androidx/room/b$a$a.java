package androidx.room;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a$a implements b {
    public static b b;
    public IBinder a;

    public b$a$a(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }

    @Override // androidx.room.b
    public void i(int i, String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
            parcelObtain.writeInt(i);
            parcelObtain.writeStringArray(strArr);
            if (this.a.transact(3, parcelObtain, null, 1) || b$a.y() == null) {
                return;
            }
            b$a.y().i(i, strArr);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // androidx.room.b
    public int k(a aVar, String str) {
        int iK;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
            parcelObtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
            parcelObtain.writeString(str);
            if (this.a.transact(1, parcelObtain, parcelObtain2, 0) || b$a.y() == null) {
                parcelObtain2.readException();
                iK = parcelObtain2.readInt();
            } else {
                iK = b$a.y().k(aVar, str);
            }
            return iK;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // androidx.room.b
    public void x(a aVar, int i) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
            parcelObtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
            parcelObtain.writeInt(i);
            if (this.a.transact(2, parcelObtain, parcelObtain2, 0) || b$a.y() == null) {
                parcelObtain2.readException();
            } else {
                b$a.y().x(aVar, i);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
