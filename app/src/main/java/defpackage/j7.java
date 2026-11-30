package defpackage;

import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class j7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ InterpretationModel b;

    public /* synthetic */ j7(int i, InterpretationModel interpretationModel) {
        this.a = i;
        this.b = interpretationModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m7.a(this.a, this.b);
    }
}
