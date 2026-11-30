package defpackage;

import com.google.common.collect.p;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fd5 implements eq4 {
    public final op3 a = new op3();
    public final op3 b = new op3();
    public final fd5$b c;
    public Inflater d;

    public fd5(List list) {
        fd5$b fd5_b = new fd5$b();
        this.c = fd5_b;
        fd5_b.k(new String((byte[]) list.get(0), StandardCharsets.UTF_8));
    }

    @Override // defpackage.eq4
    public void a(byte[] bArr, int i, int i2, eq4$b eq4_b, wj0 wj0Var) {
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        vl0 vl0VarC = c();
        wj0Var.accept(new dm0(vl0VarC != null ? p.of(vl0VarC) : p.of(), -9223372036854775807L, 5000000L));
    }

    public final vl0 c() {
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (f85.M0(this.a, this.b, inflater)) {
            this.a.d0(this.b.f(), this.b.j());
        }
        this.c.o();
        int iA = this.a.a();
        if (iA < 2 || this.a.Y() != iA) {
            return null;
        }
        fd5$b.a(this.c, this.a);
        return this.c.b(this.a);
    }
}
