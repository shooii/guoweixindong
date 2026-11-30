package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import androidx.lifecycle.g$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wt1 implements Parcelable {
    public static final Parcelable$Creator<wt1> CREATOR = new wt1$a();
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final int e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final int k;
    public final String l;
    public final int m;
    public final boolean n;

    public wt1(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readInt() != 0;
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readInt() != 0;
        this.h = parcel.readInt() != 0;
        this.i = parcel.readInt() != 0;
        this.j = parcel.readInt() != 0;
        this.k = parcel.readInt();
        this.l = parcel.readString();
        this.m = parcel.readInt();
        this.n = parcel.readInt() != 0;
    }

    public ws1 a(gt1 gt1Var, ClassLoader classLoader) {
        ws1 ws1VarA = gt1Var.a(classLoader, this.a);
        ws1VarA.f = this.b;
        ws1VarA.o = this.c;
        ws1VarA.q = true;
        ws1VarA.x = this.d;
        ws1VarA.y = this.e;
        ws1VarA.z = this.f;
        ws1VarA.C = this.g;
        ws1VarA.m = this.h;
        ws1VarA.B = this.i;
        ws1VarA.A = this.j;
        ws1VarA.S = g$b.values()[this.k];
        ws1VarA.i = this.l;
        ws1VarA.j = this.m;
        ws1VarA.K = this.n;
        return ws1VarA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.a);
        sb.append(" (");
        sb.append(this.b);
        sb.append(")}:");
        if (this.c) {
            sb.append(" fromLayout");
        }
        if (this.e != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.e));
        }
        String str = this.f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f);
        }
        if (this.g) {
            sb.append(" retainInstance");
        }
        if (this.h) {
            sb.append(" removing");
        }
        if (this.i) {
            sb.append(" detached");
        }
        if (this.j) {
            sb.append(" hidden");
        }
        if (this.l != null) {
            sb.append(" targetWho=");
            sb.append(this.l);
            sb.append(" targetRequestCode=");
            sb.append(this.m);
        }
        if (this.n) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g ? 1 : 0);
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeInt(this.k);
        parcel.writeString(this.l);
        parcel.writeInt(this.m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    public wt1(ws1 ws1Var) {
        this.a = ws1Var.getClass().getName();
        this.b = ws1Var.f;
        this.c = ws1Var.o;
        this.d = ws1Var.x;
        this.e = ws1Var.y;
        this.f = ws1Var.z;
        this.g = ws1Var.C;
        this.h = ws1Var.m;
        this.i = ws1Var.B;
        this.j = ws1Var.A;
        this.k = ws1Var.S.ordinal();
        this.l = ws1Var.i;
        this.m = ws1Var.j;
        this.n = ws1Var.K;
    }
}
