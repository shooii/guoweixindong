package defpackage;

import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;
import net.bitdynamic.bitdynamicapp.view.AiMeetingListActivity$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class e7 implements Runnable {
    public final /* synthetic */ AiMeetingListActivity$a a;
    public final /* synthetic */ AiMeetingModel b;

    public /* synthetic */ e7(AiMeetingListActivity$a aiMeetingListActivity$a, AiMeetingModel aiMeetingModel) {
        this.a = aiMeetingListActivity$a;
        this.b = aiMeetingModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiMeetingListActivity$a.c(this.a, this.b);
    }
}
