package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class o16 extends k1 {
    public static final Parcelable$Creator<o16> CREATOR = new p16();
    public final l36 a;
    public final q36 b;
    public final boolean c = true;
    public final boolean d;

    public o16(l36 l36Var, q36 q36Var, boolean z, boolean z2) {
        this.a = l36Var;
        this.b = q36Var;
        this.d = z2;
    }

    public final l36 a() {
        return this.a;
    }

    public final boolean b() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.m(parcel, 1, this.a, i, false);
        gb4.m(parcel, 2, this.b, i, false);
        gb4.c(parcel, 3, this.c);
        gb4.c(parcel, 4, this.d);
        gb4.b(parcel, iA);
    }
}
