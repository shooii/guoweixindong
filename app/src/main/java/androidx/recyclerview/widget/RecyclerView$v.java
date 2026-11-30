package androidx.recyclerview.widget;

import android.util.SparseArray;
import defpackage.pv3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$v {
    public SparseArray a = new SparseArray();
    public int b = 0;
    public Set c = Collections.newSetFromMap(new IdentityHashMap());

    public void a() {
        this.b++;
    }

    public void b(RecyclerView$h recyclerView$h) {
        this.c.add(recyclerView$h);
    }

    public void c() {
        for (int i = 0; i < this.a.size(); i++) {
            RecyclerView$v$a recyclerView$v$a = (RecyclerView$v$a) this.a.valueAt(i);
            ArrayList arrayList = recyclerView$v$a.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                pv3.a(((RecyclerView$f0) obj).a);
            }
            recyclerView$v$a.a.clear();
        }
    }

    public void d() {
        this.b--;
    }

    public void e(RecyclerView$h recyclerView$h, boolean z) {
        this.c.remove(recyclerView$h);
        if (this.c.size() != 0 || z) {
            return;
        }
        for (int i = 0; i < this.a.size(); i++) {
            SparseArray sparseArray = this.a;
            ArrayList arrayList = ((RecyclerView$v$a) sparseArray.get(sparseArray.keyAt(i))).a;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                pv3.a(((RecyclerView$f0) arrayList.get(i2)).a);
            }
        }
    }

    public void f(int i, long j) {
        RecyclerView$v$a recyclerView$v$aI = i(i);
        recyclerView$v$aI.d = l(recyclerView$v$aI.d, j);
    }

    public void g(int i, long j) {
        RecyclerView$v$a recyclerView$v$aI = i(i);
        recyclerView$v$aI.c = l(recyclerView$v$aI.c, j);
    }

    public RecyclerView$f0 h(int i) {
        RecyclerView$v$a recyclerView$v$a = (RecyclerView$v$a) this.a.get(i);
        if (recyclerView$v$a == null || recyclerView$v$a.a.isEmpty()) {
            return null;
        }
        ArrayList arrayList = recyclerView$v$a.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!((RecyclerView$f0) arrayList.get(size)).s()) {
                return (RecyclerView$f0) arrayList.remove(size);
            }
        }
        return null;
    }

    public final RecyclerView$v$a i(int i) {
        RecyclerView$v$a recyclerView$v$a = (RecyclerView$v$a) this.a.get(i);
        if (recyclerView$v$a != null) {
            return recyclerView$v$a;
        }
        RecyclerView$v$a recyclerView$v$a2 = new RecyclerView$v$a();
        this.a.put(i, recyclerView$v$a2);
        return recyclerView$v$a2;
    }

    public void j(RecyclerView$h recyclerView$h, RecyclerView$h recyclerView$h2, boolean z) {
        if (recyclerView$h != null) {
            d();
        }
        if (!z && this.b == 0) {
            c();
        }
        if (recyclerView$h2 != null) {
            a();
        }
    }

    public void k(RecyclerView$f0 recyclerView$f0) {
        int iM = recyclerView$f0.m();
        ArrayList arrayList = i(iM).a;
        if (((RecyclerView$v$a) this.a.get(iM)).b <= arrayList.size()) {
            pv3.a(recyclerView$f0.a);
        } else {
            recyclerView$f0.E();
            arrayList.add(recyclerView$f0);
        }
    }

    public long l(long j, long j2) {
        return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
    }

    public boolean m(int i, long j, long j2) {
        long j3 = i(i).d;
        return j3 == 0 || j + j3 < j2;
    }

    public boolean n(int i, long j, long j2) {
        long j3 = i(i).c;
        return j3 == 0 || j + j3 < j2;
    }
}
