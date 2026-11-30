package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class qh5 {
    public static final qh5 b = new qh5();
    public wo3 a = null;

    public static wo3 a(Context context) {
        return b.b(context);
    }

    public final synchronized wo3 b(Context context) {
        wo3 wo3Var;
        try {
            wo3Var = this.a;
            if (wo3Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                wo3Var = new wo3(context);
                this.a = wo3Var;
            }
        } catch (Throwable th) {
            throw th;
        }
        return wo3Var;
    }
}
