package net.bitdynamic.bitdynamicapp.jpush;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.g85;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.model.MessageInfoModel;
import net.bitdynamic.bitdynamicapp.model.NodeServiceModel;
import net.bitdynamic.bitdynamicapp.view.MessageDetailActivity;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MyJPushMessageReceiver$a implements Callback {
    public final /* synthetic */ Context a;
    public final /* synthetic */ MyJPushMessageReceiver b;

    public MyJPushMessageReceiver$a(MyJPushMessageReceiver myJPushMessageReceiver, Context context) {
        this.b = myJPushMessageReceiver;
        this.a = context;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject object;
        JSONObject jSONObject;
        try {
            if (response.body() == null || (object = JSON.parseObject(response.body().string())) == null || object.getIntValue("code") != 200 || (jSONObject = object.getJSONObject("data")) == null) {
                return;
            }
            String string = jSONObject.getString("linkType");
            if ("10".equals(string)) {
                String string2 = jSONObject.getString("linkAddress");
                if (TextUtils.isEmpty(string2) || !string2.startsWith("http")) {
                    return;
                }
                g85.s(this.a, string2);
                return;
            }
            if (!"20".equals(string) && NodeServiceModel.SERVICE_XF2.equals(string)) {
                MessageInfoModel messageInfoModel = new MessageInfoModel();
                messageInfoModel.setBatchId(jSONObject.getString("batchId"));
                messageInfoModel.setCreateTime(jSONObject.getString("createTime"));
                messageInfoModel.setTitle(jSONObject.getString("title"));
                messageInfoModel.setIntro(jSONObject.getString("intro"));
                messageInfoModel.setContent(jSONObject.getString("content"));
                messageInfoModel.setStatus(jSONObject.getString("status"));
                messageInfoModel.setLinkAddress(jSONObject.getString("linkAddress"));
                messageInfoModel.setLinkType(string);
                Intent intent = new Intent(this.a, (Class<?>) MessageDetailActivity.class);
                intent.setFlags(335544320);
                intent.putExtra("message", messageInfoModel);
                this.a.startActivity(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
