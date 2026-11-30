package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import defpackage.cy2;
import defpackage.dy2;
import defpackage.f30;
import defpackage.g30;
import defpackage.hw3;
import defpackage.n72;
import defpackage.n72$a;
import defpackage.o9;
import defpackage.u20;
import defpackage.v62;
import defpackage.wn2;
import defpackage.xf4;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d implements n72, b$a {
    public final Object a;
    public u20 b;
    public int c;
    public n72$a d;
    public boolean e;
    public final n72 f;
    public n72$a g;
    public Executor h;
    public final LongSparseArray i;
    public final LongSparseArray j;
    public int k;
    public final List l;
    public final List m;

    public d(n72 n72Var) {
        this.a = new Object();
        this.b = new d$a(this);
        this.c = 0;
        this.d = new dy2(this);
        this.e = false;
        this.i = new LongSparseArray();
        this.j = new LongSparseArray();
        this.m = new ArrayList();
        this.f = n72Var;
        this.k = 0;
        this.l = new ArrayList(e());
    }

    public static /* synthetic */ void h(d dVar, n72$a n72_a) {
        dVar.getClass();
        n72_a.a(dVar);
    }

    public static /* synthetic */ void i(d dVar, n72 n72Var) {
        synchronized (dVar.a) {
            dVar.c++;
        }
        dVar.n(n72Var);
    }

    public static n72 j(int i, int i2, int i3, int i4) {
        return new o9(ImageReader.newInstance(i, i2, i3, i4));
    }

    @Override // androidx.camera.core.b$a
    public void a(c cVar) {
        synchronized (this.a) {
            k(cVar);
        }
    }

    @Override // defpackage.n72
    public c b() {
        synchronized (this.a) {
            try {
                if (this.l.isEmpty()) {
                    return null;
                }
                if (this.k >= this.l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (int i2 = 0; i2 < this.l.size() - 1; i2++) {
                    if (!this.m.contains(this.l.get(i2))) {
                        arrayList.add((c) this.l.get(i2));
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((c) obj).close();
                }
                int size2 = this.l.size();
                List list = this.l;
                this.k = size2;
                c cVar = (c) list.get(size2 - 1);
                this.m.add(cVar);
                return cVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.n72
    public int c() {
        int iC;
        synchronized (this.a) {
            iC = this.f.c();
        }
        return iC;
    }

    @Override // defpackage.n72
    public void close() {
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.l);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((c) obj).close();
                }
                this.l.clear();
                this.f.close();
                this.e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.n72
    public void d() {
        synchronized (this.a) {
            this.f.d();
            this.g = null;
            this.h = null;
            this.c = 0;
        }
    }

    @Override // defpackage.n72
    public int e() {
        int iE;
        synchronized (this.a) {
            iE = this.f.e();
        }
        return iE;
    }

    @Override // defpackage.n72
    public void f(n72$a n72_a, Executor executor) {
        synchronized (this.a) {
            this.g = (n72$a) hw3.g(n72_a);
            this.h = (Executor) hw3.g(executor);
            this.f.f(this.d, executor);
        }
    }

    @Override // defpackage.n72
    public c g() {
        synchronized (this.a) {
            try {
                if (this.l.isEmpty()) {
                    return null;
                }
                if (this.k >= this.l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                List list = this.l;
                int i = this.k;
                this.k = i + 1;
                c cVar = (c) list.get(i);
                this.m.add(cVar);
                return cVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.n72
    public int getHeight() {
        int height;
        synchronized (this.a) {
            height = this.f.getHeight();
        }
        return height;
    }

    @Override // defpackage.n72
    public Surface getSurface() {
        Surface surface;
        synchronized (this.a) {
            surface = this.f.getSurface();
        }
        return surface;
    }

    @Override // defpackage.n72
    public int getWidth() {
        int width;
        synchronized (this.a) {
            width = this.f.getWidth();
        }
        return width;
    }

    public final void k(c cVar) {
        synchronized (this.a) {
            try {
                int iIndexOf = this.l.indexOf(cVar);
                if (iIndexOf >= 0) {
                    this.l.remove(iIndexOf);
                    int i = this.k;
                    if (iIndexOf <= i) {
                        this.k = i - 1;
                    }
                }
                this.m.remove(cVar);
                if (this.c > 0) {
                    n(this.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(xf4 xf4Var) {
        n72$a n72_a;
        Executor executor;
        synchronized (this.a) {
            try {
                if (this.l.size() < e()) {
                    xf4Var.a(this);
                    this.l.add(xf4Var);
                    n72_a = this.g;
                    executor = this.h;
                } else {
                    wn2.a("TAG", "Maximum image number reached.");
                    xf4Var.close();
                    n72_a = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (n72_a != null) {
            if (executor != null) {
                executor.execute(new cy2(this, n72_a));
            } else {
                n72_a.a(this);
            }
        }
    }

    public u20 m() {
        return this.b;
    }

    public void n(n72 n72Var) {
        c cVarG;
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                int size = this.j.size() + this.l.size();
                if (size >= n72Var.e()) {
                    wn2.a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        cVarG = n72Var.g();
                        if (cVarG != null) {
                            this.c--;
                            size++;
                            this.j.put(cVarG.L().d(), cVarG);
                            o();
                        }
                    } catch (IllegalStateException e) {
                        wn2.b("MetadataImageReader", "Failed to acquire next image.", e);
                        cVarG = null;
                    }
                    if (cVarG == null || this.c <= 0) {
                        break;
                    }
                } while (size < n72Var.e());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        synchronized (this.a) {
            try {
                for (int size = this.i.size() - 1; size >= 0; size--) {
                    v62 v62Var = (v62) this.i.valueAt(size);
                    long jD = v62Var.d();
                    c cVar = (c) this.j.get(jD);
                    if (cVar != null) {
                        this.j.remove(jD);
                        this.i.removeAt(size);
                        l(new xf4(cVar, v62Var));
                    }
                }
                p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p() {
        synchronized (this.a) {
            try {
                if (this.j.size() != 0 && this.i.size() != 0) {
                    long jKeyAt = this.j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.i.keyAt(0);
                    hw3.a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.j.size() - 1; size >= 0; size--) {
                            if (this.j.keyAt(size) < jKeyAt2) {
                                ((c) this.j.valueAt(size)).close();
                                this.j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.i.size() - 1; size2 >= 0; size2--) {
                            if (this.i.keyAt(size2) < jKeyAt) {
                                this.i.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q(f30 f30Var) {
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                this.i.put(f30Var.d(), new g30(f30Var));
                o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public d(int i, int i2, int i3, int i4) {
        this(j(i, i2, i3, i4));
    }
}
