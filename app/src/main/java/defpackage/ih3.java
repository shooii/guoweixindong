package defpackage;

import java.lang.reflect.Type;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ih3 extends xh3 {
    public static final ih3 b = new ih3();

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        Map$Entry map$Entry = (Map$Entry) obj;
        if (map$Entry == null) {
            ig2Var.G1();
            return;
        }
        ig2Var.E0();
        ig2Var.J0(map$Entry.getKey());
        ig2Var.S0();
        ig2Var.J0(map$Entry.getValue());
        ig2Var.i();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        Map$Entry map$Entry = (Map$Entry) obj;
        if (map$Entry == null) {
            ig2Var.G1();
            return;
        }
        ig2Var.D0(2);
        ig2Var.J0(map$Entry.getKey());
        ig2Var.J0(map$Entry.getValue());
    }
}
