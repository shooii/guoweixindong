package defpackage;

import java.lang.reflect.Type;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rh3 extends xh3 {
    public static final rh3 b = new rh3();

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
        } else {
            ig2Var.S1(((TimeZone) obj).getID());
        }
    }
}
