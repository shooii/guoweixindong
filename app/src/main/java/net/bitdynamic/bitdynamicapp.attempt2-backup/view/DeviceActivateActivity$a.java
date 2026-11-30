package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.R.string;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceActivateActivity$a implements Callback {
    public final /* synthetic */ DeviceActivateActivity a;

    public DeviceActivateActivity$a(DeviceActivateActivity deviceActivateActivity) {
        this.a = deviceActivateActivity;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, net.bitdynamic.bitdynamicapp.view.DeviceActivateActivity] */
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
            this.a.H0(response.message());
            return;
        }
        JSONObject object = JSON.parseObject(response.body().string());
        int iIntValue = object.getInteger("code").intValue();
        DeviceActivateActivity r1 = this.a;
        if (iIntValue != 200) {
            DeviceActivateActivity.T0(r1, object.getString("msg"));
            return;
        }
        DeviceActivateActivity.T0(r1, r1.getString(R.string.e));
        DeviceActivateActivity.W0(this.a);
        DeviceActivateActivity.V0(this.a);
    }
}
