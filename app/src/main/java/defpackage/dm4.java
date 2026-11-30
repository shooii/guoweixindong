package defpackage;

import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class dm4 implements jx0 {
    public final char a;
    public int b = 0;
    public LinkedList c = new LinkedList();

    public dm4(char c) {
        this.a = c;
    }

    @Override // defpackage.jx0
    public void a(fx4 fx4Var, fx4 fx4Var2, int i) {
        g(i).a(fx4Var, fx4Var2, i);
    }

    @Override // defpackage.jx0
    public char b() {
        return this.a;
    }

    @Override // defpackage.jx0
    public int c() {
        return this.b;
    }

    @Override // defpackage.jx0
    public char d() {
        return this.a;
    }

    @Override // defpackage.jx0
    public int e(kx0 kx0Var, kx0 kx0Var2) {
        return g(kx0Var.length()).e(kx0Var, kx0Var2);
    }

    public void f(jx0 jx0Var) {
        int iC = jx0Var.c();
        ListIterator listIterator = this.c.listIterator();
        while (listIterator.hasNext()) {
            int iC2 = ((jx0) listIterator.next()).c();
            if (iC > iC2) {
                listIterator.previous();
                listIterator.add(jx0Var);
                return;
            } else if (iC == iC2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + iC);
            }
        }
        this.c.add(jx0Var);
        this.b = iC;
    }

    public final jx0 g(int i) {
        for (jx0 jx0Var : this.c) {
            if (jx0Var.c() <= i) {
                return jx0Var;
            }
        }
        return (jx0) this.c.getFirst();
    }
}
