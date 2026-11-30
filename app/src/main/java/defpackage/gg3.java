package defpackage;

import java.lang.reflect.Type;
import java.util.Currency;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gg3 extends xh3 {
    public static final gg3 c = new gg3(null);
    public static final gg3 d = new gg3(null);
    public static final byte[] e = wd2.b(c55.o(Currency.class));
    public static final long f = wq1.a(c55.o(Currency.class));
    public final Class b;

    public gg3(Class cls) {
        this.b = cls;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.d) {
            writeJSONB(ig2Var, obj, obj2, type, j);
        } else if (obj == null) {
            ig2Var.G1();
        } else {
            ig2Var.S1(((Currency) obj).getCurrencyCode());
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        Currency currency = (Currency) obj;
        if (ig2Var.i0(currency) && this.b == null) {
            ig2Var.b2(e, f);
        }
        ig2Var.S1(currency.getCurrencyCode());
    }
}
