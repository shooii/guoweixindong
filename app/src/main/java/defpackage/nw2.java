package defpackage;

import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class nw2 implements Runnable {
    public final /* synthetic */ ow2 a;
    public final /* synthetic */ AiMeetingModel b;

    public /* synthetic */ nw2(ow2 ow2Var, AiMeetingModel aiMeetingModel) {
        this.a = ow2Var;
        this.b = aiMeetingModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ow2.O1(this.a, this.b);
    }
}
