package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import defpackage.cb2.a;
import defpackage.ni4;
import defpackage.oi4;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SimultaneousActivity$b implements cb2.a {
    public final /* synthetic */ SimultaneousActivity a;

    public SimultaneousActivity$b(SimultaneousActivity simultaneousActivity) {
        this.a = simultaneousActivity;
    }

    public static /* synthetic */ void c(SimultaneousActivity$b simultaneousActivity.b, InterpretationModel interpretationModel) {
        simultaneousActivity.b.e(interpretationModel);
    }

    public static /* synthetic */ void d(SimultaneousActivity$b simultaneousActivity.b, InterpretationModel interpretationModel) {
        simultaneousActivity.b.f(interpretationModel);
    }

    @Override // defpackage.cb2.a
    public void a(int i, InterpretationModel interpretationModel) {
        new Thread(new oi4(this, interpretationModel)).start();
    }

    @Override // defpackage.cb2.a
    public void b(int i, InterpretationModel interpretationModel) {
        new Handler().postDelayed(new ni4(this, interpretationModel), 20L);
    }

    public final /* synthetic */ void e(InterpretationModel interpretationModel) {
        SimultaneousActivity.U0(this.a).delete(interpretationModel);
        SimultaneousActivity.X0(this.a);
    }

    public final /* synthetic */ void f(InterpretationModel interpretationModel) {
        if (SimultaneousActivity.V0(this.a)) {
            return;
        }
        Intent intent = new Intent((Context) this.a, (Class<?>) InterpretationDetailActivity.class);
        intent.putExtra("model", interpretationModel);
        this.a.startActivity(intent);
    }
}
