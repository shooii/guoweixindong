package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class cq extends c54 {
    public static final Object[] e = new Object[0];
    public static final cq$a[] f = new cq$a[0];
    public final AtomicReference a;
    public final AtomicReference b;
    public final Lock c;
    public final Lock d;

    public cq() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock.readLock();
        this.d = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference(f);
        this.a = new AtomicReference();
    }

    public static cq r(Object obj) {
        return new cq(obj);
    }

    public cq(Object obj) {
        this();
        if (obj != null) {
            this.a.lazySet(obj);
        } else {
            lj5.a("defaultValue == null");
            throw null;
        }
    }
}
