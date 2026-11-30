package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.widget.TextView;
import defpackage.ol4;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SplashActivity$b extends TimerTask {
    public final /* synthetic */ SplashActivity a;

    public SplashActivity$b(SplashActivity splashActivity) {
        this.a = splashActivity;
    }

    public static /* synthetic */ void a(SplashActivity$b splashActivity$b) {
        splashActivity$b.b();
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
        TextView textViewG0 = SplashActivity.G0(this.a);
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.getString(R.string.h2));
        sb.append("  ");
        SplashActivity splashActivity = this.a;
        int iC0 = SplashActivity.C0(splashActivity);
        SplashActivity.H0(splashActivity, iC0 - 1);
        sb.append(iC0);
        textViewG0.setText(sb.toString());
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.a.runOnUiThread(new ol4(this));
        if (SplashActivity.C0(this.a) <= 0) {
            SplashActivity.J0(this.a);
        }
    }
}
