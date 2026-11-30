package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.vo2;
import defpackage.wo2;
import defpackage.xo2;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LoginActivity$g extends TimerTask {
    public final /* synthetic */ LoginActivity a;

    public LoginActivity$g(LoginActivity loginActivity) {
        this.a = loginActivity;
    }

    public static /* synthetic */ void a(LoginActivity$g loginActivity$g) {
        loginActivity$g.e();
    }

    public static /* synthetic */ void b(LoginActivity$g loginActivity$g) {
        loginActivity$g.d();
    }

    public static /* synthetic */ void c(LoginActivity$g loginActivity$g) {
        loginActivity$g.f();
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
        LoginActivity.f1(this.a).setText(String.format("%d %s", Integer.valueOf(LoginActivity.Z0(this.a)), this.a.getString(R.string.d2)));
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
    public final /* synthetic */ void e() {
        LoginActivity.f1(this.a).setText(this.a.getString(R.string.e2));
        LoginActivity.f1(this.a).setEnabled(true);
        if (LoginActivity.d1(this.a)) {
            LoginActivity.e1(this.a).setVisibility(0);
        }
    }

    public final /* synthetic */ void f() {
        LoginActivity loginActivity = this.a;
        LoginActivity.g1(loginActivity, LoginActivity.Z0(loginActivity) - 1);
        this.a.runOnUiThread(new wo2(this));
        if (LoginActivity.Z0(this.a) <= 0) {
            LoginActivity.k1(this.a);
            this.a.runOnUiThread(new xo2(this));
        }
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.a.runOnUiThread(new vo2(this));
    }
}
