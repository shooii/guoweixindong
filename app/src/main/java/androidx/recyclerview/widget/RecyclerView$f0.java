package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import com.iflytek.sparkchain.utils.DataUtil;
import defpackage.va5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class RecyclerView$f0 {
    public static final List t = Collections.EMPTY_LIST;
    public final View a;
    public WeakReference b;
    public int j;
    public RecyclerView r;
    public RecyclerView$h s;
    public int c = -1;
    public int d = -1;
    public long e = -1;
    public int f = -1;
    public int g = -1;
    public RecyclerView$f0 h = null;
    public RecyclerView$f0 i = null;
    public List k = null;
    public List l = null;
    public int m = 0;
    public RecyclerView$w n = null;
    public boolean o = false;
    public int p = 0;
    public int q = -1;

    public RecyclerView$f0(View view) {
        if (view != null) {
            this.a = view;
        } else {
            xm5.a("itemView may not be null");
            throw null;
        }
    }

    public boolean A() {
        return (this.j & 2) != 0;
    }

    public void B(int i, boolean z) {
        if (this.d == -1) {
            this.d = this.c;
        }
        int i2 = this.g;
        if (i2 == -1) {
            i2 = this.c;
            this.g = i2;
        }
        if (z) {
            this.g = i2 + i;
        }
        this.c += i;
        if (this.a.getLayoutParams() != null) {
            ((RecyclerView$q) this.a.getLayoutParams()).c = true;
        }
    }

    public void C(RecyclerView recyclerView) {
        int i = this.q;
        if (i != -1) {
            this.p = i;
        } else {
            this.p = va5.v(this.a);
        }
        recyclerView.q1(this, 4);
    }

    public void D(RecyclerView recyclerView) {
        recyclerView.q1(this, this.p);
        this.p = 0;
    }

    public void E() {
        this.j = 0;
        this.c = -1;
        this.d = -1;
        this.e = -1L;
        this.g = -1;
        this.m = 0;
        this.h = null;
        this.i = null;
        d();
        this.p = 0;
        this.q = -1;
        RecyclerView.r(this);
    }

    public void F() {
        if (this.d == -1) {
            this.d = this.c;
        }
    }

    public void G(int i, int i2) {
        this.j = (i & i2) | (this.j & (~i2));
    }

    public final void H(boolean z) {
        int i = this.m;
        int i2 = z ? i - 1 : i + 1;
        this.m = i2;
        if (i2 < 0) {
            this.m = 0;
            Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            return;
        }
        if (!z && i2 == 1) {
            this.j |= 16;
        } else if (z && i2 == 0) {
            this.j &= -17;
        }
    }

    public void I(RecyclerView$w recyclerView$w, boolean z) {
        this.n = recyclerView$w;
        this.o = z;
    }

    public boolean J() {
        return (this.j & 16) != 0;
    }

    public boolean K() {
        return (this.j & 128) != 0;
    }

    public void L() {
        this.n.O(this);
    }

    public boolean M() {
        return (this.j & 32) != 0;
    }

    public void a(Object obj) {
        if (obj == null) {
            b(DataUtil.SIZE_1K);
        } else if ((1024 & this.j) == 0) {
            g();
            this.k.add(obj);
        }
    }

    public void b(int i) {
        this.j = i | this.j;
    }

    public void c() {
        this.d = -1;
        this.g = -1;
    }

    public void d() {
        List list = this.k;
        if (list != null) {
            list.clear();
        }
        this.j &= -1025;
    }

    public void e() {
        this.j &= -33;
    }

    public void f() {
        this.j &= -257;
    }

    public final void g() {
        if (this.k == null) {
            ArrayList arrayList = new ArrayList();
            this.k = arrayList;
            this.l = Collections.unmodifiableList(arrayList);
        }
    }

    public boolean h() {
        return (this.j & 16) == 0 && va5.L(this.a);
    }

    public void i(int i, int i2, boolean z) {
        b(8);
        B(i2, z);
        this.c = i;
    }

    public final int j() {
        RecyclerView recyclerView = this.r;
        if (recyclerView == null) {
            return -1;
        }
        return recyclerView.e0(this);
    }

    public final int k() {
        RecyclerView recyclerView;
        RecyclerView$h adapter;
        int iE0;
        if (this.s == null || (recyclerView = this.r) == null || (adapter = recyclerView.getAdapter()) == null || (iE0 = this.r.e0(this)) == -1) {
            return -1;
        }
        return adapter.f(this.s, this, iE0);
    }

    public final long l() {
        return this.e;
    }

    public final int m() {
        return this.f;
    }

    public final int n() {
        int i = this.g;
        return i == -1 ? this.c : i;
    }

    public final int o() {
        return this.d;
    }

    public List p() {
        if ((this.j & DataUtil.SIZE_1K) != 0) {
            return t;
        }
        List list = this.k;
        return (list == null || list.size() == 0) ? t : this.l;
    }

    public boolean q(int i) {
        return (this.j & i) != 0;
    }

    public boolean r() {
        return (this.j & 512) != 0 || u();
    }

    public boolean s() {
        return (this.a.getParent() == null || this.a.getParent() == this.r) ? false : true;
    }

    public boolean t() {
        return (this.j & 1) != 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.c + " id=" + this.e + ", oldPos=" + this.d + ", pLpos:" + this.g);
        if (x()) {
            sb.append(" scrap ");
            sb.append(this.o ? "[changeScrap]" : "[attachedScrap]");
        }
        if (u()) {
            sb.append(" invalid");
        }
        if (!t()) {
            sb.append(" unbound");
        }
        if (A()) {
            sb.append(" update");
        }
        if (w()) {
            sb.append(" removed");
        }
        if (K()) {
            sb.append(" ignored");
        }
        if (y()) {
            sb.append(" tmpDetached");
        }
        if (!v()) {
            sb.append(" not recyclable(" + this.m + ")");
        }
        if (r()) {
            sb.append(" undefined adapter position");
        }
        if (this.a.getParent() == null) {
            sb.append(" no parent");
        }
        sb.append("}");
        return sb.toString();
    }

    public boolean u() {
        return (this.j & 4) != 0;
    }

    public final boolean v() {
        return (this.j & 16) == 0 && !va5.L(this.a);
    }

    public boolean w() {
        return (this.j & 8) != 0;
    }

    public boolean x() {
        return this.n != null;
    }

    public boolean y() {
        return (this.j & 256) != 0;
    }

    public boolean z() {
        return (this.j & 2) != 0;
    }
}
