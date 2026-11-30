package defpackage;

import android.content.Context;
import android.widget.TextView$BufferType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class rr2 implements qr2$a {
    public final Context a;
    public final List b = new ArrayList(3);
    public TextView$BufferType c = TextView$BufferType.SPANNABLE;
    public boolean d = true;

    public rr2(Context context) {
        this.a = context;
    }

    public static List a(List list) {
        return new a54(list).b();
    }

    public qr2$a b(ur2 ur2Var) {
        this.b.add(ur2Var);
        return this;
    }

    @Override // defpackage.qr2$a
    public qr2 build() {
        if (this.b.isEmpty()) {
            uk5.a("No plugins were added to this builder. Use #usePlugin method to add them");
            return null;
        }
        List<ur2> listA = a(this.b);
        qp3$b qp3_b = new qp3$b();
        xr2$a xr2_aI = xr2.i(this.a);
        sr2$b sr2_b = new sr2$b();
        as2$a as2_a = new as2$a();
        wr2$a wr2_a = new wr2$a();
        for (ur2 ur2Var : listA) {
            ur2Var.h(qp3_b);
            ur2Var.a(xr2_aI);
            ur2Var.e(sr2_b);
            ur2Var.k(as2_a);
            ur2Var.i(wr2_a);
        }
        sr2 sr2VarH = sr2_b.h(xr2_aI.z(), wr2_a.build());
        return new tr2(this.c, null, qp3_b.f(), zr2.b(as2_a, sr2VarH), sr2VarH, Collections.unmodifiableList(listA), this.d);
    }
}
