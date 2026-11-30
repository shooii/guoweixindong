package defpackage;

import net.bitdynamic.bitdynamicapp.view.AiDynamicMainActivity$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class g5 implements Runnable {
    public final /* synthetic */ AiDynamicMainActivity$a a;
    public final /* synthetic */ StringBuilder b;

    public /* synthetic */ g5(AiDynamicMainActivity$a aiDynamicMainActivity$a, StringBuilder sb) {
        this.a = aiDynamicMainActivity$a;
        this.b = sb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiDynamicMainActivity$a.a(this.a, this.b);
    }
}
