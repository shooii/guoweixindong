package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ji0 extends k1 {
    public static final Parcelable$Creator<ji0> CREATOR = new qy6();
    public final a94 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public ji0(a94 a94Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = a94Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    public int a() {
        return this.e;
    }

    public int[] b() {
        return this.d;
    }

    public int[] c() {
        return this.f;
    }

    public boolean d() {
        return this.b;
    }

    public boolean e() {
        return this.c;
    }

    public final a94 f() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.m(parcel, 1, this.a, i, false);
        gb4.c(parcel, 2, d());
        gb4.c(parcel, 3, e());
        gb4.k(parcel, 4, b(), false);
        gb4.j(parcel, 5, a());
        gb4.k(parcel, 6, c(), false);
        gb4.b(parcel, iA);
    }
}
