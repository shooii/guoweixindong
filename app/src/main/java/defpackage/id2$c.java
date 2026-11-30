package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class id2$c extends w25 {
    public final /* synthetic */ uv1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id2$c(Iterator it, uv1 uv1Var) {
        super(it);
        this.b = uv1Var;
    }

    @Override // defpackage.w25
    public Object a(Object obj) {
        return this.b.apply(obj);
    }
}
