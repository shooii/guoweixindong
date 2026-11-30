package defpackage;

import net.bitdynamic.bitdynamicapp.model.InterpretationModel;
import net.bitdynamic.bitdynamicapp.view.SimultaneousActivity$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class oi4 implements Runnable {
    public final /* synthetic */ SimultaneousActivity$b a;
    public final /* synthetic */ InterpretationModel b;

    public /* synthetic */ oi4(SimultaneousActivity$b simultaneousActivity$b, InterpretationModel interpretationModel) {
        this.a = simultaneousActivity$b;
        this.b = interpretationModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SimultaneousActivity$b.c(this.a, this.b);
    }
}
