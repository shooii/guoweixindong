package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class StaggeredGridLayoutManager$e implements Parcelable {
    public static final Parcelable$Creator<StaggeredGridLayoutManager$e> CREATOR = new StaggeredGridLayoutManager$e$a();
    public int a;
    public int b;
    public int c;
    public int[] d;
    public int e;
    public int[] f;
    public List g;
    public boolean h;
    public boolean i;
    public boolean j;

    public StaggeredGridLayoutManager$e(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        int i = parcel.readInt();
        this.c = i;
        if (i > 0) {
            int[] iArr = new int[i];
            this.d = iArr;
            parcel.readIntArray(iArr);
        }
        int i2 = parcel.readInt();
        this.e = i2;
        if (i2 > 0) {
            int[] iArr2 = new int[i2];
            this.f = iArr2;
            parcel.readIntArray(iArr2);
        }
        this.h = parcel.readInt() == 1;
        this.i = parcel.readInt() == 1;
        this.j = parcel.readInt() == 1;
        this.g = parcel.readArrayList(StaggeredGridLayoutManager$d$a.class.getClassLoader());
    }

    public void a() {
        this.d = null;
        this.c = 0;
        this.a = -1;
        this.b = -1;
    }

    public void b() {
        this.d = null;
        this.c = 0;
        this.e = 0;
        this.f = null;
        this.g = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        if (this.c > 0) {
            parcel.writeIntArray(this.d);
        }
        parcel.writeInt(this.e);
        if (this.e > 0) {
            parcel.writeIntArray(this.f);
        }
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeList(this.g);
    }

    public StaggeredGridLayoutManager$e() {
    }

    public StaggeredGridLayoutManager$e(StaggeredGridLayoutManager$e staggeredGridLayoutManager$e) {
        this.c = staggeredGridLayoutManager$e.c;
        this.a = staggeredGridLayoutManager$e.a;
        this.b = staggeredGridLayoutManager$e.b;
        this.d = staggeredGridLayoutManager$e.d;
        this.e = staggeredGridLayoutManager$e.e;
        this.f = staggeredGridLayoutManager$e.f;
        this.h = staggeredGridLayoutManager$e.h;
        this.i = staggeredGridLayoutManager$e.i;
        this.j = staggeredGridLayoutManager$e.j;
        this.g = staggeredGridLayoutManager$e.g;
    }
}
