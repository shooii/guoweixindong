package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import androidx.appcompat.app.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.j42;
import defpackage.pw3;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.R.string;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LoginActivity$d implements Callback {
    public final /* synthetic */ a a;
    public final /* synthetic */ LoginActivity b;

    public LoginActivity$d(LoginActivity loginActivity, a aVar) {
        this.b = loginActivity;
        this.a = aVar;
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
            a aVar = this.a;
            if (aVar != null && aVar.isShowing()) {
                this.a.dismiss();
            }
            LoginActivity r0 = this.b;
            r0.z0(r0.getString(R.string.J0), j42.a(iOException));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, net.bitdynamic.bitdynamicapp.view.LoginActivity, oo] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Context, net.bitdynamic.bitdynamicapp.view.LoginActivity, oo] */
    /* JADX WARN: Type inference failed for: r3v11, types: [android.content.Context, net.bitdynamic.bitdynamicapp.view.LoginActivity, oo] */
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
        if (response.code() != 200 || response.body() == null) {
            a aVar = this.a;
            if (aVar != null && aVar.isShowing()) {
                this.a.dismiss();
            }
            LoginActivity r2 = this.b;
            r2.z0(r2.getString(R.string.J0), response.message());
            return;
        }
        try {
            JSONObject object = JSON.parseObject(response.body().string());
            if (object == null || object.getIntValue("code") != 200) {
                a aVar2 = this.a;
                if (aVar2 != null && aVar2.isShowing()) {
                    this.a.dismiss();
                }
                LoginActivity r3 = this.b;
                r3.z0(r3.getString(R.string.J0), object.getString("msg"));
                return;
            }
            object.toJSONString();
            JSONObject jSONObject = object.getJSONObject("data");
            if (jSONObject == null || TextUtils.isEmpty(jSONObject.getString("access_token"))) {
                this.b.z0("Invalid Token", "");
                return;
            }
            pw3.Q(LoginActivity.a1(this.b).d());
            pw3.B(jSONObject.getString("access_token"));
            LoginActivity.i1(this.b, this.a);
        } catch (Exception e) {
            a aVar3 = this.a;
            if (aVar3 != null && aVar3.isShowing()) {
                this.a.dismiss();
            }
            LoginActivity r4 = this.b;
            r4.z0(r4.getString(R.string.J0), e.getClass().getSimpleName());
        }
    }
}
