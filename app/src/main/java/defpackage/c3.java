package defpackage;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c3 extends x2 {
    public static final c3$a a = new c3$a(null);

    @Override // defpackage.x2
    public /* bridge */ /* synthetic */ Intent a(Context context, Object obj) {
        return d(context, (Intent) obj);
    }

    @Override // defpackage.x2
    public /* bridge */ /* synthetic */ Object c(int i, Intent intent) {
        return e(i, intent);
    }

    public Intent d(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        return intent;
    }

    public v2 e(int i, Intent intent) {
        return new v2(i, intent);
    }
}
