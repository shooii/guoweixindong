package defpackage;

import java.util.List;
import net.bitdynamic.bitdynamicapp.view.AiDynamicMainActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class m4 implements Runnable {
    public final /* synthetic */ AiDynamicMainActivity a;
    public final /* synthetic */ List b;
    public final /* synthetic */ List c;
    public final /* synthetic */ List d;

    public /* synthetic */ m4(AiDynamicMainActivity aiDynamicMainActivity, List list, List list2, List list3) {
        this.a = aiDynamicMainActivity;
        this.b = list;
        this.c = list2;
        this.d = list3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiDynamicMainActivity.X0(this.a, this.b, this.c, this.d);
    }
}
