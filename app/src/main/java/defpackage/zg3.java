package defpackage;

import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zg3 extends xh3 {
    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if ((ig2Var.U(j) & ig2$b.BrowserSecure.mask) != 0) {
            ig2Var.L1("/**/");
        }
        ke2 ke2Var = (ke2) obj;
        ig2Var.L1(ke2Var.getFunction());
        ig2Var.K1('(');
        List<Object> parameters = ke2Var.getParameters();
        for (int i = 0; i < parameters.size(); i++) {
            if (i != 0) {
                ig2Var.K1(',');
            }
            ig2Var.J0(parameters.get(i));
        }
        ig2Var.K1(')');
    }
}
