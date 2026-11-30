package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b57 extends wv5 implements IInterface {
    public b57(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int A(i52 i52Var, String str, boolean z) {
        Parcel parcelY = y();
        k46.c(parcelY, i52Var);
        parcelY.writeString(str);
        parcelY.writeInt(z ? 1 : 0);
        Parcel parcelA = a(3, parcelY);
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }

    public final int B(i52 i52Var, String str, boolean z) {
        Parcel parcelY = y();
        k46.c(parcelY, i52Var);
        parcelY.writeString(str);
        parcelY.writeInt(z ? 1 : 0);
        Parcel parcelA = a(5, parcelY);
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }

    public final i52 C(i52 i52Var, String str, int i) {
        Parcel parcelY = y();
        k46.c(parcelY, i52Var);
        parcelY.writeString(str);
        parcelY.writeInt(i);
        Parcel parcelA = a(2, parcelY);
        i52 i52VarB = i52$a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return i52VarB;
    }

    public final i52 D(i52 i52Var, String str, int i, i52 i52Var2) {
        Parcel parcelY = y();
        k46.c(parcelY, i52Var);
        parcelY.writeString(str);
        parcelY.writeInt(i);
        k46.c(parcelY, i52Var2);
        Parcel parcelA = a(8, parcelY);
        i52 i52VarB = i52$a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return i52VarB;
    }

    public final i52 E(i52 i52Var, String str, int i) {
        Parcel parcelY = y();
        k46.c(parcelY, i52Var);
        parcelY.writeString(str);
        parcelY.writeInt(i);
        Parcel parcelA = a(4, parcelY);
        i52 i52VarB = i52$a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return i52VarB;
    }

    public final i52 F(i52 i52Var, String str, boolean z, long j) {
        Parcel parcelY = y();
        k46.c(parcelY, i52Var);
        parcelY.writeString(str);
        parcelY.writeInt(z ? 1 : 0);
        parcelY.writeLong(j);
        Parcel parcelA = a(7, parcelY);
        i52 i52VarB = i52$a.b(parcelA.readStrongBinder());
        parcelA.recycle();
        return i52VarB;
    }

    public final int z() {
        Parcel parcelA = a(6, y());
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }
}
