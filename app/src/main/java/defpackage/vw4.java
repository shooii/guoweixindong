package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class vw4 extends k1 {
    public static final Parcelable$Creator<vw4> CREATOR = new nr5();
    public final int a;
    public List b;

    public vw4(int i, List list) {
        this.a = i;
        this.b = list;
    }

    public final int a() {
        return this.a;
    }

    public final List b() {
        return this.b;
    }

    public final void c(ty2 ty2Var) {
        List arrayList = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b = arrayList;
        }
        arrayList.add(ty2Var);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, this.a);
        gb4.r(parcel, 2, this.b, false);
        gb4.b(parcel, iA);
    }
}
