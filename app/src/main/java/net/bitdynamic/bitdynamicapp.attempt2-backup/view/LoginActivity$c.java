package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.j42;
import defpackage.to2;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.R.string;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LoginActivity$c implements Callback {
    public final /* synthetic */ LoginActivity a;

    public LoginActivity$c(LoginActivity loginActivity) {
        this.a = loginActivity;
    }

    public static /* synthetic */ void a(LoginActivity$c loginActivity$c) {
        loginActivity$c.b();
    }

    private /* synthetic */ void b() {
        LoginActivity.c1(this.a).requestFocus();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, net.bitdynamic.bitdynamicapp.view.LoginActivity, oo] */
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
    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        try {
            iOException.getMessage();
            LoginActivity r0 = this.a;
            r0.z0(r0.getString(R.string.e2), j42.a(iOException));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.app.Activity, android.content.Context, net.bitdynamic.bitdynamicapp.view.LoginActivity, oo] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, net.bitdynamic.bitdynamicapp.view.LoginActivity, oo] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Context, net.bitdynamic.bitdynamicapp.view.LoginActivity, oo] */
    /* JADX WARN: Type inference failed for: r3v12, types: [android.content.Context, net.bitdynamic.bitdynamicapp.view.LoginActivity, oo] */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.content.Context, net.bitdynamic.bitdynamicapp.view.LoginActivity, oo] */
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
    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        if (response.code() != 200) {
            LoginActivity r2 = this.a;
            r2.z0(r2.getString(R.string.e2), response.message());
            return;
        }
        try {
            String strString = response.body().string();
            JSONObject object = JSON.parseObject(strString);
            if (object == null) {
                LoginActivity r4 = this.a;
                r4.z0(r4.getString(R.string.e2), strString);
                return;
            }
            object.toJSONString();
            int intValue = object.getIntValue("code");
            LoginActivity r1 = this.a;
            if (intValue != 200) {
                r1.z0(r1.getString(R.string.e2), object.getString("msg"));
                return;
            }
            r1.runOnUiThread(new to2(this));
            LoginActivity r3 = this.a;
            r3.G0(r3.getString(R.string.e2));
        } catch (Exception e) {
            LoginActivity r5 = this.a;
            r5.z0(r5.getString(R.string.e2), e.getClass().getSimpleName());
        }
    }
}
