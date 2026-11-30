package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y23 {
    public static final y23$c e = new y23$c();
    public static final h03 f = new y23$a();
    public final List a;
    public final y23$c b;
    public final Set c;
    public final rv3 d;

    public y23(rv3 rv3Var, y23$c y23_c) {
        this.a = new ArrayList();
        this.c = new HashSet();
        this.d = rv3Var;
        this.b = y23_c;
    }

    public static h03 f() {
        return f;
    }

    public final void a(Class cls, Class cls2, i03 i03Var, boolean z) {
        y23$b y23_b = new y23$b(cls, cls2, i03Var);
        List list = this.a;
        list.add(z ? list.size() : 0, y23_b);
    }

    public synchronized void b(Class cls, Class cls2, i03 i03Var) {
        a(cls, cls2, i03Var, true);
    }

    public final h03 c(y23$b y23_b) {
        return (h03) cw3.d(y23_b.c.c(this));
    }

    public synchronized h03 d(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (y23$b y23_b : this.a) {
                if (this.c.contains(y23_b)) {
                    z = true;
                } else if (y23_b.b(cls, cls2)) {
                    this.c.add(y23_b);
                    arrayList.add(c(y23_b));
                    this.c.remove(y23_b);
                }
            }
            if (arrayList.size() > 1) {
                return this.b.a(arrayList, this.d);
            }
            if (arrayList.size() == 1) {
                return (h03) arrayList.get(0);
            }
            if (!z) {
                throw new z44$c((Class<?>) cls, (Class<?>) cls2);
            }
            return f();
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
    }

    public synchronized List e(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (y23$b y23_b : this.a) {
                if (!this.c.contains(y23_b) && y23_b.a(cls)) {
                    this.c.add(y23_b);
                    arrayList.add(c(y23_b));
                    this.c.remove(y23_b);
                }
            }
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
        return arrayList;
    }

    public synchronized List g(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (y23$b y23_b : this.a) {
            if (!arrayList.contains(y23_b.b) && y23_b.a(cls)) {
                arrayList.add(y23_b.b);
            }
        }
        return arrayList;
    }

    public y23(rv3 rv3Var) {
        this(rv3Var, e);
    }
}
