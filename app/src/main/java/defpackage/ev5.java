package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ev5 extends k1 {
    public static final Parcelable$Creator<ev5> CREATOR = new fv5();
    public final int a;
    public final IBinder b;
    public final hi0 c;
    public final boolean d;
    public final boolean e;

    public ev5(int i, IBinder iBinder, hi0 hi0Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = hi0Var;
        this.d = z;
        this.e = z2;
    }

    public final hi0 a() {
        return this.c;
    }

    public final c52 b() {
        IBinder iBinder = this.b;
        if (iBinder == null) {
            return null;
        }
        return c52$a.b(iBinder);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ev5)) {
            return false;
        }
        ev5 ev5Var = (ev5) obj;
        return this.c.equals(ev5Var.c) && bi3.a(b(), ev5Var.b());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, this.a);
        gb4.i(parcel, 2, this.b, false);
        gb4.m(parcel, 3, this.c, i, false);
        gb4.c(parcel, 4, this.d);
        gb4.c(parcel, 5, this.e);
        gb4.b(parcel, iA);
    }
}
