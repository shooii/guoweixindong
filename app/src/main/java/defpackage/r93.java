package defpackage;

import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import java.lang.reflect.Type;
import java.util.Currency;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r93 extends gd3 {
    public static final r93 c = new r93();
    public static final long d = wq1.a("Currency");

    public r93() {
        super(Currency.class);
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.o0() == -110) {
            xf2Var.N0();
            long jG2 = xf2Var.G2();
            if (jG2 != d && jG2 != -7860540621745740270L) {
                he2.a(xf2Var.s0("currency not support input autoTypeClass " + xf2Var.m0()));
                return null;
            }
        }
        String strE2 = xf2Var.E2();
        if (strE2 == null || strE2.isEmpty()) {
            return null;
        }
        return Currency.getInstance(strE2);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        String strE2;
        if (xf2Var.D0()) {
            ie2 ie2Var = new ie2();
            xf2Var.A2(ie2Var, new xf2$d[0]);
            strE2 = ie2Var.getString(DeepLinkPresetEvent.UMEventParamCurrency);
            if (strE2 == null) {
                strE2 = ie2Var.getString("currencyCode");
            }
        } else {
            strE2 = xf2Var.E2();
        }
        if (strE2 == null || strE2.isEmpty()) {
            return null;
        }
        return Currency.getInstance(strE2);
    }
}
