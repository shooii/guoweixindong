package defpackage;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ja4 implements ya4$b {
    public final long a;

    public ja4(long j) {
        this.a = j;
    }

    public static ya4$b a(long j) {
        return new ja4(j);
    }

    @Override // defpackage.ya4$b
    public Object apply(Object obj) {
        return ya4.U(this.a, (SQLiteDatabase) obj);
    }
}
