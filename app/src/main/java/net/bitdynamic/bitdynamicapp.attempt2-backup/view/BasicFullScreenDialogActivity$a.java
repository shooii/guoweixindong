package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.dp;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BasicFullScreenDialogActivity$a implements Callback {
    public final /* synthetic */ BasicFullScreenDialogActivity a;

    public BasicFullScreenDialogActivity$a(BasicFullScreenDialogActivity basicFullScreenDialogActivity) {
        this.a = basicFullScreenDialogActivity;
    }

    public static /* synthetic */ void a(BasicFullScreenDialogActivity$a basicFullScreenDialogActivity$a, String str) {
        basicFullScreenDialogActivity$a.b(str);
    }

    public final /* synthetic */ void b(String str) {
        BasicFullScreenDialogActivity.J0(this.a, str);
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) throws IllegalAccessException, IOException, InvocationTargetException {
        JSONObject object;
        String strString = response.body().string();
        if (response.code() == 200 && (object = JSON.parseObject(strString)) != null && object.getIntValue("code") == 200) {
            String string = object.getString("data");
            boolean zIsEmpty = TextUtils.isEmpty(string);
            db dbVar = this.a;
            if (zIsEmpty) {
                dbVar.finish();
            } else {
                dbVar.runOnUiThread(new dp(this, string));
            }
        }
    }
}
