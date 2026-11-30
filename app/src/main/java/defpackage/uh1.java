package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class uh1 extends k1 {
    public static final Parcelable$Creator<uh1> CREATOR = new r46();
    public final String a;
    public final int b;
    public final long c;

    public uh1(String str, long j) {
        this.a = str;
        this.c = j;
        this.b = -1;
    }

    public String a() {
        return this.a;
    }

    public long b() {
        long j = this.c;
        return j == -1 ? this.b : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uh1) {
            uh1 uh1Var = (uh1) obj;
            if (((a() != null && a().equals(uh1Var.a())) || (a() == null && uh1Var.a() == null)) && b() == uh1Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return bi3.b(a(), Long.valueOf(b()));
    }

    public final String toString() {
        bi3$a bi3_aC = bi3.c(this);
        bi3_aC.a("name", a());
        bi3_aC.a("version", Long.valueOf(b()));
        return bi3_aC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.n(parcel, 1, a(), false);
        gb4.j(parcel, 2, this.b);
        gb4.l(parcel, 3, b());
        gb4.b(parcel, iA);
    }

    public uh1(String str, int i, long j) {
        this.a = str;
        this.b = i;
        this.c = j;
    }
}
