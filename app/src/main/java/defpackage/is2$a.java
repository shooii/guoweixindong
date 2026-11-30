package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class is2$a extends o0 implements es2 {
    public final /* synthetic */ is2 a;

    public is2$a(is2 is2Var) {
        this.a = is2Var;
    }

    public static ds2 c(is2$a is2_a, int i) {
        return is2_a.f(i);
    }

    @Override // defpackage.o0, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof ds2) {
            return d((ds2) obj);
        }
        return false;
    }

    public /* bridge */ boolean d(ds2 ds2Var) {
        return super.contains(ds2Var);
    }

    public ds2 f(int i) {
        ba2 ba2VarD = w44.d(is2.b(this.a), i);
        if (ba2VarD.j().intValue() < 0) {
            return null;
        }
        String strGroup = is2.b(this.a).group(i);
        strGroup.getClass();
        return new ds2(strGroup, ba2VarD);
    }

    @Override // defpackage.o0
    public int getSize() {
        return is2.b(this.a).groupCount() + 1;
    }

    @Override // defpackage.o0, java.util.Collection
    public boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return qe4.m(pf0.N(hf0.l(this)), new hs2(this)).iterator();
    }
}
