package defpackage;

import net.bitdynamic.bitdynamicapp.view.InterpretationDetailActivity$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class za2 implements Runnable {
    public final /* synthetic */ InterpretationDetailActivity$b a;
    public final /* synthetic */ StringBuilder b;

    public /* synthetic */ za2(InterpretationDetailActivity$b interpretationDetailActivity$b, StringBuilder sb) {
        this.a = interpretationDetailActivity$b;
        this.b = sb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterpretationDetailActivity$b.a(this.a, this.b);
    }
}
