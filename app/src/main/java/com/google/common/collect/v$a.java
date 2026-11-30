package com.google.common.collect;

import defpackage.fw3;
import defpackage.qz1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class v$a extends o$a {
    public Object[] d;
    public int e;

    public v$a(int i, boolean z) {
        super(i);
        if (z) {
            this.d = new Object[v.chooseTableSize(i)];
        }
    }

    @Override // com.google.common.collect.o$b
    public /* bridge */ /* synthetic */ o$b a(Object obj) {
        return j(obj);
    }

    @Override // com.google.common.collect.o$b
    public /* bridge */ /* synthetic */ o e() {
        return o();
    }

    public v$a j(Object obj) {
        fw3.n(obj);
        if (this.d != null && v.chooseTableSize(this.b) <= this.d.length) {
            n(obj);
            return this;
        }
        this.d = null;
        super.g(obj);
        return this;
    }

    public v$a k(Object... objArr) {
        if (this.d == null) {
            super.b(objArr);
            return this;
        }
        for (Object obj : objArr) {
            j(obj);
        }
        return this;
    }

    public v$a l(Iterable iterable) {
        fw3.n(iterable);
        if (this.d == null) {
            super.c(iterable);
            return this;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            j(it.next());
        }
        return this;
    }

    public v$a m(Iterator it) {
        fw3.n(it);
        while (it.hasNext()) {
            j(it.next());
        }
        return this;
    }

    public final void n(Object obj) {
        Objects.requireNonNull(this.d);
        int length = this.d.length - 1;
        int iHashCode = obj.hashCode();
        int iB = qz1.b(iHashCode);
        while (true) {
            int i = iB & length;
            Object[] objArr = this.d;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                objArr[i] = obj;
                this.e += iHashCode;
                super.g(obj);
                return;
            } else if (obj2.equals(obj)) {
                return;
            } else {
                iB = i + 1;
            }
        }
    }

    public v o() {
        v vVarAccess$100;
        int i = this.b;
        if (i == 0) {
            return v.of();
        }
        if (i == 1) {
            Object obj = this.a[0];
            Objects.requireNonNull(obj);
            return v.of(obj);
        }
        if (this.d == null || v.chooseTableSize(i) != this.d.length) {
            vVarAccess$100 = v.access$100(this.b, this.a);
            this.b = vVarAccess$100.size();
        } else {
            boolean zAccess$000 = v.access$000(this.b, this.a.length);
            Object[] objArrCopyOf = this.a;
            if (zAccess$000) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, this.b);
            }
            int i2 = this.e;
            Object[] objArr = this.d;
            vVarAccess$100 = new l0(objArrCopyOf, i2, objArr, objArr.length - 1, this.b);
        }
        this.c = true;
        this.d = null;
        return vVarAccess$100;
    }

    public v$a p(v$a v_a) {
        if (this.d == null) {
            h(v_a.a, v_a.b);
            return this;
        }
        for (int i = 0; i < v_a.b; i++) {
            Object obj = v_a.a[i];
            Objects.requireNonNull(obj);
            j(obj);
        }
        return this;
    }

    public v$a() {
        super(4);
    }
}
