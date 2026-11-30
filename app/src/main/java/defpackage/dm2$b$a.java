package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dm2$b$a extends x25 {
    public final /* synthetic */ dm2$b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm2$b$a(dm2$b dm2_b, ListIterator listIterator) {
        super(listIterator);
        this.b = dm2_b;
    }

    @Override // defpackage.w25
    public Object a(Object obj) {
        return this.b.function.apply(obj);
    }
}
