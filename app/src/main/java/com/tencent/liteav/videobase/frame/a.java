package com.tencent.liteav.videobase.frame;

import android.os.SystemClock;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.frame.i;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class a<T extends i> {
    private static final long a = 1000;
    private final Map<a$a, Deque<T>> c = new HashMap();
    private volatile boolean d = false;
    private final com.tencent.liteav.base.b.a e = new com.tencent.liteav.base.b.a(a);
    private final g<T> f = new b(this);
    private final String b = null;

    private Deque<T> b(a$a a_a) {
        Deque<T> deque = this.c.get(a_a);
        if (deque != null) {
            return deque;
        }
        LinkedList linkedList = new LinkedList();
        this.c.put(a_a, linkedList);
        return linkedList;
    }

    private void c() {
        T tPeekLast;
        if (this.e.a()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ArrayList arrayList = new ArrayList();
            synchronized (this.c) {
                try {
                    for (Deque<T> deque : this.c.values()) {
                        while (!deque.isEmpty() && ((tPeekLast = deque.peekLast()) == null || jElapsedRealtime - tPeekLast.getLastUsedTimestamp() >= a)) {
                            deque.pollLast();
                            arrayList.add(tPeekLast);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a((i) obj);
            }
        }
    }

    public abstract T a(g<T> gVar, a$a a_a);

    public void a() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.c) {
            try {
                Iterator<Deque<T>> it = this.c.values().iterator();
                while (it.hasNext()) {
                    arrayList.addAll(it.next());
                }
                this.c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a((i) obj);
        }
    }

    public abstract void a(T t);

    public abstract a$a b(T t);

    public void finalize() throws Throwable {
        super.finalize();
        if (this.d) {
            return;
        }
        LiteavLog.e("FramePool", "%s must call destroy() before finalize()!\n%s", getClass().getName(), this.b);
    }

    public void b() {
        this.d = true;
        a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(a aVar, i iVar) {
        if (iVar == 0) {
            return;
        }
        synchronized (aVar.c) {
            try {
                if (aVar.d) {
                    aVar.a(iVar);
                    return;
                }
                Deque<T> dequeB = aVar.b(aVar.b(iVar));
                iVar.updateLastUsedTimestamp(SystemClock.elapsedRealtime());
                dequeB.addFirst(iVar);
                aVar.c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final T a(a$a a_a) {
        T tRemoveFirst;
        synchronized (this.c) {
            try {
                Deque<T> dequeB = b(a_a);
                tRemoveFirst = !dequeB.isEmpty() ? dequeB.removeFirst() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        c();
        if (tRemoveFirst == null) {
            tRemoveFirst = (T) a(this.f, a_a);
        }
        if (tRemoveFirst.retain() != 1) {
            LiteavLog.e("FramePool", "invalid reference count for %s", tRemoveFirst);
        }
        return tRemoveFirst;
    }
}
