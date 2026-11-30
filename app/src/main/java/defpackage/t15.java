package defpackage;

import net.bitdynamic.bitdynamicapp.view.TouchKeySelectActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class t15 implements Runnable {
    public final /* synthetic */ TouchKeySelectActivity a;
    public final /* synthetic */ int b;

    public /* synthetic */ t15(TouchKeySelectActivity touchKeySelectActivity, int i) {
        this.a = touchKeySelectActivity;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TouchKeySelectActivity.J0(this.a, this.b);
    }
}
