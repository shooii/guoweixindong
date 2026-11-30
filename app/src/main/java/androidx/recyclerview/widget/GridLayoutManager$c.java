package androidx.recyclerview.widget;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class GridLayoutManager$c {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public boolean c = false;
    public boolean d = false;

    public static int a(SparseIntArray sparseIntArray, int i) {
        int size = sparseIntArray.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            if (sparseIntArray.keyAt(i3) < i) {
                i2 = i3 + 1;
            } else {
                size = i3 - 1;
            }
        }
        int i4 = i2 - 1;
        if (i4 < 0 || i4 >= sparseIntArray.size()) {
            return -1;
        }
        return sparseIntArray.keyAt(i4);
    }

    public int b(int i, int i2) {
        if (!this.d) {
            return d(i, i2);
        }
        int i3 = this.b.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int iD = d(i, i2);
        this.b.put(i, iD);
        return iD;
    }

    public int c(int i, int i2) {
        if (!this.c) {
            return e(i, i2);
        }
        int i3 = this.a.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int iE = e(i, i2);
        this.a.put(i, iE);
        return iE;
    }

    public int d(int i, int i2) {
        int i3;
        int i4;
        int iC;
        int iA;
        if (!this.d || (iA = a(this.b, i)) == -1) {
            i3 = 0;
            i4 = 0;
            iC = 0;
        } else {
            i3 = this.b.get(iA);
            i4 = iA + 1;
            iC = c(iA, i2) + f(iA);
            if (iC == i2) {
                i3++;
                iC = 0;
            }
        }
        int iF = f(i);
        while (i4 < i) {
            int iF2 = f(i4);
            iC += iF2;
            if (iC == i2) {
                i3++;
                iC = 0;
            } else if (iC > i2) {
                i3++;
                iC = iF2;
            }
            i4++;
        }
        return iC + iF > i2 ? i3 + 1 : i3;
    }

    public abstract int e(int i, int i2);

    public abstract int f(int i);

    public void g() {
        this.b.clear();
    }

    public void h() {
        this.a.clear();
    }
}
