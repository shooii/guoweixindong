package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class dr2$h implements Iterator {
    public int a;
    public int b = -1;
    public dr2$m c;
    public AtomicReferenceArray d;
    public dr2$i e;
    public dr2$g0 f;
    public dr2$g0 g;
    public final /* synthetic */ dr2 h;

    public dr2$h(dr2 dr2Var) {
        this.h = dr2Var;
        this.a = dr2Var.segments.length - 1;
        a();
    }

    public final void a() {
        this.f = null;
        if (d() || e()) {
            return;
        }
        while (true) {
            int i = this.a;
            if (i < 0) {
                return;
            }
            dr2$m[] dr2_mArr = this.h.segments;
            this.a = i - 1;
            dr2$m dr2_m = dr2_mArr[i];
            this.c = dr2_m;
            if (dr2_m.count != 0) {
                AtomicReferenceArray<dr2$i> atomicReferenceArray = this.c.table;
                this.d = atomicReferenceArray;
                this.b = atomicReferenceArray.length() - 1;
                if (e()) {
                    return;
                }
            }
        }
    }

    public boolean b(dr2$i dr2_i) {
        dr2$m dr2_m;
        try {
            Object key = dr2_i.getKey();
            Object liveValue = this.h.getLiveValue(dr2_i);
            if (liveValue == null) {
                return false;
            }
            this.f = new dr2$g0(this.h, key, liveValue);
            return true;
        } finally {
            this.c.postReadCleanup();
        }
    }

    public dr2$g0 c() {
        dr2$g0 dr2_g0 = this.f;
        if (dr2_g0 == null) {
            gv.a();
            return null;
        }
        this.g = dr2_g0;
        a();
        return this.g;
    }

    public boolean d() {
        dr2$i dr2_i = this.e;
        if (dr2_i == null) {
            return false;
        }
        while (true) {
            this.e = dr2_i.c();
            dr2$i dr2_i2 = this.e;
            if (dr2_i2 == null) {
                return false;
            }
            if (b(dr2_i2)) {
                return true;
            }
            dr2_i = this.e;
        }
    }

    public boolean e() {
        while (true) {
            int i = this.b;
            if (i < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.d;
            this.b = i - 1;
            dr2$i dr2_i = (dr2$i) atomicReferenceArray.get(i);
            this.e = dr2_i;
            if (dr2_i != null && (b(dr2_i) || d())) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f != null;
    }

    @Override // java.util.Iterator
    public void remove() {
        df0.e(this.g != null);
        this.h.remove(this.g.getKey());
        this.g = null;
    }
}
