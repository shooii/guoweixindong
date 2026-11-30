package defpackage;

import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s96 implements al6 {
    public final p96 a;

    public s96(p96 p96Var) {
        Charset charset = jc6.a;
        this.a = p96Var;
        p96Var.a = this;
    }

    public static s96 L(p96 p96Var) {
        s96 s96Var = p96Var.a;
        return s96Var != null ? s96Var : new s96(p96Var);
    }

    @Override // defpackage.al6
    public final void A(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof vb6)) {
            if (!z) {
                while (i2 < list.size()) {
                    p96 p96Var = this.a;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    p96Var.v(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iA += p96.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            this.a.w(iA);
            while (i2 < list.size()) {
                p96 p96Var2 = this.a;
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                p96Var2.w((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        vb6 vb6Var = (vb6) list;
        if (!z) {
            while (i2 < vb6Var.size()) {
                p96 p96Var3 = this.a;
                int iC = vb6Var.c(i2);
                p96Var3.v(i, (iC >> 31) ^ (iC + iC));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < vb6Var.size(); i4++) {
            int iC2 = vb6Var.c(i4);
            iA2 += p96.a((iC2 >> 31) ^ (iC2 + iC2));
        }
        this.a.w(iA2);
        while (i2 < vb6Var.size()) {
            p96 p96Var4 = this.a;
            int iC3 = vb6Var.c(i2);
            p96Var4.w((iC3 >> 31) ^ (iC3 + iC3));
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void B(int i, float f) {
        this.a.j(i, Float.floatToRawIntBits(f));
    }

    @Override // defpackage.al6
    public final void C(int i, List list, boolean z) {
        if (list instanceof rd6) {
            ch5.a(list);
            if (!z) {
                throw null;
            }
            this.a.u(i, 2);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.x(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += p96.b(((Long) list.get(i3)).longValue());
        }
        this.a.w(iB);
        while (i2 < list.size()) {
            this.a.y(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void D(int i, r86 r86Var) {
        this.a.i(i, r86Var);
    }

    @Override // defpackage.al6
    public final void E(int i, Object obj) {
        boolean z = obj instanceof r86;
        p96 p96Var = this.a;
        if (z) {
            p96Var.s(i, (r86) obj);
        } else {
            p96Var.r(i, (xe6) obj);
        }
    }

    @Override // defpackage.al6
    public final void F(int i, Object obj, ih6 ih6Var) {
        this.a.q(i, (xe6) obj, ih6Var);
    }

    @Override // defpackage.al6
    public final void G(int i, List list, boolean z) {
        if (list instanceof rd6) {
            ch5.a(list);
            if (!z) {
                throw null;
            }
            this.a.u(i, 2);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                p96 p96Var = this.a;
                long jLongValue = ((Long) list.get(i2)).longValue();
                p96Var.x(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iB += p96.b((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.a.w(iB);
        while (i2 < list.size()) {
            p96 p96Var2 = this.a;
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            p96Var2.y((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void H(int i, List list, boolean z) {
        if (list instanceof v96) {
            ch5.a(list);
            if (!z) {
                throw null;
            }
            this.a.u(i, 2);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.l(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        this.a.w(i3);
        while (i2 < list.size()) {
            this.a.m(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void I(int i, long j) {
        this.a.l(i, j);
    }

    @Override // defpackage.al6
    public final void J(int i, List list) {
        int i2 = 0;
        if (!(list instanceof ad6)) {
            while (i2 < list.size()) {
                this.a.t(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        ad6 ad6Var = (ad6) list;
        while (i2 < list.size()) {
            Object objZza = ad6Var.zza();
            boolean z = objZza instanceof String;
            p96 p96Var = this.a;
            if (z) {
                p96Var.t(i, (String) objZza);
            } else {
                p96Var.i(i, (r86) objZza);
            }
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void K(int i, long j) {
        this.a.x(i, j);
    }

    @Override // defpackage.al6
    public final void a(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.i(i, (r86) list.get(i2));
        }
    }

    @Override // defpackage.al6
    public final void b(int i, String str) {
        this.a.t(i, str);
    }

    @Override // defpackage.al6
    public final void c(int i, boolean z) {
        this.a.h(i, z);
    }

    @Override // defpackage.al6
    public final void d(int i, Object obj, ih6 ih6Var) {
        p96 p96Var = this.a;
        p96Var.u(i, 3);
        ih6Var.b((xe6) obj, p96Var.a);
        p96Var.u(i, 4);
    }

    @Override // defpackage.al6
    public final void e(int i, long j) {
        this.a.x(i, j);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.al6
    public final void f(int i, List list, boolean z) {
        if (list instanceof g76) {
            ch5.a(list);
            if (!z) {
                throw null;
            }
            this.a.u(i, 2);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.h(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        this.a.w(i3);
        while (i2 < list.size()) {
            this.a.g(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void g(int i, List list, boolean z) {
        if (list instanceof rd6) {
            ch5.a(list);
            if (!z) {
                throw null;
            }
            this.a.u(i, 2);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.l(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        this.a.w(i3);
        while (i2 < list.size()) {
            this.a.m(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void h(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof vb6)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += p96.b(((Integer) list.get(i3)).intValue());
            }
            this.a.w(iB);
            while (i2 < list.size()) {
                this.a.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        vb6 vb6Var = (vb6) list;
        if (!z) {
            while (i2 < vb6Var.size()) {
                this.a.n(i, vb6Var.c(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < vb6Var.size(); i4++) {
            iB2 += p96.b(vb6Var.c(i4));
        }
        this.a.w(iB2);
        while (i2 < vb6Var.size()) {
            this.a.o(vb6Var.c(i2));
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void i(int i, int i2) {
        this.a.n(i, i2);
    }

    @Override // defpackage.al6
    public final void j(int i, double d) {
        this.a.l(i, Double.doubleToRawLongBits(d));
    }

    @Override // defpackage.al6
    public final void k(int i, long j) {
        p96 p96Var = this.a;
        p96Var.x(i, (j >> 63) ^ (j + j));
    }

    @Override // defpackage.al6
    public final void l(int i, List list, boolean z) {
        if (list instanceof rd6) {
            ch5.a(list);
            if (!z) {
                throw null;
            }
            this.a.u(i, 2);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.x(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += p96.b(((Long) list.get(i3)).longValue());
        }
        this.a.w(iB);
        while (i2 < list.size()) {
            this.a.y(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void m(int i, List list, boolean z) {
        if (list instanceof rd6) {
            ch5.a(list);
            if (!z) {
                throw null;
            }
            this.a.u(i, 2);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.l(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        this.a.w(i3);
        while (i2 < list.size()) {
            this.a.m(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void n(int i, int i2) {
        this.a.j(i, i2);
    }

    @Override // defpackage.al6
    public final void o(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof ya6)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.k(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        ya6 ya6Var = (ya6) list;
        if (!z) {
            while (i2 < ya6Var.size()) {
                this.a.j(i, Float.floatToRawIntBits(ya6Var.c(i2)));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < ya6Var.size(); i6++) {
            ya6Var.c(i6);
            i5 += 4;
        }
        this.a.w(i5);
        while (i2 < ya6Var.size()) {
            this.a.k(Float.floatToRawIntBits(ya6Var.c(i2)));
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void p(int i, int i2) {
        p96 p96Var = this.a;
        p96Var.v(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // defpackage.al6
    public final void q(int i) {
        this.a.u(i, 4);
    }

    @Override // defpackage.al6
    public final void r(int i) {
        this.a.u(i, 3);
    }

    @Override // defpackage.al6
    public final void s(int i, int i2) {
        this.a.v(i, i2);
    }

    @Override // defpackage.al6
    public final void t(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof vb6)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        vb6 vb6Var = (vb6) list;
        if (!z) {
            while (i2 < vb6Var.size()) {
                this.a.j(i, vb6Var.c(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < vb6Var.size(); i6++) {
            vb6Var.c(i6);
            i5 += 4;
        }
        this.a.w(i5);
        while (i2 < vb6Var.size()) {
            this.a.k(vb6Var.c(i2));
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void u(int i, int i2) {
        this.a.j(i, i2);
    }

    @Override // defpackage.al6
    public final void v(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof vb6)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.v(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += p96.a(((Integer) list.get(i3)).intValue());
            }
            this.a.w(iA);
            while (i2 < list.size()) {
                this.a.w(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        vb6 vb6Var = (vb6) list;
        if (!z) {
            while (i2 < vb6Var.size()) {
                this.a.v(i, vb6Var.c(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < vb6Var.size(); i4++) {
            iA2 += p96.a(vb6Var.c(i4));
        }
        this.a.w(iA2);
        while (i2 < vb6Var.size()) {
            this.a.w(vb6Var.c(i2));
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void w(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof vb6)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        vb6 vb6Var = (vb6) list;
        if (!z) {
            while (i2 < vb6Var.size()) {
                this.a.j(i, vb6Var.c(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < vb6Var.size(); i6++) {
            vb6Var.c(i6);
            i5 += 4;
        }
        this.a.w(i5);
        while (i2 < vb6Var.size()) {
            this.a.k(vb6Var.c(i2));
            i2++;
        }
    }

    @Override // defpackage.al6
    public final void x(int i, long j) {
        this.a.l(i, j);
    }

    @Override // defpackage.al6
    public final void y(int i, int i2) {
        this.a.n(i, i2);
    }

    @Override // defpackage.al6
    public final void z(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof vb6)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += p96.b(((Integer) list.get(i3)).intValue());
            }
            this.a.w(iB);
            while (i2 < list.size()) {
                this.a.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        vb6 vb6Var = (vb6) list;
        if (!z) {
            while (i2 < vb6Var.size()) {
                this.a.n(i, vb6Var.c(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < vb6Var.size(); i4++) {
            iB2 += p96.b(vb6Var.c(i4));
        }
        this.a.w(iB2);
        while (i2 < vb6Var.size()) {
            this.a.o(vb6Var.c(i2));
            i2++;
        }
    }
}
