package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class tq1$a$a extends u0 {
    public final /* synthetic */ tq1$a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq1$a$a(tq1$a tq1_a, int i) {
        super(i);
        this.c = tq1_a;
    }

    @Override // defpackage.u0
    public /* bridge */ /* synthetic */ Object a(int i) {
        return b(i);
    }

    public Iterator b(int i) {
        return this.c.b[i].iterator();
    }
}
