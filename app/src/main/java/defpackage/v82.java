package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class v82 extends h0 {
    public final u82 a = new u82();
    public final List b = new ArrayList();

    @Override // defpackage.is
    public cs e() {
        return this.a;
    }

    @Override // defpackage.h0, defpackage.is
    public void f(CharSequence charSequence) {
        this.b.add(charSequence);
    }

    @Override // defpackage.is
    public es g(sp3 sp3Var) {
        if (sp3Var.d() >= up3.a) {
            return es.a(sp3Var.c() + up3.a);
        }
        return sp3Var.a() ? es.b(sp3Var.e()) : es.d();
    }

    @Override // defpackage.h0, defpackage.is
    public void h() {
        int size = this.b.size() - 1;
        while (size >= 0 && up3.f((CharSequence) this.b.get(size))) {
            size--;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size + 1; i++) {
            sb.append((CharSequence) this.b.get(i));
            sb.append('\n');
        }
        this.a.o(sb.toString());
    }
}
