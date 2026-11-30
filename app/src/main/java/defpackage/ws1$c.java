package defpackage;

import android.os.Bundle;
import androidx.lifecycle.t;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ws1$c extends ws1$m {
    public final /* synthetic */ ws1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws1$c(ws1 ws1Var) {
        super(null);
        this.a = ws1Var;
    }

    @Override // defpackage.ws1$m
    public void a() {
        this.a.X.c();
        t.c(this.a);
        Bundle bundle = this.a.b;
        this.a.X.d(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
