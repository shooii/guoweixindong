package defpackage;

import net.bitdynamic.bitdynamicapp.model.InterpretationModel;
import net.bitdynamic.bitdynamicapp.view.CallInitActivity$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class mw implements Runnable {
    public final /* synthetic */ CallInitActivity$a a;
    public final /* synthetic */ InterpretationModel b;

    public /* synthetic */ mw(CallInitActivity$a callInitActivity$a, InterpretationModel interpretationModel) {
        this.a = callInitActivity$a;
        this.b = interpretationModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CallInitActivity$a.b(this.a, this.b);
    }
}
