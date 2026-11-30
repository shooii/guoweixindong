package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class l36 extends k1 {
    public static final Parcelable$Creator<l36> CREATOR = new p36();
    public final float[] a;
    public final int b;
    public final boolean c;

    public l36(float[] fArr, int i, boolean z) {
        this.a = fArr;
        this.b = i;
        this.c = z;
    }

    public final int a() {
        return this.b;
    }

    public final boolean b() {
        return this.c;
    }

    public final float[] c() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        float[] fArr = this.a;
        int iA = gb4.a(parcel);
        gb4.h(parcel, 1, fArr, false);
        gb4.j(parcel, 2, this.b);
        gb4.c(parcel, 3, this.c);
        gb4.b(parcel, iA);
    }
}
