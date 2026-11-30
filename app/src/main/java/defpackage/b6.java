package defpackage;

import android.view.View;
import net.bitdynamic.bitdynamicapp.view.AiMeetingDetailActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class b6 implements Runnable {
    public final /* synthetic */ AiMeetingDetailActivity a;
    public final /* synthetic */ View b;

    public /* synthetic */ b6(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        this.a = aiMeetingDetailActivity;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiMeetingDetailActivity.K0(this.a, this.b);
    }
}
