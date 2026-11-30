package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.g85;
import defpackage.kc2;
import defpackage.lc2;
import defpackage.nw3;
import defpackage.r05;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationMainActivity$g extends TimerTask {
    public final /* synthetic */ InterpretationMainActivity a;

    public InterpretationMainActivity$g(InterpretationMainActivity interpretationMainActivity) {
        this.a = interpretationMainActivity;
    }

    public static /* synthetic */ void a(InterpretationMainActivity$g interpretationMainActivity.g) {
        interpretationMainActivity.g.d();
    }

    public static /* synthetic */ void b(InterpretationMainActivity$g interpretationMainActivity.g) {
        interpretationMainActivity.g.c();
    }

    public final /* synthetic */ void c() {
        InterpretationMainActivity.p1(this.a).setImageResource(InterpretationMainActivity.r1(this.a) ? R.mipmap.k0 : R.mipmap.h0);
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
    public final /* synthetic */ void d() {
        if (InterpretationMainActivity.r1(this.a)) {
            return;
        }
        InterpretationMainActivity interpretationMainActivity = this.a;
        InterpretationMainActivity.x1(interpretationMainActivity, InterpretationMainActivity.t1(interpretationMainActivity) + 1);
        InterpretationMainActivity.B1(this.a);
        InterpretationMainActivity.s1(this.a).setText(g85.g(InterpretationMainActivity.t1(this.a)));
        if (InterpretationMainActivity.t1(this.a) >= new nw3().j()) {
            try {
                InterpretationMainActivity.w1(this.a, true);
                this.a.runOnUiThread(new lc2(this));
                db dbVar = this.a;
                r05.a(dbVar, dbVar.getString(R.string.G2), 1);
                this.a.N2();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.a.runOnUiThread(new kc2(this));
    }
}
