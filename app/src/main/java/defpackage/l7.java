package defpackage;

import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class l7 implements Runnable {
    public final /* synthetic */ AiMeetingModel a;
    public final /* synthetic */ StringBuilder b;

    public /* synthetic */ l7(AiMeetingModel aiMeetingModel, StringBuilder sb) {
        this.a = aiMeetingModel;
        this.b = sb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m7$a.b(this.a, this.b);
    }
}
