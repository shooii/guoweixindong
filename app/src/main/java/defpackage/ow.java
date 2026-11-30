package defpackage;

import net.bitdynamic.bitdynamicapp.view.CallInitActivity$e;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class ow implements Runnable {
    public final /* synthetic */ CallInitActivity$e a;
    public final /* synthetic */ String b;

    public /* synthetic */ ow(CallInitActivity$e callInitActivity$e, String str) {
        this.a = callInitActivity$e;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CallInitActivity$e.a(this.a, this.b);
    }
}
