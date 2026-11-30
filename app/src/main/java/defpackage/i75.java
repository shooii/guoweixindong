package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i75 {
    public final String a;
    public final Map b = new LinkedHashMap();

    public i75(String str) {
        this.a = str;
    }

    public static /* synthetic */ boolean a(i75$b i75_b) {
        return i75_b.a() && i75_b.b();
    }

    public static /* synthetic */ boolean b(i75$b i75_b) {
        return i75_b.b();
    }

    public static /* synthetic */ boolean c(i75$b i75_b) {
        return i75_b.b();
    }

    public static /* synthetic */ boolean d(i75$b i75_b) {
        return i75_b.b();
    }

    public mf4$h e() {
        mf4$h mf4_h = new mf4$h();
        ArrayList arrayList = new ArrayList();
        for (Map$Entry map$Entry : this.b.entrySet()) {
            i75$b i75_b = (i75$b) map$Entry.getValue();
            if (i75_b.a() && i75_b.b()) {
                String str = (String) map$Entry.getKey();
                mf4_h.b(i75_b.d());
                arrayList.add(str);
            }
        }
        wn2.a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.a);
        return mf4_h;
    }

    public Collection f() {
        return Collections.unmodifiableCollection(l(new g75()));
    }

    public mf4$h g() {
        mf4$h mf4_h = new mf4$h();
        ArrayList arrayList = new ArrayList();
        for (Map$Entry map$Entry : this.b.entrySet()) {
            i75$b i75_b = (i75$b) map$Entry.getValue();
            if (i75_b.b()) {
                mf4_h.b(i75_b.d());
                arrayList.add((String) map$Entry.getKey());
            }
        }
        wn2.a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.a);
        return mf4_h;
    }

    public Collection h() {
        return Collections.unmodifiableCollection(l(new e75()));
    }

    public Collection i() {
        return Collections.unmodifiableCollection(m(new f75()));
    }

    public Collection j() {
        return Collections.unmodifiableCollection(n(new h75()));
    }

    public final i75$b k(String str, mf4 mf4Var, j75 j75Var, nn4 nn4Var, List list) {
        i75$b i75_b = (i75$b) this.b.get(str);
        if (i75_b != null) {
            return i75_b;
        }
        i75$b i75_b2 = new i75$b(mf4Var, j75Var, nn4Var, list);
        this.b.put(str, i75_b2);
        return i75_b2;
    }

    public final Collection l(i75$a i75_a) {
        ArrayList arrayList = new ArrayList();
        for (Map$Entry map$Entry : this.b.entrySet()) {
            if (i75_a == null || i75_a.a((i75$b) map$Entry.getValue())) {
                arrayList.add(((i75$b) map$Entry.getValue()).d());
            }
        }
        return arrayList;
    }

    public final Collection m(i75$a i75_a) {
        ArrayList arrayList = new ArrayList();
        for (Map$Entry map$Entry : this.b.entrySet()) {
            if (i75_a == null || i75_a.a((i75$b) map$Entry.getValue())) {
                arrayList.add(((i75$b) map$Entry.getValue()).f());
            }
        }
        return arrayList;
    }

    public final Collection n(i75$a i75_a) {
        ArrayList arrayList = new ArrayList();
        for (Map$Entry map$Entry : this.b.entrySet()) {
            if (i75_a == null || i75_a.a((i75$b) map$Entry.getValue())) {
                arrayList.add((i75$b) map$Entry.getValue());
            }
        }
        return arrayList;
    }

    public boolean o(String str) {
        if (this.b.containsKey(str)) {
            return ((i75$b) this.b.get(str)).b();
        }
        return false;
    }

    public void p(String str) {
        this.b.remove(str);
    }

    public void q(String str, mf4 mf4Var, j75 j75Var, nn4 nn4Var, List list) {
        k(str, mf4Var, j75Var, nn4Var, list).g(true);
    }

    public void r(String str, mf4 mf4Var, j75 j75Var, nn4 nn4Var, List list) {
        k(str, mf4Var, j75Var, nn4Var, list).h(true);
        u(str, mf4Var, j75Var, nn4Var, list);
    }

    public void s(String str) {
        if (this.b.containsKey(str)) {
            i75$b i75_b = (i75$b) this.b.get(str);
            i75_b.h(false);
            if (i75_b.a()) {
                return;
            }
            this.b.remove(str);
        }
    }

    public void t(String str) {
        if (this.b.containsKey(str)) {
            i75$b i75_b = (i75$b) this.b.get(str);
            i75_b.g(false);
            if (i75_b.b()) {
                return;
            }
            this.b.remove(str);
        }
    }

    public void u(String str, mf4 mf4Var, j75 j75Var, nn4 nn4Var, List list) {
        if (this.b.containsKey(str)) {
            i75$b i75_b = new i75$b(mf4Var, j75Var, nn4Var, list);
            i75$b i75_b2 = (i75$b) this.b.get(str);
            i75_b.h(i75_b2.b());
            i75_b.g(i75_b2.a());
            this.b.put(str, i75_b);
        }
    }
}
