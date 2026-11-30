package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ie4 extends je4 implements Iterator, rk0, yh2 {
    public int a;
    public Object b;
    public Iterator c;
    public rk0 d;

    @Override // defpackage.je4
    public Object a(Object obj, rk0 rk0Var) {
        this.b = obj;
        this.a = 3;
        this.d = rk0Var;
        Object objB = pc2.b();
        if (objB == pc2.b()) {
            fo0.c(rk0Var);
        }
        return objB == pc2.b() ? objB : y55.a;
    }

    @Override // defpackage.je4
    public Object c(Iterator it, rk0 rk0Var) {
        if (!it.hasNext()) {
            return y55.a;
        }
        this.c = it;
        this.a = 2;
        this.d = rk0Var;
        Object objB = pc2.b();
        if (objB == pc2.b()) {
            fo0.c(rk0Var);
        }
        return objB == pc2.b() ? objB : y55.a;
    }

    public final Throwable d() {
        int i = this.a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.a);
    }

    public final Object e() {
        if (hasNext()) {
            return next();
        }
        gv.a();
        return null;
    }

    public final void f(rk0 rk0Var) {
        this.d = rk0Var;
    }

    @Override // defpackage.rk0
    public dl0 getContext() {
        return q71.INSTANCE;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw d();
                }
                Iterator it = this.c;
                it.getClass();
                if (it.hasNext()) {
                    this.a = 2;
                    return true;
                }
                this.c = null;
            }
            this.a = 5;
            rk0 rk0Var = this.d;
            rk0Var.getClass();
            this.d = null;
            rk0Var.resumeWith(v74.m275constructorimpl(y55.a));
        }
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i = this.a;
        if (i == 0 || i == 1) {
            return e();
        }
        if (i == 2) {
            this.a = 1;
            Iterator it = this.c;
            it.getClass();
            return it.next();
        }
        if (i != 3) {
            throw d();
        }
        this.a = 0;
        Object obj = this.b;
        this.b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.rk0
    public void resumeWith(Object obj) throws Throwable {
        x74.b(obj);
        this.a = 4;
    }
}
