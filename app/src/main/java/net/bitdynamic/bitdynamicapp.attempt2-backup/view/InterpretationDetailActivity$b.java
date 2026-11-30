package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.za2;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationDetailActivity$b implements Runnable {
    public final /* synthetic */ InterpretationDetailActivity a;

    public InterpretationDetailActivity$b(InterpretationDetailActivity interpretationDetailActivity) {
        this.a = interpretationDetailActivity;
    }

    public static /* synthetic */ void a(InterpretationDetailActivity$b interpretationDetailActivity$b, StringBuilder sb) {
        interpretationDetailActivity$b.b(sb);
    }

    public final /* synthetic */ void b(StringBuilder sb) {
        InterpretationDetailActivity.S0(this.a).setText(sb.toString());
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
    @Override // java.lang.Runnable
    public void run() {
        try {
            InterpretationDetailActivity interpretationDetailActivity = this.a;
            int iR0 = InterpretationDetailActivity.R0(interpretationDetailActivity);
            InterpretationDetailActivity.T0(interpretationDetailActivity, iR0 + 1);
            int i = iR0 % 3;
            StringBuilder sb = new StringBuilder();
            sb.append(this.a.getString(R.string.F2));
            for (int i2 = 0; i2 <= i; i2++) {
                sb.append(" .");
            }
            if (InterpretationDetailActivity.S0(this.a) != null) {
                this.a.runOnUiThread(new za2(this, sb));
            }
            this.a.W.postDelayed(this, 1000L);
        } catch (Exception e) {
            e.printStackTrace();
            this.a.W.postDelayed(this, 1000L);
        }
    }
}
