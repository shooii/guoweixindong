package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.media.AudioManager;
import defpackage.fy;
import defpackage.nw3;
import defpackage.r05;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallTranslateActivity$g extends TimerTask {
    public final /* synthetic */ CallTranslateActivity a;

    public CallTranslateActivity$g(CallTranslateActivity callTranslateActivity) {
        this.a = callTranslateActivity;
    }

    public static /* synthetic */ void a(CallTranslateActivity$g callTranslateActivity$g) {
        callTranslateActivity$g.b();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType.PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final /* synthetic */ void b() {
        CallTranslateActivity callTranslateActivity = this.a;
        CallTranslateActivity.F1(callTranslateActivity, CallTranslateActivity.y1(callTranslateActivity) + 1);
        if (CallTranslateActivity.y1(this.a) >= new nw3().j()) {
            CallTranslateActivity.E1(this.a, false);
            CallTranslateActivity.K1(this.a);
            db dbVar = this.a;
            r05.f(dbVar, dbVar.getString(R.string.G2));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, net.bitdynamic.bitdynamicapp.view.CallTranslateActivity] */
    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        if (CallTranslateActivity.u1(this.a) == null) {
            CallTranslateActivity r0 = this.a;
            CallTranslateActivity.z1(r0, (AudioManager) r0.getSystemService("audio"));
        }
        this.a.runOnUiThread(new fy(this));
    }
}
