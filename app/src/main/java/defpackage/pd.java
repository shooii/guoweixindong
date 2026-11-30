package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class pd {
    public final int a;
    public final ArrayDeque b;
    public final Object c = new Object();
    public final n84 d;

    public pd(int i, n84 n84Var) {
        this.a = i;
        this.b = new ArrayDeque(i);
        this.d = n84Var;
    }

    public Object a() {
        Object objRemoveLast;
        synchronized (this.c) {
            objRemoveLast = this.b.removeLast();
        }
        return objRemoveLast;
    }

    public void b(Object obj) {
        Object objA;
        synchronized (this.c) {
            try {
                objA = this.b.size() >= this.a ? a() : null;
                this.b.addFirst(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        n84 n84Var = this.d;
        if (n84Var == null || objA == null) {
            return;
        }
        n84Var.a(objA);
    }

    public boolean c() {
        boolean zIsEmpty;
        synchronized (this.c) {
            zIsEmpty = this.b.isEmpty();
        }
        return zIsEmpty;
    }
}
