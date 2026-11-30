package defpackage;

import net.bitdynamic.bitdynamicapp.view.AiDynamicMainActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class w4 implements Runnable {
    public final /* synthetic */ AiDynamicMainActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ w4(AiDynamicMainActivity aiDynamicMainActivity, String str) {
        this.a = aiDynamicMainActivity;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiDynamicMainActivity.S0(this.a, this.b);
    }
}
