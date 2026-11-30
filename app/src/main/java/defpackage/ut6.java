package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ut6 extends k1 {
    public static final Parcelable$Creator<ut6> CREATOR = new fw6();
    public Bundle a;
    public uh1[] b;
    public int c;
    public ji0 d;

    public ut6(Bundle bundle, uh1[] uh1VarArr, int i, ji0 ji0Var) {
        this.a = bundle;
        this.b = uh1VarArr;
        this.c = i;
        this.d = ji0Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.d(parcel, 1, this.a, false);
        gb4.q(parcel, 2, this.b, i, false);
        gb4.j(parcel, 3, this.c);
        gb4.m(parcel, 4, this.d, i, false);
        gb4.b(parcel, iA);
    }
}
