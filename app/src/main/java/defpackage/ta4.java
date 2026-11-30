package defpackage;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ta4 implements ya4$b {
    public final ya4 a;
    public final q35 b;
    public final q91 c;

    public ta4(ya4 ya4Var, q35 q35Var, q91 q91Var) {
        this.a = ya4Var;
        this.b = q35Var;
        this.c = q91Var;
    }

    public static ya4$b a(ya4 ya4Var, q35 q35Var, q91 q91Var) {
        return new ta4(ya4Var, q35Var, q91Var);
    }

    @Override // defpackage.ya4$b
    public Object apply(Object obj) {
        return ya4.g0(this.a, this.b, this.c, (SQLiteDatabase) obj);
    }
}
