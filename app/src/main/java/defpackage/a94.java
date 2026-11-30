package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a94 extends k1 {
    public static final Parcelable$Creator<a94> CREATOR = new ky5();
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public a94(int i, boolean z, boolean z2, int i2, int i3) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    public int a() {
        return this.d;
    }

    public int b() {
        return this.e;
    }

    public boolean c() {
        return this.b;
    }

    public boolean d() {
        return this.c;
    }

    public int e() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, e());
        gb4.c(parcel, 2, c());
        gb4.c(parcel, 3, d());
        gb4.j(parcel, 4, a());
        gb4.j(parcel, 5, b());
        gb4.b(parcel, iA);
    }
}
