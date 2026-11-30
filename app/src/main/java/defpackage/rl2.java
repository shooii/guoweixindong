package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rl2 implements yl2 {
    public List a;
    public List b;
    public final boolean c;
    public final AtomicInteger d;
    public final yl2 e = iy.a(new rl2$a(this));
    public iy$a f;

    public rl2(List list, boolean z, Executor executor) {
        this.a = (List) hw3.g(list);
        this.b = new ArrayList(list.size());
        this.c = z;
        this.d = new AtomicInteger(list.size());
        e(executor);
    }

    public void a(Runnable runnable, Executor executor) {
        this.e.a(runnable, executor);
    }

    public final void b() throws InterruptedException {
        List<yl2> list = this.a;
        if (list == null || isDone()) {
            return;
        }
        for (yl2 yl2Var : list) {
            while (!yl2Var.isDone()) {
                try {
                    yl2Var.get();
                } catch (Error e) {
                    throw e;
                } catch (InterruptedException e2) {
                    throw e2;
                } catch (Throwable unused) {
                    if (this.c) {
                        return;
                    }
                }
            }
        }
    }

    public List c() throws InterruptedException {
        b();
        return (List) this.e.get();
    }

    public boolean cancel(boolean z) {
        List list = this.a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((yl2) it.next()).cancel(z);
            }
        }
        return this.e.cancel(z);
    }

    public List d(long j, TimeUnit timeUnit) {
        return (List) this.e.get(j, timeUnit);
    }

    public final void e(Executor executor) {
        a(new rl2$b(this), b70.a());
        if (this.a.isEmpty()) {
            this.f.c(new ArrayList(this.b));
            return;
        }
        for (int i = 0; i < this.a.size(); i++) {
            this.b.add(null);
        }
        List list = this.a;
        for (int i2 = 0; i2 < list.size(); i2++) {
            yl2 yl2Var = (yl2) list.get(i2);
            yl2Var.a(new rl2$c(this, i2, yl2Var), executor);
        }
    }

    public void f(int i, Future future) {
        iy$a iy_a;
        ArrayList arrayList;
        List list = this.b;
        if (isDone() || list == null) {
            hw3.j(this.c, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        try {
                            hw3.j(future.isDone(), "Tried to set value from future which is not done");
                            list.set(i, vw1.m(future));
                            int iDecrementAndGet = this.d.decrementAndGet();
                            hw3.j(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet == 0) {
                                List list2 = this.b;
                                if (list2 != null) {
                                    this.f.c(new ArrayList(list2));
                                } else {
                                    hw3.i(isDone());
                                }
                            }
                        } catch (ExecutionException e) {
                            if (this.c) {
                                this.f.f(e.getCause());
                            }
                            int iDecrementAndGet2 = this.d.decrementAndGet();
                            hw3.j(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet2 == 0) {
                                List list3 = this.b;
                                if (list3 != null) {
                                    iy_a = this.f;
                                    arrayList = new ArrayList(list3);
                                    iy_a.c(arrayList);
                                    return;
                                }
                                hw3.i(isDone());
                            }
                        }
                    } catch (CancellationException unused) {
                        if (this.c) {
                            cancel(false);
                        }
                        int iDecrementAndGet3 = this.d.decrementAndGet();
                        hw3.j(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            List list4 = this.b;
                            if (list4 != null) {
                                iy_a = this.f;
                                arrayList = new ArrayList(list4);
                                iy_a.c(arrayList);
                                return;
                            }
                            hw3.i(isDone());
                        }
                    }
                } catch (Error e2) {
                    this.f.f(e2);
                    int iDecrementAndGet4 = this.d.decrementAndGet();
                    hw3.j(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 == 0) {
                        List list5 = this.b;
                        if (list5 != null) {
                            iy_a = this.f;
                            arrayList = new ArrayList(list5);
                            iy_a.c(arrayList);
                            return;
                        }
                        hw3.i(isDone());
                    }
                }
            } catch (RuntimeException e3) {
                if (this.c) {
                    this.f.f(e3);
                }
                int iDecrementAndGet5 = this.d.decrementAndGet();
                hw3.j(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List list6 = this.b;
                    if (list6 != null) {
                        iy_a = this.f;
                        arrayList = new ArrayList(list6);
                        iy_a.c(arrayList);
                        return;
                    }
                    hw3.i(isDone());
                }
            }
        } catch (Throwable th) {
            int iDecrementAndGet6 = this.d.decrementAndGet();
            hw3.j(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List list7 = this.b;
                if (list7 != null) {
                    this.f.c(new ArrayList(list7));
                } else {
                    hw3.i(isDone());
                }
            }
            throw th;
        }
    }

    public /* bridge */ /* synthetic */ Object get() {
        return c();
    }

    public boolean isCancelled() {
        return this.e.isCancelled();
    }

    public boolean isDone() {
        return this.e.isDone();
    }

    public /* bridge */ /* synthetic */ Object get(long j, TimeUnit timeUnit) {
        return d(j, timeUnit);
    }
}
