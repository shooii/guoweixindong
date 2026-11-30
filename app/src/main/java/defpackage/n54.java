package defpackage;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n54 {
    public final n54$b a;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final PriorityQueue d = new PriorityQueue();
    public int e = -1;
    public n54$a f;

    public n54(n54$b n54_b) {
        this.a = n54_b;
    }

    public void a(long j, op3 op3Var) {
        int i;
        if (j == -9223372036854775807L || (i = this.e) == 0 || (i != -1 && this.d.size() >= this.e && j < ((n54$a) f85.h((n54$a) this.d.peek())).b)) {
            this.a.a(j, op3Var);
            return;
        }
        op3 op3VarC = c(op3Var);
        n54$a n54_a = this.f;
        if (n54_a != null && j == n54_a.b) {
            n54_a.a.add(op3VarC);
            return;
        }
        n54$a n54_a2 = this.c.isEmpty() ? new n54$a() : (n54$a) this.c.pop();
        n54_a2.b(j, op3VarC);
        this.d.add(n54_a2);
        this.f = n54_a2;
        int i2 = this.e;
        if (i2 != -1) {
            e(i2);
        }
    }

    public void b() {
        this.d.clear();
    }

    public final op3 c(op3 op3Var) {
        op3 op3Var2 = this.b.isEmpty() ? new op3() : (op3) this.b.pop();
        op3Var2.b0(op3Var.a());
        System.arraycopy(op3Var.f(), op3Var.g(), op3Var2.f(), 0, op3Var2.a());
        return op3Var2;
    }

    public void d() {
        e(0);
    }

    public final void e(int i) {
        while (this.d.size() > i) {
            n54$a n54_a = (n54$a) f85.h((n54$a) this.d.poll());
            for (int i2 = 0; i2 < n54_a.a.size(); i2++) {
                this.a.a(n54_a.b, (op3) n54_a.a.get(i2));
                this.b.push((op3) n54_a.a.get(i2));
            }
            n54_a.a.clear();
            n54$a n54_a2 = this.f;
            if (n54_a2 != null && n54_a2.b == n54_a.b) {
                this.f = null;
            }
            this.c.push(n54_a);
        }
    }

    public int f() {
        return this.e;
    }

    public void g(int i) {
        fw3.s(i >= 0);
        this.e = i;
        e(i);
    }
}
