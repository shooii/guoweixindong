package defpackage;

import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class n7 implements Runnable {
    public final /* synthetic */ InterpretationModel a;
    public final /* synthetic */ StringBuilder b;

    public /* synthetic */ n7(InterpretationModel interpretationModel, StringBuilder sb) {
        this.a = interpretationModel;
        this.b = sb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m7$b.b(this.a, this.b);
    }
}
