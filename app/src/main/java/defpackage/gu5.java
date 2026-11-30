package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gu5 extends k1 {
    public static final Parcelable$Creator<gu5> CREATOR = new iu5();
    public final int a;
    public final hi0 b;
    public final ev5 c;

    public gu5(int i, hi0 hi0Var, ev5 ev5Var) {
        this.a = i;
        this.b = hi0Var;
        this.c = ev5Var;
    }

    public final hi0 a() {
        return this.b;
    }

    public final ev5 b() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, this.a);
        gb4.m(parcel, 2, this.b, i, false);
        gb4.m(parcel, 3, this.c, i, false);
        gb4.b(parcel, iA);
    }
}
