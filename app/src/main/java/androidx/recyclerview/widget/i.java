package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i {
    public final i$a a;

    public i(i$a i_a) {
        this.a = i_a;
    }

    public final int a(List list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((a$b) list.get(size)).a != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    public void b(List list) {
        while (true) {
            int iA = a(list);
            if (iA == -1) {
                return;
            } else {
                d(list, iA, iA + 1);
            }
        }
    }

    public final void c(List list, int i, a$b a_b, int i2, a$b a_b2) {
        int i3 = a_b.d;
        int i4 = a_b2.b;
        int i5 = i3 < i4 ? -1 : 0;
        int i6 = a_b.b;
        if (i6 < i4) {
            i5++;
        }
        if (i4 <= i6) {
            a_b.b = i6 + a_b2.d;
        }
        int i7 = a_b2.b;
        if (i7 <= i3) {
            a_b.d = i3 + a_b2.d;
        }
        a_b2.b = i7 + i5;
        list.set(i, a_b2);
        list.set(i2, a_b);
    }

    public final void d(List list, int i, int i2) {
        a$b a_b = (a$b) list.get(i);
        a$b a_b2 = (a$b) list.get(i2);
        int i3 = a_b2.a;
        if (i3 == 1) {
            c(list, i, a_b, i2, a_b2);
        } else if (i3 == 2) {
            e(list, i, a_b, i2, a_b2);
        } else {
            if (i3 != 4) {
                return;
            }
            f(list, i, a_b, i2, a_b2);
        }
    }

    public void e(List list, int i, a$b a_b, int i2, a$b a_b2) {
        int i3;
        boolean z;
        int i4 = a_b.b;
        int i5 = a_b.d;
        boolean z2 = false;
        if (i4 < i5) {
            i3 = a_b2.b;
            if (i3 == i4 && a_b2.d == i5 - i4) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else {
            i3 = a_b2.b;
            if (i3 == i5 + 1 && a_b2.d == i4 - i5) {
                z = true;
                z2 = true;
            } else {
                z = true;
            }
        }
        if (i5 < i3) {
            i3--;
            a_b2.b = i3;
        } else {
            int i6 = a_b2.d;
            if (i5 < i3 + i6) {
                a_b2.d = i6 - 1;
                a_b.a = 2;
                a_b.d = 1;
                if (a_b2.d == 0) {
                    list.remove(i2);
                    this.a.b(a_b2);
                    return;
                }
                return;
            }
        }
        int i7 = a_b.b;
        a$b a_bA = null;
        if (i7 <= i3) {
            a_b2.b = i3 + 1;
        } else {
            int i8 = a_b2.d;
            if (i7 < i3 + i8) {
                a_bA = this.a.a(2, i7 + 1, (i3 + i8) - i7, null);
                a_b2.d = a_b.b - a_b2.b;
            }
        }
        if (z2) {
            list.set(i, a_b2);
            list.remove(i2);
            this.a.b(a_b);
            return;
        }
        if (z) {
            if (a_bA != null) {
                int i9 = a_b.b;
                if (i9 > a_bA.b) {
                    a_b.b = i9 - a_bA.d;
                }
                int i10 = a_b.d;
                if (i10 > a_bA.b) {
                    a_b.d = i10 - a_bA.d;
                }
            }
            int i11 = a_b.b;
            if (i11 > a_b2.b) {
                a_b.b = i11 - a_b2.d;
            }
            int i12 = a_b.d;
            if (i12 > a_b2.b) {
                a_b.d = i12 - a_b2.d;
            }
        } else {
            if (a_bA != null) {
                int i13 = a_b.b;
                if (i13 >= a_bA.b) {
                    a_b.b = i13 - a_bA.d;
                }
                int i14 = a_b.d;
                if (i14 >= a_bA.b) {
                    a_b.d = i14 - a_bA.d;
                }
            }
            int i15 = a_b.b;
            if (i15 >= a_b2.b) {
                a_b.b = i15 - a_b2.d;
            }
            int i16 = a_b.d;
            if (i16 >= a_b2.b) {
                a_b.d = i16 - a_b2.d;
            }
        }
        list.set(i, a_b2);
        if (a_b.b != a_b.d) {
            list.set(i2, a_b);
        } else {
            list.remove(i2);
        }
        if (a_bA != null) {
            list.add(i, a_bA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    public void f(List list, int i, a$b a_b, int i2, a$b a_b2) {
        a$b a_bA;
        int i3;
        int i4;
        int i5;
        int i6 = a_b.d;
        int i7 = a_b2.b;
        a$b a_bA2 = null;
        if (i6 >= i7) {
            int i8 = a_b2.d;
            if (i6 < i7 + i8) {
                a_b2.d = i8 - 1;
                a_bA = this.a.a(4, a_b.b, 1, a_b2.c);
            }
            i3 = a_b.b;
            i4 = a_b2.b;
            if (i3 <= i4) {
                a_b2.b = i4 + 1;
            } else {
                i5 = a_b2.d;
                if (i3 < i4 + i5) {
                    int i9 = (i4 + i5) - i3;
                    a_bA2 = this.a.a(4, i3 + 1, i9, a_b2.c);
                    a_b2.d -= i9;
                }
            }
            list.set(i2, a_b);
            if (a_b2.d > 0) {
                list.set(i, a_b2);
            } else {
                list.remove(i);
                this.a.b(a_b2);
            }
            if (a_bA != null) {
                list.add(i, a_bA);
            }
            if (a_bA2 != null) {
                list.add(i, a_bA2);
            }
        }
        a_b2.b = i7 - 1;
        a_bA = null;
        i3 = a_b.b;
        i4 = a_b2.b;
        if (i3 <= i4) {
            a_b2.b = i4 + 1;
        } else {
            i5 = a_b2.d;
            if (i3 < i4 + i5) {
                int i10 = (i4 + i5) - i3;
                a_bA2 = this.a.a(4, i3 + 1, i10, a_b2.c);
                a_b2.d -= i10;
            }
        }
        list.set(i2, a_b);
        if (a_b2.d > 0) {
            list.set(i, a_b2);
        } else {
            list.remove(i);
            this.a.b(a_b2);
        }
        if (a_bA != null) {
            list.add(i, a_bA);
        }
        if (a_bA2 != null) {
            list.add(i, a_bA2);
        }
    }
}
