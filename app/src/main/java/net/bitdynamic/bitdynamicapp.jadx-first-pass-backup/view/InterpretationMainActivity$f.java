package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.zo3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationMainActivity$f implements Runnable {
    public final /* synthetic */ InterpretationMainActivity a;

    public InterpretationMainActivity$f(InterpretationMainActivity interpretationMainActivity) {
        this.a = interpretationMainActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            InterpretationMainActivity.q1(this.a).setUsedTranslateDuration(InterpretationMainActivity.t1(this.a) - InterpretationMainActivity.o1(this.a));
            zo3.r(InterpretationMainActivity.q1(this.a));
            this.a.q0.postDelayed(this, 5000L);
        } catch (Exception e) {
            this.a.q0.postDelayed(this, 5000L);
            e.printStackTrace();
        }
    }
}
