package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class f36 extends k1 {
    public static final Parcelable$Creator<f36> CREATOR = new i36();
    public final boolean a;
    public final byte[] b;
    public final boolean c;
    public final float d;
    public final boolean e;

    public f36(boolean z, byte[] bArr, boolean z2, float f, boolean z3) {
        this.a = z;
        this.b = bArr;
        this.c = z2;
        this.d = f;
        this.e = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        boolean z = this.a;
        int iA = gb4.a(parcel);
        gb4.c(parcel, 1, z);
        gb4.e(parcel, 2, this.b, false);
        gb4.c(parcel, 3, this.c);
        gb4.g(parcel, 4, this.d);
        gb4.c(parcel, 5, this.e);
        gb4.b(parcel, iA);
    }
}
