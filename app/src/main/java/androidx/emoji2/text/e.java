package androidx.emoji2.text;

import android.content.Context;
import defpackage.rr1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e extends c$c {
    public static final e$a j = new e$a();

    public e(Context context, rr1 rr1Var) {
        super(new e$b(context, rr1Var, j));
    }

    public e c(Executor executor) {
        ((e$b) a()).f(executor);
        return this;
    }
}
