package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout.c;
import com.google.android.material.tabs.TabLayout.e;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.id;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationDetailActivity$a implements TabLayout.c {
    public final /* synthetic */ InterpretationDetailActivity a;

    public InterpretationDetailActivity$a(InterpretationDetailActivity interpretationDetailActivity) {
        this.a = interpretationDetailActivity;
    }

    public void a(TabLayout.e tabLayout.e) {
        InterpretationDetailActivity.U0(this.a, tabLayout.e);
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
    public void b(TabLayout.e tabLayout.e) {
        View viewE = tabLayout.e.e();
        if (viewE != null) {
            TextView textView = (TextView) viewE.findViewById(R.id.E0);
            View viewFindViewById = viewE.findViewById(R.id.D0);
            textView.setTextColor(this.a.getColor(R.color.s));
            viewFindViewById.setBackgroundResource(android.R.color.transparent);
        }
    }

    public void c(TabLayout.e tabLayout.e) {
    }
}
