package defpackage;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.a;
import com.bumptech.glide.load.data.a$a;
import com.bumptech.glide.load.data.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class z44 {
    public final j03 a;
    public final h81 b;
    public final b74 c;
    public final e74 d;
    public final b e;
    public final r25 f;
    public final u62 g;
    public final l03 h = new l03();
    public final qm2 i = new qm2();
    public final rv3 j;

    public z44() {
        rv3 rv3VarE = hh1.e();
        this.j = rv3VarE;
        this.a = new j03(rv3VarE);
        this.b = new h81();
        this.c = new b74();
        this.d = new e74();
        this.e = new b();
        this.f = new r25();
        this.g = new u62();
        r(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    public z44 a(Class cls, e81 e81Var) {
        this.b.a(cls, e81Var);
        return this;
    }

    public z44 b(Class cls, d74 d74Var) {
        this.d.a(cls, d74Var);
        return this;
    }

    public z44 c(Class cls, Class cls2, i03 i03Var) {
        this.a.a(cls, cls2, i03Var);
        return this;
    }

    public z44 d(Class cls, Class cls2, a74 a74Var) {
        e("legacy_append", cls, cls2, a74Var);
        return this;
    }

    public z44 e(String str, Class cls, Class cls2, a74 a74Var) {
        this.c.a(str, a74Var, cls, cls2);
        return this;
    }

    public final List f(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.c.d(cls, cls2)) {
            for (Class cls5 : this.f.b(cls4, cls3)) {
                arrayList.add(new qo0(cls, cls4, cls5, this.c.b(cls, cls4), this.f.a(cls4, cls5), this.j));
            }
        }
        return arrayList;
    }

    public List g() {
        List listB = this.g.b();
        if (listB.isEmpty()) {
            throw new z44$b();
        }
        return listB;
    }

    public pm2 h(Class cls, Class cls2, Class cls3) {
        Class cls4;
        Class cls5;
        Class cls6;
        pm2 pm2VarA = this.i.a(cls, cls2, cls3);
        pm2 pm2Var = null;
        if (this.i.c(pm2VarA)) {
            return null;
        }
        if (pm2VarA != null) {
            return pm2VarA;
        }
        List listF = f(cls, cls2, cls3);
        if (listF.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            pm2Var = new pm2(cls4, cls5, cls6, listF, this.j);
        }
        this.i.d(cls4, cls5, cls6, pm2Var);
        return pm2Var;
    }

    public List i(Object obj) {
        return this.a.d(obj);
    }

    public List j(Class cls, Class cls2, Class cls3) {
        List listA = this.h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList();
            Iterator it = this.a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : this.c.d((Class) it.next(), cls2)) {
                    if (!this.f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public d74 k(u64 u64Var) {
        d74 d74VarB = this.d.b(u64Var.o());
        if (d74VarB != null) {
            return d74VarB;
        }
        throw new z44$d(u64Var.o());
    }

    public a l(Object obj) {
        return this.e.a(obj);
    }

    public e81 m(Object obj) {
        e81 e81VarB = this.b.b(obj.getClass());
        if (e81VarB != null) {
            return e81VarB;
        }
        throw new z44$e(obj.getClass());
    }

    public boolean n(u64 u64Var) {
        return this.d.b(u64Var.o()) != null;
    }

    public z44 o(ImageHeaderParser imageHeaderParser) {
        this.g.a(imageHeaderParser);
        return this;
    }

    public z44 p(a$a a_a) {
        this.e.b(a_a);
        return this;
    }

    public z44 q(Class cls, Class cls2, i74 i74Var) {
        this.f.c(cls, cls2, i74Var);
        return this;
    }

    public final z44 r(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        this.c.e(arrayList);
        return this;
    }
}
