package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class w31 implements Comparator, Parcelable {
    public static final Parcelable$Creator<w31> CREATOR = new w31$a();
    public final w31$b[] a;
    public int b;
    public final String c;
    public final int d;

    public w31(Parcel parcel) {
        this.c = parcel.readString();
        w31$b[] w31_bArr = (w31$b[]) f85.h((w31$b[]) parcel.createTypedArray(w31$b.CREATOR));
        this.a = w31_bArr;
        this.d = w31_bArr.length;
    }

    public int a(w31$b w31_b, w31$b w31_b2) {
        UUID uuid = ev.a;
        if (uuid.equals(w31_b.b)) {
            return uuid.equals(w31_b2.b) ? 0 : 1;
        }
        return w31_b.b.compareTo(w31_b2.b);
    }

    public w31 b(String str) {
        return Objects.equals(this.c, str) ? this : new w31(str, false, this.a);
    }

    public w31$b c(int i) {
        return this.a[i];
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((w31$b) obj, (w31$b) obj2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w31.class == obj.getClass()) {
            w31 w31Var = (w31) obj;
            if (Objects.equals(this.c, w31Var.c) && Arrays.equals(this.a, w31Var.a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        String str = this.c;
        int iHashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.a);
        this.b = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeTypedArray(this.a, 0);
    }

    public w31(w31$b... w31_bArr) {
        this(null, w31_bArr);
    }

    public w31(String str, w31$b... w31_bArr) {
        this(str, true, w31_bArr);
    }

    public w31(String str, boolean z, w31$b... w31_bArr) {
        this.c = str;
        w31_bArr = z ? (w31$b[]) w31_bArr.clone() : w31_bArr;
        this.a = w31_bArr;
        this.d = w31_bArr.length;
        Arrays.sort(w31_bArr, this);
    }

    public w31(List list) {
        this(null, false, (w31$b[]) list.toArray(new w31$b[0]));
    }
}
