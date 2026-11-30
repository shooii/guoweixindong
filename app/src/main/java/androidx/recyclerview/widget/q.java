package androidx.recyclerview.widget;

import defpackage.hp2;
import defpackage.sh4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q {
    public final sh4 a = new sh4();
    public final hp2 b = new hp2();

    public void a(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b) {
        q$a q_aB = (q$a) this.a.get(recyclerView$f0);
        if (q_aB == null) {
            q_aB = q$a.b();
            this.a.put(recyclerView$f0, q_aB);
        }
        q_aB.a |= 2;
        q_aB.b = recyclerView$m$b;
    }

    public void b(RecyclerView$f0 recyclerView$f0) {
        q$a q_aB = (q$a) this.a.get(recyclerView$f0);
        if (q_aB == null) {
            q_aB = q$a.b();
            this.a.put(recyclerView$f0, q_aB);
        }
        q_aB.a |= 1;
    }

    public void c(long j, RecyclerView$f0 recyclerView$f0) {
        this.b.h(j, recyclerView$f0);
    }

    public void d(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b) {
        q$a q_aB = (q$a) this.a.get(recyclerView$f0);
        if (q_aB == null) {
            q_aB = q$a.b();
            this.a.put(recyclerView$f0, q_aB);
        }
        q_aB.c = recyclerView$m$b;
        q_aB.a |= 8;
    }

    public void e(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b) {
        q$a q_aB = (q$a) this.a.get(recyclerView$f0);
        if (q_aB == null) {
            q_aB = q$a.b();
            this.a.put(recyclerView$f0, q_aB);
        }
        q_aB.b = recyclerView$m$b;
        q_aB.a |= 4;
    }

    public void f() {
        this.a.clear();
        this.b.a();
    }

    public RecyclerView$f0 g(long j) {
        return (RecyclerView$f0) this.b.d(j);
    }

    public boolean h(RecyclerView$f0 recyclerView$f0) {
        q$a q_a = (q$a) this.a.get(recyclerView$f0);
        return (q_a == null || (q_a.a & 1) == 0) ? false : true;
    }

    public boolean i(RecyclerView$f0 recyclerView$f0) {
        q$a q_a = (q$a) this.a.get(recyclerView$f0);
        return (q_a == null || (q_a.a & 4) == 0) ? false : true;
    }

    public void j() {
        q$a.a();
    }

    public void k(RecyclerView$f0 recyclerView$f0) {
        p(recyclerView$f0);
    }

    public final RecyclerView$m$b l(RecyclerView$f0 recyclerView$f0, int i) {
        q$a q_a;
        RecyclerView$m$b recyclerView$m$b;
        int iD = this.a.d(recyclerView$f0);
        if (iD >= 0 && (q_a = (q$a) this.a.j(iD)) != null) {
            int i2 = q_a.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                q_a.a = i3;
                if (i == 4) {
                    recyclerView$m$b = q_a.b;
                } else if (i == 8) {
                    recyclerView$m$b = q_a.c;
                } else {
                    xm5.a("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    this.a.h(iD);
                    q$a.c(q_a);
                }
                return recyclerView$m$b;
            }
        }
        return null;
    }

    public RecyclerView$m$b m(RecyclerView$f0 recyclerView$f0) {
        return l(recyclerView$f0, 8);
    }

    public RecyclerView$m$b n(RecyclerView$f0 recyclerView$f0) {
        return l(recyclerView$f0, 4);
    }

    public void o(q$b q_b) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            RecyclerView$f0 recyclerView$f0 = (RecyclerView$f0) this.a.f(size);
            q$a q_a = (q$a) this.a.h(size);
            int i = q_a.a;
            if ((i & 3) == 3) {
                q_b.b(recyclerView$f0);
            } else if ((i & 1) != 0) {
                RecyclerView$m$b recyclerView$m$b = q_a.b;
                if (recyclerView$m$b == null) {
                    q_b.b(recyclerView$f0);
                } else {
                    q_b.c(recyclerView$f0, recyclerView$m$b, q_a.c);
                }
            } else if ((i & 14) == 14) {
                q_b.a(recyclerView$f0, q_a.b, q_a.c);
            } else if ((i & 12) == 12) {
                q_b.d(recyclerView$f0, q_a.b, q_a.c);
            } else if ((i & 4) != 0) {
                q_b.c(recyclerView$f0, q_a.b, null);
            } else if ((i & 8) != 0) {
                q_b.a(recyclerView$f0, q_a.b, q_a.c);
            }
            q$a.c(q_a);
        }
    }

    public void p(RecyclerView$f0 recyclerView$f0) {
        q$a q_a = (q$a) this.a.get(recyclerView$f0);
        if (q_a == null) {
            return;
        }
        q_a.a &= -2;
    }

    public void q(RecyclerView$f0 recyclerView$f0) {
        for (int iK = this.b.k() - 1; iK >= 0; iK--) {
            if (recyclerView$f0 == this.b.l(iK)) {
                this.b.j(iK);
                break;
            }
        }
        q$a q_a = (q$a) this.a.remove(recyclerView$f0);
        if (q_a != null) {
            q$a.c(q_a);
        }
    }
}
