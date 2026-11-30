package defpackage;

import android.app.Application;
import androidx.lifecycle.u;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xg0$h extends qi2 implements ev1 {
    final /* synthetic */ xg0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg0$h(xg0 xg0Var) {
        super(0);
        this.this$0 = xg0Var;
    }

    public final u invoke() {
        Application application = this.this$0.getApplication();
        xg0 xg0Var = this.this$0;
        return new u(application, xg0Var, xg0Var.getIntent() != null ? this.this$0.getIntent().getExtras() : null);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m37invoke() {
        return invoke();
    }
}
