package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.w7;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingSummaryActivity$a extends TimerTask {
    public final /* synthetic */ AiMeetingSummaryActivity a;

    public AiMeetingSummaryActivity$a(AiMeetingSummaryActivity aiMeetingSummaryActivity) {
        this.a = aiMeetingSummaryActivity;
    }

    public static /* synthetic */ void a(AiMeetingSummaryActivity$a aiMeetingSummaryActivity$a, StringBuilder sb) {
        aiMeetingSummaryActivity$a.b(sb);
    }

    public final /* synthetic */ void b(StringBuilder sb) {
        AiMeetingSummaryActivity.R0(this.a).setText(sb.toString());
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
    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        try {
            AiMeetingSummaryActivity aiMeetingSummaryActivity = this.a;
            int iQ0 = AiMeetingSummaryActivity.Q0(aiMeetingSummaryActivity);
            AiMeetingSummaryActivity.S0(aiMeetingSummaryActivity, iQ0 + 1);
            int i = iQ0 % 3;
            StringBuilder sb = new StringBuilder();
            sb.append(this.a.getString(R.string.F2));
            for (int i2 = 0; i2 <= i; i2++) {
                sb.append(" .");
            }
            if (AiMeetingSummaryActivity.R0(this.a) != null) {
                this.a.runOnUiThread(new w7(this, sb));
            }
        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
        }
    }
}
