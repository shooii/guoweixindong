package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class sh3 extends xh3 {
    public static final sh3 c = new sh3(false);
    public static final sh3 d = new sh3(true);
    public final boolean b;

    public sh3(boolean z) {
        this.b = z;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        String string = obj.toString();
        if (this.b) {
            ig2Var.L1(string);
        } else {
            ig2Var.S1(string);
        }
    }
}
