package defpackage;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ga4 implements ya4$b {
    public final long a;
    public final q35 b;

    public ga4(long j, q35 q35Var) {
        this.a = j;
        this.b = q35Var;
    }

    public static ya4$b a(long j, q35 q35Var) {
        return new ga4(j, q35Var);
    }

    @Override // defpackage.ya4$b
    public Object apply(Object obj) {
        return ya4.j0(this.a, this.b, (SQLiteDatabase) obj);
    }
}
