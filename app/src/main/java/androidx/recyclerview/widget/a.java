package androidx.recyclerview.widget;

import defpackage.rv3;
import defpackage.tv3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a implements i$a {
    public rv3 a;
    public final ArrayList b;
    public final ArrayList c;
    public final a$a d;
    public Runnable e;
    public final boolean f;
    public final i g;
    public int h;

    public a(a$a a_a, boolean z) {
        this.a = new tv3(30);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.h = 0;
        this.d = a_a;
        this.f = z;
        this.g = new i(this);
    }

    @Override // androidx.recyclerview.widget.i$a
    public a$b a(int i, int i2, int i3, Object obj) {
        a$b a_b = (a$b) this.a.acquire();
        if (a_b == null) {
            return new a$b(i, i2, i3, obj);
        }
        a_b.a = i;
        a_b.b = i2;
        a_b.d = i3;
        a_b.c = obj;
        return a_b;
    }

    @Override // androidx.recyclerview.widget.i$a
    public void b(a$b a_b) {
        if (this.f) {
            return;
        }
        a_b.c = null;
        this.a.a(a_b);
    }

    public final void c(a$b a_b) {
        s(a_b);
    }

    public final void d(a$b a_b) {
        s(a_b);
    }

    public int e(int i) {
        int size = this.b.size();
        for (int i2 = 0; i2 < size; i2++) {
            a$b a_b = (a$b) this.b.get(i2);
            int i3 = a_b.a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = a_b.b;
                    if (i4 <= i) {
                        int i5 = a_b.d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = a_b.b;
                    if (i6 == i) {
                        i = a_b.d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (a_b.d <= i) {
                            i++;
                        }
                    }
                }
            } else if (a_b.b <= i) {
                i += a_b.d;
            }
        }
        return i;
    }

    public final void f(a$b a_b) {
        boolean z;
        byte b;
        int i = a_b.b;
        int i2 = a_b.d + i;
        byte b2 = -1;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.d.f(i3) != null || h(i3)) {
                if (b2 == 0) {
                    k(a(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b = 1;
            } else {
                if (b2 == 1) {
                    s(a(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            b2 = b;
        }
        if (i4 != a_b.d) {
            b(a_b);
            a_b = a(2, i, i4, null);
        }
        if (b2 == 0) {
            k(a_b);
        } else {
            s(a_b);
        }
    }

    public final void g(a$b a_b) {
        int i = a_b.b;
        int i2 = a_b.d + i;
        int i3 = 0;
        byte b = -1;
        int i4 = i;
        while (i < i2) {
            if (this.d.f(i) != null || h(i)) {
                if (b == 0) {
                    k(a(4, i4, i3, a_b.c));
                    i4 = i;
                    i3 = 0;
                }
                b = 1;
            } else {
                if (b == 1) {
                    s(a(4, i4, i3, a_b.c));
                    i4 = i;
                    i3 = 0;
                }
                b = 0;
            }
            i3++;
            i++;
        }
        if (i3 != a_b.d) {
            Object obj = a_b.c;
            b(a_b);
            a_b = a(4, i4, i3, obj);
        }
        if (b == 0) {
            k(a_b);
        } else {
            s(a_b);
        }
    }

    public final boolean h(int i) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            a$b a_b = (a$b) this.c.get(i2);
            int i3 = a_b.a;
            if (i3 == 8) {
                if (n(a_b.d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = a_b.b;
                int i5 = a_b.d + i4;
                while (i4 < i5) {
                    if (n(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public void i() {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            this.d.c((a$b) this.c.get(i));
        }
        u(this.c);
        this.h = 0;
    }

    public void j() {
        i();
        int size = this.b.size();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= size) {
                u(arrayList);
                this.h = 0;
                return;
            }
            a$b a_b = (a$b) arrayList.get(i);
            int i2 = a_b.a;
            if (i2 == 1) {
                this.d.c(a_b);
                this.d.g(a_b.b, a_b.d);
            } else if (i2 == 2) {
                this.d.c(a_b);
                this.d.h(a_b.b, a_b.d);
            } else if (i2 == 4) {
                this.d.c(a_b);
                this.d.e(a_b.b, a_b.d, a_b.c);
            } else if (i2 == 8) {
                this.d.c(a_b);
                this.d.a(a_b.b, a_b.d);
            }
            Runnable runnable = this.e;
            if (runnable != null) {
                runnable.run();
            }
            i++;
        }
    }

    public final void k(a$b a_b) {
        int i;
        int i2 = a_b.a;
        if (i2 == 1 || i2 == 8) {
            xm5.a("should not dispatch add or move for pre layout");
            return;
        }
        int iW = w(a_b.b, i2);
        int i3 = a_b.b;
        int i4 = a_b.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                b.a("op should be remove or update.", a_b);
                return;
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < a_b.d; i6++) {
            int iW2 = w(a_b.b + (i * i6), a_b.a);
            int i7 = a_b.a;
            if (i7 == 2 ? iW2 != iW : !(i7 == 4 && iW2 == iW + 1)) {
                a$b a_bA = a(i7, iW, i5, a_b.c);
                l(a_bA, i3);
                b(a_bA);
                if (a_b.a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                iW = iW2;
            } else {
                i5++;
            }
        }
        Object obj = a_b.c;
        b(a_b);
        if (i5 > 0) {
            a$b a_bA2 = a(a_b.a, iW, i5, obj);
            l(a_bA2, i3);
            b(a_bA2);
        }
    }

    public void l(a$b a_b, int i) {
        this.d.b(a_b);
        int i2 = a_b.a;
        if (i2 == 2) {
            this.d.h(i, a_b.d);
        } else if (i2 == 4) {
            this.d.e(i, a_b.d, a_b.c);
        } else {
            xm5.a("only remove and update ops can be dispatched in first pass");
        }
    }

    public int m(int i) {
        return n(i, 0);
    }

    public int n(int i, int i2) {
        int size = this.c.size();
        while (i2 < size) {
            a$b a_b = (a$b) this.c.get(i2);
            int i3 = a_b.a;
            int i4 = a_b.b;
            if (i3 == 8) {
                if (i4 == i) {
                    i = a_b.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (a_b.d <= i) {
                        i++;
                    }
                }
            } else if (i4 > i) {
                continue;
            } else if (i3 == 2) {
                int i5 = a_b.d;
                if (i < i4 + i5) {
                    return -1;
                }
                i -= i5;
            } else if (i3 == 1) {
                i += a_b.d;
            }
            i2++;
        }
        return i;
    }

    public boolean o(int i) {
        return (this.h & i) != 0;
    }

    public boolean p() {
        return this.b.size() > 0;
    }

    public boolean q() {
        return (this.c.isEmpty() || this.b.isEmpty()) ? false : true;
    }

    public boolean r(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.b.add(a(4, i, i2, obj));
        this.h |= 4;
        return this.b.size() == 1;
    }

    public final void s(a$b a_b) {
        this.c.add(a_b);
        int i = a_b.a;
        if (i == 1) {
            this.d.g(a_b.b, a_b.d);
            return;
        }
        if (i == 2) {
            this.d.d(a_b.b, a_b.d);
            return;
        }
        if (i == 4) {
            this.d.e(a_b.b, a_b.d, a_b.c);
        } else if (i == 8) {
            this.d.a(a_b.b, a_b.d);
        } else {
            b.a("Unknown update op type for ", a_b);
        }
    }

    public void t() {
        this.g.b(this.b);
        int size = this.b.size();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= size) {
                arrayList.clear();
                return;
            }
            a$b a_b = (a$b) arrayList.get(i);
            int i2 = a_b.a;
            if (i2 == 1) {
                c(a_b);
            } else if (i2 == 2) {
                f(a_b);
            } else if (i2 == 4) {
                g(a_b);
            } else if (i2 == 8) {
                d(a_b);
            }
            Runnable runnable = this.e;
            if (runnable != null) {
                runnable.run();
            }
            i++;
        }
    }

    public void u(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            b((a$b) list.get(i));
        }
        list.clear();
    }

    public void v() {
        u(this.b);
        u(this.c);
        this.h = 0;
    }

    public final int w(int i, int i2) {
        ArrayList arrayList;
        int i3;
        int i4;
        int size = this.c.size() - 1;
        while (true) {
            arrayList = this.c;
            if (size < 0) {
                break;
            }
            a$b a_b = (a$b) arrayList.get(size);
            int i5 = a_b.a;
            int i6 = a_b.b;
            if (i5 == 8) {
                int i7 = a_b.d;
                if (i6 < i7) {
                    i4 = i7;
                    i3 = i6;
                } else {
                    i3 = i7;
                    i4 = i6;
                }
                if (i < i3 || i > i4) {
                    if (i < i6) {
                        if (i2 == 1) {
                            a_b.b = i6 + 1;
                            a_b.d = i7 + 1;
                        } else if (i2 == 2) {
                            a_b.b = i6 - 1;
                            a_b.d = i7 - 1;
                        }
                    }
                } else if (i3 == i6) {
                    if (i2 == 1) {
                        a_b.d = i7 + 1;
                    } else if (i2 == 2) {
                        a_b.d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        a_b.b = i6 + 1;
                    } else if (i2 == 2) {
                        a_b.b = i6 - 1;
                    }
                    i--;
                }
            } else if (i6 <= i) {
                if (i5 == 1) {
                    i -= a_b.d;
                } else if (i5 == 2) {
                    i += a_b.d;
                }
            } else if (i2 == 1) {
                a_b.b = i6 + 1;
            } else if (i2 == 2) {
                a_b.b = i6 - 1;
            }
            size--;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            a$b a_b2 = (a$b) this.c.get(size2);
            int i8 = a_b2.a;
            int i9 = a_b2.d;
            if (i8 == 8) {
                if (i9 == a_b2.b || i9 < 0) {
                    this.c.remove(size2);
                    b(a_b2);
                }
            } else if (i9 <= 0) {
                this.c.remove(size2);
                b(a_b2);
            }
        }
        return i;
    }

    public a(a$a a_a) {
        this(a_a, false);
    }
}
