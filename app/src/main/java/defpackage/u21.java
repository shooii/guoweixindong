package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class u21 implements sp3 {
    public static final Set p = new LinkedHashSet(Arrays.asList(ks.class, uz1.class, mi1.class, a42.class, ly4.class, ml2.class, u82.class));
    public static final Map q;
    public CharSequence a;
    public boolean d;
    public boolean h;
    public final List i;
    public final j92 j;
    public final List k;
    public final t21 l;
    public int b = 0;
    public int c = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public final Map m = new LinkedHashMap();
    public List n = new ArrayList();
    public Set o = new LinkedHashSet();

    static {
        HashMap map = new HashMap();
        map.put(ks.class, new ls$a());
        map.put(uz1.class, new vz1$a());
        map.put(mi1.class, new ni1$a());
        map.put(a42.class, new b42$b());
        map.put(ly4.class, new my4$a());
        map.put(ml2.class, new nl2$a());
        map.put(u82.class, new v82$a());
        q = Collections.unmodifiableMap(map);
    }

    public u21(List list, j92 j92Var, List list2) {
        this.i = list;
        this.j = j92Var;
        this.k = list2;
        t21 t21Var = new t21();
        this.l = t21Var;
        g(t21Var);
    }

    public static List l(List list, Set set) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(q.get((Class) it.next()));
        }
        return arrayList;
    }

    public static Set s() {
        return p;
    }

    @Override // defpackage.sp3
    public boolean a() {
        return this.h;
    }

    @Override // defpackage.sp3
    public CharSequence b() {
        return this.a;
    }

    @Override // defpackage.sp3
    public int c() {
        return this.c;
    }

    @Override // defpackage.sp3
    public int d() {
        return this.g;
    }

    @Override // defpackage.sp3
    public int e() {
        return this.e;
    }

    @Override // defpackage.sp3
    public is f() {
        List list = this.n;
        return (is) list.get(list.size() - 1);
    }

    public final void g(is isVar) {
        this.n.add(isVar);
        this.o.add(isVar);
    }

    @Override // defpackage.sp3
    public int getIndex() {
        return this.b;
    }

    public final is h(is isVar) {
        while (!f().d(isVar.e())) {
            n(f());
        }
        f().e().b(isVar.e());
        g(isVar);
        return isVar;
    }

    public final void i(jp3 jp3Var) {
        for (dl2 dl2Var : jp3Var.j()) {
            jp3Var.e().i(dl2Var);
            String strN = dl2Var.n();
            if (!this.m.containsKey(strN)) {
                this.m.put(strN, dl2Var);
            }
        }
    }

    public final void j() {
        CharSequence charSequenceSubSequence;
        if (this.d) {
            int i = this.b + 1;
            CharSequence charSequence = this.a;
            CharSequence charSequenceSubSequence2 = charSequence.subSequence(i, charSequence.length());
            int iA = up3.a(this.c);
            StringBuilder sb = new StringBuilder(charSequenceSubSequence2.length() + iA);
            for (int i2 = 0; i2 < iA; i2++) {
                sb.append(' ');
            }
            sb.append(charSequenceSubSequence2);
            charSequenceSubSequence = sb.toString();
        } else {
            CharSequence charSequence2 = this.a;
            charSequenceSubSequence = charSequence2.subSequence(this.b, charSequence2.length());
        }
        f().f(charSequenceSubSequence);
    }

    public final void k() {
        char cCharAt = this.a.charAt(this.b);
        int i = this.b;
        if (cCharAt != '\t') {
            this.b = i + 1;
            this.c++;
        } else {
            this.b = i + 1;
            int i2 = this.c;
            this.c = i2 + up3.a(i2);
        }
    }

    public final void m() {
        List list = this.n;
        list.remove(list.size() - 1);
    }

    public final void n(is isVar) {
        if (f() == isVar) {
            m();
        }
        if (isVar instanceof jp3) {
            i((jp3) isVar);
        }
        isVar.h();
    }

    public final s21 o() {
        p(this.n);
        w();
        return this.l.i();
    }

    public final void p(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            n((is) list.get(size));
        }
    }

    public final ps q(is isVar) {
        u21$a u21_a = new u21$a(isVar);
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            os osVarA = ((js) it.next()).a(this, u21_a);
            if (osVarA instanceof ps) {
                return (ps) osVarA;
            }
        }
        return null;
    }

    public final void r() {
        int i = this.b;
        int i2 = this.c;
        this.h = true;
        int length = this.a.length();
        while (i < length) {
            char cCharAt = this.a.charAt(i);
            if (cCharAt == '\t') {
                i++;
                i2 += 4 - (i2 % 4);
            } else if (cCharAt != ' ') {
                this.h = false;
                break;
            } else {
                i++;
                i2++;
            }
        }
        this.e = i;
        this.f = i2;
        this.g = i2 - this.c;
    }

    public final void t(CharSequence charSequence) {
        this.a = up3.j(charSequence);
        this.b = 0;
        this.c = 0;
        this.d = false;
        List list = this.n;
        int i = 1;
        for (is isVar : list.subList(1, list.size())) {
            r();
            es esVarG = isVar.g(this);
            if (!(esVarG instanceof fs)) {
                break;
            }
            fs fsVar = (fs) esVarG;
            if (fsVar.g()) {
                n(isVar);
                return;
            }
            if (fsVar.f() != -1) {
                y(fsVar.f());
            } else if (fsVar.e() != -1) {
                x(fsVar.e());
            }
            i++;
        }
        List list2 = this.n;
        ArrayList arrayList = new ArrayList(list2.subList(i, list2.size()));
        is isVar2 = (is) this.n.get(i - 1);
        boolean zIsEmpty = arrayList.isEmpty();
        boolean zA = (isVar2.e() instanceof ip3) || isVar2.a();
        while (zA) {
            r();
            if (a() || (this.g < up3.a && up3.h(this.a, this.e))) {
                y(this.e);
                break;
            }
            ps psVarQ = q(isVar2);
            if (psVarQ == null) {
                y(this.e);
                break;
            }
            if (!zIsEmpty) {
                p(arrayList);
                zIsEmpty = true;
            }
            if (psVarQ.h() != -1) {
                y(psVarQ.h());
            } else if (psVarQ.g() != -1) {
                x(psVarQ.g());
            }
            if (psVarQ.i()) {
                v();
            }
            is[] isVarArrF = psVarQ.f();
            int length = isVarArrF.length;
            int i2 = 0;
            while (i2 < length) {
                is isVar3 = isVarArrF[i2];
                is isVarH = h(isVar3);
                i2++;
                zA = isVar3.a();
                isVar2 = isVarH;
            }
        }
        if (!zIsEmpty && !a() && f().c()) {
            j();
            return;
        }
        if (!zIsEmpty) {
            p(arrayList);
        }
        if (!isVar2.a()) {
            j();
        } else {
            if (a()) {
                return;
            }
            h(new jp3());
            j();
        }
    }

    public s21 u(String str) {
        int i = 0;
        while (true) {
            int iC = up3.c(str, i);
            if (iC == -1) {
                break;
            }
            t(str.substring(i, iC));
            i = iC + 1;
            if (i < str.length() && str.charAt(iC) == '\r' && str.charAt(i) == '\n') {
                i = iC + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            t(str.substring(i));
        }
        return o();
    }

    public final void v() {
        is isVarF = f();
        m();
        this.o.remove(isVarF);
        if (isVarF instanceof jp3) {
            i((jp3) isVarF);
        }
        isVarF.e().l();
    }

    public final void w() {
        g92 g92VarA = this.j.a(new i92(this.k, this.m));
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((is) it.next()).b(g92VarA);
        }
    }

    public final void x(int i) {
        int i2;
        int i3 = this.f;
        if (i >= i3) {
            this.b = this.e;
            this.c = i3;
        }
        int length = this.a.length();
        while (true) {
            i2 = this.c;
            if (i2 >= i || this.b == length) {
                break;
            } else {
                k();
            }
        }
        if (i2 <= i) {
            this.d = false;
            return;
        }
        this.b--;
        this.c = i;
        this.d = true;
    }

    public final void y(int i) {
        int i2 = this.e;
        if (i >= i2) {
            this.b = i2;
            this.c = this.f;
        }
        int length = this.a.length();
        while (true) {
            int i3 = this.b;
            if (i3 >= i || i3 == length) {
                break;
            } else {
                k();
            }
        }
        this.d = false;
    }
}
