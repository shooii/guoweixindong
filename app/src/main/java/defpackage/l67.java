package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class l67 extends wv5 implements IInterface {
    public l67(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final i52 A(i52 i52Var, String str, int i, i52 i52Var2) {
        Parcel parcelY = y();
        k46.c(parcelY, i52Var);
        parcelY.writeString(str);
        parcelY.writeInt(i);
        k46.c(parcelY, i52Var2);
        Parcel parcelA = a(3, parcelY);
        i52 i52VarB = i52$a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return i52VarB;
    }

    public final i52 z(i52 i52Var, String str, int i, i52 i52Var2) {
        Parcel parcelY = y();
        k46.c(parcelY, i52Var);
        parcelY.writeString(str);
        parcelY.writeInt(i);
        k46.c(parcelY, i52Var2);
        Parcel parcelA = a(2, parcelY);
        i52 i52VarB = i52$a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return i52VarB;
    }
}
