package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class StaggeredGridLayoutManager$d {
    public int[] a;
    public List b;

    public void a(StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$a) {
        List arrayList = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b = arrayList;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            List list = this.b;
            if (i >= size) {
                list.add(staggeredGridLayoutManager$d$a);
                return;
            }
            StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$a2 = (StaggeredGridLayoutManager$d$a) list.get(i);
            if (staggeredGridLayoutManager$d$a2.a == staggeredGridLayoutManager$d$a.a) {
                this.b.remove(i);
            }
            if (staggeredGridLayoutManager$d$a2.a >= staggeredGridLayoutManager$d$a.a) {
                this.b.add(i, staggeredGridLayoutManager$d$a);
                return;
            }
            i++;
        }
    }

    public void b() {
        int[] iArr = this.a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.b = null;
    }

    public void c(int i) {
        int[] iArr = this.a;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.a = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int[] iArr3 = new int[o(i)];
            this.a = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = this.a;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public int d(int i) {
        List list = this.b;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (((StaggeredGridLayoutManager$d$a) this.b.get(size)).a >= i) {
                    this.b.remove(size);
                }
            }
        }
        return h(i);
    }

    public StaggeredGridLayoutManager$d$a e(int i, int i2, int i3, boolean z) {
        List list = this.b;
        if (list == null) {
            return null;
        }
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$a = (StaggeredGridLayoutManager$d$a) this.b.get(i4);
            int i5 = staggeredGridLayoutManager$d$a.a;
            if (i5 >= i2) {
                return null;
            }
            if (i5 >= i && (i3 == 0 || staggeredGridLayoutManager$d$a.b == i3 || (z && staggeredGridLayoutManager$d$a.d))) {
                return staggeredGridLayoutManager$d$a;
            }
        }
        return null;
    }

    public StaggeredGridLayoutManager$d$a f(int i) {
        List list = this.b;
        if (list == null) {
            return null;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$a = (StaggeredGridLayoutManager$d$a) this.b.get(size);
            if (staggeredGridLayoutManager$d$a.a == i) {
                return staggeredGridLayoutManager$d$a;
            }
        }
        return null;
    }

    public int g(int i) {
        int[] iArr = this.a;
        if (iArr == null || i >= iArr.length) {
            return -1;
        }
        return iArr[i];
    }

    public int h(int i) {
        int[] iArr = this.a;
        if (iArr == null || i >= iArr.length) {
            return -1;
        }
        int i2 = i(i);
        int[] iArr2 = this.a;
        if (i2 == -1) {
            Arrays.fill(iArr2, i, iArr2.length, -1);
            return this.a.length;
        }
        int iMin = Math.min(i2 + 1, iArr2.length);
        Arrays.fill(this.a, i, iMin, -1);
        return iMin;
    }

    public final int i(int i) {
        if (this.b == null) {
            return -1;
        }
        StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$aF = f(i);
        if (staggeredGridLayoutManager$d$aF != null) {
            this.b.remove(staggeredGridLayoutManager$d$aF);
        }
        int size = this.b.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            }
            if (((StaggeredGridLayoutManager$d$a) this.b.get(i2)).a >= i) {
                break;
            }
            i2++;
        }
        if (i2 == -1) {
            return -1;
        }
        StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$a = (StaggeredGridLayoutManager$d$a) this.b.get(i2);
        this.b.remove(i2);
        return staggeredGridLayoutManager$d$a.a;
    }

    public void j(int i, int i2) {
        int[] iArr = this.a;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        c(i3);
        int[] iArr2 = this.a;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill(this.a, i, i3, -1);
        l(i, i2);
    }

    public void k(int i, int i2) {
        int[] iArr = this.a;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        c(i3);
        int[] iArr2 = this.a;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = this.a;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        m(i, i2);
    }

    public final void l(int i, int i2) {
        List list = this.b;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$a = (StaggeredGridLayoutManager$d$a) this.b.get(size);
            int i3 = staggeredGridLayoutManager$d$a.a;
            if (i3 >= i) {
                staggeredGridLayoutManager$d$a.a = i3 + i2;
            }
        }
    }

    public final void m(int i, int i2) {
        List list = this.b;
        if (list == null) {
            return;
        }
        int i3 = i + i2;
        for (int size = list.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$a = (StaggeredGridLayoutManager$d$a) this.b.get(size);
            int i4 = staggeredGridLayoutManager$d$a.a;
            if (i4 >= i) {
                if (i4 < i3) {
                    this.b.remove(size);
                } else {
                    staggeredGridLayoutManager$d$a.a = i4 - i2;
                }
            }
        }
    }

    public void n(int i, StaggeredGridLayoutManager$f staggeredGridLayoutManager$f) {
        c(i);
        this.a[i] = staggeredGridLayoutManager$f.e;
    }

    public int o(int i) {
        int length = this.a.length;
        while (length <= i) {
            length *= 2;
        }
        return length;
    }
}
