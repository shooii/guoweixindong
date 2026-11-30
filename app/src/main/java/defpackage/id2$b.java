package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class id2$b extends w0 {
    public final /* synthetic */ Iterator c;
    public final /* synthetic */ jw3 d;

    public id2$b(Iterator it, jw3 jw3Var) {
        this.c = it;
        this.d = jw3Var;
    }

    @Override // defpackage.w0
    public Object a() {
        while (this.c.hasNext()) {
            Object next = this.c.next();
            if (this.d.apply(next)) {
                return next;
            }
        }
        return b();
    }
}
