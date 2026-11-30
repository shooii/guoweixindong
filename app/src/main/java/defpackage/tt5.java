package defpackage;

import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tt5 extends ut5 {
    public final /* synthetic */ Intent a;
    public final /* synthetic */ qk2 b;

    public tt5(Intent intent, qk2 qk2Var, int i) {
        this.a = intent;
        this.b = qk2Var;
    }

    @Override // defpackage.ut5
    public final void a() {
        Intent intent = this.a;
        if (intent != null) {
            this.b.startActivityForResult(intent, 2);
        }
    }
}
