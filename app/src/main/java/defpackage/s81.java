package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class s81 extends vg4 {
    public s81(v84 v84Var) {
        super(v84Var);
    }

    public abstract void bind(gs4 gs4Var, Object obj);

    public final void insert(Iterable<Object> iterable) {
        gs4 gs4VarAcquire = acquire();
        try {
            Iterator<Object> it = iterable.iterator();
            while (it.hasNext()) {
                bind(gs4VarAcquire, it.next());
                gs4VarAcquire.B();
            }
            release(gs4VarAcquire);
        } catch (Throwable th) {
            release(gs4VarAcquire);
            throw th;
        }
    }

    public final long insertAndReturnId(Object obj) {
        gs4 gs4VarAcquire = acquire();
        try {
            bind(gs4VarAcquire, obj);
            return gs4VarAcquire.B();
        } finally {
            release(gs4VarAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Collection<Object> collection) {
        gs4 gs4VarAcquire = acquire();
        try {
            long[] jArr = new long[collection.size()];
            Iterator<Object> it = collection.iterator();
            int i = 0;
            while (it.hasNext()) {
                bind(gs4VarAcquire, it.next());
                jArr[i] = gs4VarAcquire.B();
                i++;
            }
            release(gs4VarAcquire);
            return jArr;
        } catch (Throwable th) {
            release(gs4VarAcquire);
            throw th;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Collection<Object> collection) {
        gs4 gs4VarAcquire = acquire();
        try {
            Long[] lArr = new Long[collection.size()];
            Iterator<Object> it = collection.iterator();
            int i = 0;
            while (it.hasNext()) {
                bind(gs4VarAcquire, it.next());
                lArr[i] = Long.valueOf(gs4VarAcquire.B());
                i++;
            }
            release(gs4VarAcquire);
            return lArr;
        } catch (Throwable th) {
            release(gs4VarAcquire);
            throw th;
        }
    }

    public final List<Long> insertAndReturnIdsList(Collection<Object> collection) {
        gs4 gs4VarAcquire = acquire();
        try {
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator<Object> it = collection.iterator();
            int i = 0;
            while (it.hasNext()) {
                bind(gs4VarAcquire, it.next());
                arrayList.add(i, Long.valueOf(gs4VarAcquire.B()));
                i++;
            }
            release(gs4VarAcquire);
            return arrayList;
        } catch (Throwable th) {
            release(gs4VarAcquire);
            throw th;
        }
    }

    public final void insert(Object[] objArr) {
        gs4 gs4VarAcquire = acquire();
        try {
            for (Object obj : objArr) {
                bind(gs4VarAcquire, obj);
                gs4VarAcquire.B();
            }
            release(gs4VarAcquire);
        } catch (Throwable th) {
            release(gs4VarAcquire);
            throw th;
        }
    }

    public final void insert(Object obj) {
        gs4 gs4VarAcquire = acquire();
        try {
            bind(gs4VarAcquire, obj);
            gs4VarAcquire.B();
        } finally {
            release(gs4VarAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Object[] objArr) {
        gs4 gs4VarAcquire = acquire();
        try {
            long[] jArr = new long[objArr.length];
            int i = 0;
            for (Object obj : objArr) {
                bind(gs4VarAcquire, obj);
                jArr[i] = gs4VarAcquire.B();
                i++;
            }
            release(gs4VarAcquire);
            return jArr;
        } catch (Throwable th) {
            release(gs4VarAcquire);
            throw th;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Object[] objArr) {
        gs4 gs4VarAcquire = acquire();
        try {
            Long[] lArr = new Long[objArr.length];
            int i = 0;
            for (Object obj : objArr) {
                bind(gs4VarAcquire, obj);
                lArr[i] = Long.valueOf(gs4VarAcquire.B());
                i++;
            }
            release(gs4VarAcquire);
            return lArr;
        } catch (Throwable th) {
            release(gs4VarAcquire);
            throw th;
        }
    }

    public final List<Long> insertAndReturnIdsList(Object[] objArr) {
        gs4 gs4VarAcquire = acquire();
        try {
            ArrayList arrayList = new ArrayList(objArr.length);
            int i = 0;
            for (Object obj : objArr) {
                bind(gs4VarAcquire, obj);
                arrayList.add(i, Long.valueOf(gs4VarAcquire.B()));
                i++;
            }
            release(gs4VarAcquire);
            return arrayList;
        } catch (Throwable th) {
            release(gs4VarAcquire);
            throw th;
        }
    }
}
