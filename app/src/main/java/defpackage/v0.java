package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class v0 implements Iterator {
    public v0$a a = v0$a.NOT_READY;
    public Object b;

    public abstract Object a();

    public final Object b() {
        this.a = v0$a.DONE;
        return null;
    }

    public final boolean c() {
        this.a = v0$a.FAILED;
        this.b = a();
        if (this.a == v0$a.DONE) {
            return false;
        }
        this.a = v0$a.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        fw3.s(this.a != v0$a.FAILED);
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return c();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        this.a = v0$a.NOT_READY;
        Object objA = q53.a(this.b);
        this.b = null;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
