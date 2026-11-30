package defpackage;

import net.bitdynamic.bitdynamicapp.view.BasicFullScreenDialogActivity$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class dp implements Runnable {
    public final /* synthetic */ BasicFullScreenDialogActivity$a a;
    public final /* synthetic */ String b;

    public /* synthetic */ dp(BasicFullScreenDialogActivity$a basicFullScreenDialogActivity$a, String str) {
        this.a = basicFullScreenDialogActivity$a;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BasicFullScreenDialogActivity$a.a(this.a, this.b);
    }
}
