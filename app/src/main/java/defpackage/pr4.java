package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class pr4 {
    public static mr4 a(mr4 mr4Var) {
        if ((mr4Var instanceof pr4$b) || (mr4Var instanceof pr4$a)) {
            return mr4Var;
        }
        return mr4Var instanceof Serializable ? new pr4$a(mr4Var) : new pr4$b(mr4Var);
    }
}
