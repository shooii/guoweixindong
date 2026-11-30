package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ro5$a implements Parcelable$Creator {
    public static ro5 a(Parcel parcel) {
        ro5 ro5Var = new ro5();
        ro5Var.i(parcel.readString());
        ro5Var.l(parcel.readString());
        ro5Var.n(parcel.readString());
        ro5Var.p(parcel.readString());
        ro5Var.f(parcel.readString());
        ro5Var.h(parcel.readLong());
        ro5Var.k(parcel.readLong());
        ro5Var.b(parcel.readLong());
        ro5Var.e(parcel.readLong());
        ro5Var.c(parcel.readString());
        return ro5Var;
    }

    public static ro5[] b(int i) {
        return new ro5[i];
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return b(i);
    }
}
