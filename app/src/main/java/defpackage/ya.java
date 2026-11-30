package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ya extends k1 {
    public static final Parcelable$Creator<ya> CREATOR = new qs5();
    public static final Comparator e = vr5.a;
    public final List a;
    public final boolean b;
    public final String c;
    public final String d;

    public ya(List list, boolean z, String str, String str2) {
        ew3.k(list);
        this.a = list;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static ya a(q03 q03Var) {
        return c(q03Var.a(), true);
    }

    public static ya c(List list, boolean z) {
        TreeSet treeSet = new TreeSet(e);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((en3) it.next()).a());
        }
        return new ya(new ArrayList(treeSet), z, null, null);
    }

    public List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ya)) {
            return false;
        }
        ya yaVar = (ya) obj;
        return this.b == yaVar.b && bi3.a(this.a, yaVar.a) && bi3.a(this.c, yaVar.c) && bi3.a(this.d, yaVar.d);
    }

    public final int hashCode() {
        return bi3.b(Boolean.valueOf(this.b), this.a, this.c, this.d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.r(parcel, 1, b(), false);
        gb4.c(parcel, 2, this.b);
        gb4.n(parcel, 3, this.c, false);
        gb4.n(parcel, 4, this.d, false);
        gb4.b(parcel, iA);
    }
}
