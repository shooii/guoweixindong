package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class du3$f implements t95$a {
    public final n95$b a;

    public du3$f(boolean z) {
        this.a = new du3$e(z);
    }

    @Override // defpackage.t95$a
    public t95 a(Context context, rf0 rf0Var, io0 io0Var, t95$b t95_b, Executor executor, long j, boolean z) {
        try {
            ((t95$a) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(n95$b.class).newInstance(this.a)).a(context, rf0Var, io0Var, t95_b, executor, j, z);
            return null;
        } catch (Exception e) {
            d43.a(e);
            return null;
        }
    }
}
