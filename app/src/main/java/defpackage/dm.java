package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.g$b;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dm implements Parcelable {
    public static final Parcelable$Creator<dm> CREATOR = new dm$a();
    public final int[] a;
    public final ArrayList b;
    public final int[] c;
    public final int[] d;
    public final int e;
    public final String f;
    public final int g;
    public final int h;
    public final CharSequence i;
    public final int j;
    public final CharSequence k;
    public final ArrayList l;
    public final ArrayList m;
    public final boolean n;

    public dm(cm cmVar) {
        int size = cmVar.c.size();
        this.a = new int[size * 6];
        if (!cmVar.i) {
            uk5.a("Not on back stack");
            throw null;
        }
        this.b = new ArrayList(size);
        this.c = new int[size];
        this.d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            du1$a du1_a = (du1$a) cmVar.c.get(i2);
            int i3 = i + 1;
            this.a[i] = du1_a.a;
            ArrayList arrayList = this.b;
            ws1 ws1Var = du1_a.b;
            arrayList.add(ws1Var != null ? ws1Var.f : null);
            int[] iArr = this.a;
            iArr[i3] = du1_a.c ? 1 : 0;
            iArr[i + 2] = du1_a.d;
            iArr[i + 3] = du1_a.e;
            int i4 = i + 5;
            iArr[i + 4] = du1_a.f;
            i += 6;
            iArr[i4] = du1_a.g;
            this.c[i2] = du1_a.h.ordinal();
            this.d[i2] = du1_a.i.ordinal();
        }
        this.e = cmVar.h;
        this.f = cmVar.k;
        this.g = cmVar.v;
        this.h = cmVar.l;
        this.i = cmVar.m;
        this.j = cmVar.n;
        this.k = cmVar.o;
        this.l = cmVar.p;
        this.m = cmVar.q;
        this.n = cmVar.r;
    }

    public final void a(cm cmVar) {
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i >= this.a.length) {
                cmVar.h = this.e;
                cmVar.k = this.f;
                cmVar.i = true;
                cmVar.l = this.h;
                cmVar.m = this.i;
                cmVar.n = this.j;
                cmVar.o = this.k;
                cmVar.p = this.l;
                cmVar.q = this.m;
                cmVar.r = this.n;
                return;
            }
            du1$a du1_a = new du1$a();
            int i3 = i + 1;
            du1_a.a = this.a[i];
            if (qt1.G0(2)) {
                Log.v("FragmentManager", "Instantiate " + cmVar + " op #" + i2 + " base fragment #" + this.a[i3]);
            }
            du1_a.h = g$b.values()[this.c[i2]];
            du1_a.i = g$b.values()[this.d[i2]];
            int[] iArr = this.a;
            int i4 = i + 2;
            if (iArr[i3] == 0) {
                z = false;
            }
            du1_a.c = z;
            int i5 = iArr[i4];
            du1_a.d = i5;
            int i6 = iArr[i + 3];
            du1_a.e = i6;
            int i7 = i + 5;
            int i8 = iArr[i + 4];
            du1_a.f = i8;
            i += 6;
            int i9 = iArr[i7];
            du1_a.g = i9;
            cmVar.d = i5;
            cmVar.e = i6;
            cmVar.f = i8;
            cmVar.g = i9;
            cmVar.f(du1_a);
            i2++;
        }
    }

    public cm b(qt1 qt1Var) {
        cm cmVar = new cm(qt1Var);
        a(cmVar);
        cmVar.v = this.g;
        for (int i = 0; i < this.b.size(); i++) {
            String str = (String) this.b.get(i);
            if (str != null) {
                ((du1$a) cmVar.c.get(i)).b = qt1Var.c0(str);
            }
        }
        cmVar.t(1);
        return cmVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        TextUtils.writeToParcel(this.i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeStringList(this.l);
        parcel.writeStringList(this.m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    public dm(Parcel parcel) {
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        Parcelable$Creator parcelable$Creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.i = (CharSequence) parcelable$Creator.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.k = (CharSequence) parcelable$Creator.createFromParcel(parcel);
        this.l = parcel.createStringArrayList();
        this.m = parcel.createStringArrayList();
        this.n = parcel.readInt() != 0;
    }
}
