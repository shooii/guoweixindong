package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.g85;
import defpackage.r05;
import defpackage.v6;
import defpackage.w6;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingDetailActivity$h extends TimerTask {
    public final /* synthetic */ AiMeetingDetailActivity a;

    public AiMeetingDetailActivity$h(AiMeetingDetailActivity aiMeetingDetailActivity) {
        this.a = aiMeetingDetailActivity;
    }

    public static /* synthetic */ void a(AiMeetingDetailActivity$h aiMeetingDetailActivity$h) {
        aiMeetingDetailActivity$h.c();
    }

    public static /* synthetic */ void b(AiMeetingDetailActivity$h aiMeetingDetailActivity$h) {
        aiMeetingDetailActivity$h.d();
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
    public final /* synthetic */ void c() {
        AiMeetingDetailActivity.p1(this.a).setImageResource(AiMeetingDetailActivity.n1(this.a) ? R.mipmap.k0 : R.mipmap.i0);
        AiMeetingDetailActivity.A1(this.a).setText(this.a.getString(AiMeetingDetailActivity.n1(this.a) ? R.string.W1 : R.string.q1));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context, net.bitdynamic.bitdynamicapp.view.AiMeetingDetailActivity] */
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
        if (!AiMeetingDetailActivity.o1(this.a) || AiMeetingDetailActivity.n1(this.a)) {
            return;
        }
        AiMeetingDetailActivity aiMeetingDetailActivity = this.a;
        AiMeetingDetailActivity.D1(aiMeetingDetailActivity, AiMeetingDetailActivity.m1(aiMeetingDetailActivity) + 1);
        int iM1 = AiMeetingDetailActivity.m1(this.a) / 2;
        AiMeetingDetailActivity.H1(this.a, iM1);
        int i = AiMeetingDetailActivity.s1(this.a).i();
        AiMeetingDetailActivity r2 = this.a;
        if (iM1 > i) {
            r05.g(r2.getString(R.string.G2));
            this.a.a3();
            this.a.runOnUiThread(new w6(this));
            return;
        }
        if (AiMeetingDetailActivity.l1(r2) != null) {
            AiMeetingDetailActivity.l1(this.a).setDuration(iM1);
            if (!AiMeetingDetailActivity.w1(this.a) && iM1 > AiMeetingDetailActivity.u1(this.a)) {
                AiMeetingDetailActivity aiMeetingDetailActivity2 = this.a;
                AiMeetingDetailActivity.G1(aiMeetingDetailActivity2, AiMeetingDetailActivity.l1(aiMeetingDetailActivity2));
                AiMeetingDetailActivity aiMeetingDetailActivity3 = this.a;
                AiMeetingDetailActivity.E1(aiMeetingDetailActivity3, AiMeetingDetailActivity.u1(aiMeetingDetailActivity3) + 120);
            }
        }
        String strI = g85.i(iM1);
        AiMeetingDetailActivity.z1(this.a).setText(strI);
        AiMeetingDetailActivity.B1(this.a).setText(strI);
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.a.runOnUiThread(new v6(this));
    }
}
