package defpackage;

import android.database.Cursor;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ka4 implements ya4$b {
    public final ya4 a;
    public final List b;
    public final q35 c;

    public ka4(ya4 ya4Var, List list, q35 q35Var) {
        this.a = ya4Var;
        this.b = list;
        this.c = q35Var;
    }

    public static ya4$b a(ya4 ya4Var, List list, q35 q35Var) {
        return new ka4(ya4Var, list, q35Var);
    }

    @Override // defpackage.ya4$b
    public Object apply(Object obj) {
        return ya4.e0(this.a, this.b, this.c, (Cursor) obj);
    }
}
