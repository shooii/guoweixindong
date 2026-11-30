package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.mw;
import defpackage.rw.a;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallInitActivity$a implements rw.a {
    public final /* synthetic */ CallInitActivity a;

    public CallInitActivity$a(CallInitActivity callInitActivity) {
        this.a = callInitActivity;
    }

    public static /* synthetic */ void b(CallInitActivity$a callInitActivity.a, InterpretationModel interpretationModel) {
        callInitActivity.a.c(interpretationModel);
    }

    @Override // defpackage.rw.a
    public void a(int i, InterpretationModel interpretationModel) {
        new Thread(new mw(this, interpretationModel)).start();
    }

    public final /* synthetic */ void c(InterpretationModel interpretationModel) {
        CallInitActivity.Z0(this.a).delete(interpretationModel);
        CallInitActivity.j1(this.a);
    }
}
