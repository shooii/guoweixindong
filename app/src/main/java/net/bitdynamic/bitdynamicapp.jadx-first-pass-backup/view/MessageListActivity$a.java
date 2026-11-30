package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.g85;
import defpackage.rx2;
import defpackage.xg4;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.model.MessageInfoModel;
import net.bitdynamic.bitdynamicapp.model.NodeServiceModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MessageListActivity$a implements Callback {
    public final /* synthetic */ MessageInfoModel a;
    public final /* synthetic */ int b;
    public final /* synthetic */ MessageListActivity c;

    public MessageListActivity$a(MessageListActivity messageListActivity, MessageInfoModel messageInfoModel, int i) {
        this.c = messageListActivity;
        this.a = messageInfoModel;
        this.b = i;
    }

    public static /* synthetic */ void a(MessageListActivity$a messageListActivity.a, int i) {
        messageListActivity.a.b(i);
    }

    public final /* synthetic */ void b(int i) {
        MessageListActivity.N0(this.c).m(i);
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
            if (response.body() != null) {
                String strString = response.body().string();
                if (response.code() != 200 || (object = JSON.parseObject(strString)) == null || object.getIntValue("code") != 200 || (jSONObject = object.getJSONObject("data")) == null) {
                    return;
                }
                this.a.setStatus("20");
                this.c.runOnUiThread(new rx2(this, this.b));
                MessageListActivity messageListActivity = this.c;
                MessageListActivity.Q0(messageListActivity, MessageListActivity.P0(messageListActivity) - 1);
                if (MessageListActivity.P0(this.c) <= 0) {
                    xg4.f().F(Boolean.FALSE);
                }
                String string = jSONObject.getString("linkType");
                if ("10".equals(string)) {
                    String string2 = jSONObject.getString("linkAddress");
                    if (TextUtils.isEmpty(string2) || !string2.startsWith("http")) {
                        return;
                    }
                    g85.s(this.c, string2);
                    return;
                }
                if (NodeServiceModel.SERVICE_XF2.equals(string)) {
                    MessageInfoModel messageInfoModel = new MessageInfoModel();
                    messageInfoModel.setBatchId(jSONObject.getString("batchId"));
                    messageInfoModel.setCreateTime(jSONObject.getString("createTime"));
                    messageInfoModel.setTitle(jSONObject.getString("title"));
                    messageInfoModel.setIntro(jSONObject.getString("intro"));
                    messageInfoModel.setContent(jSONObject.getString("content"));
                    messageInfoModel.setStatus(jSONObject.getString("status"));
                    messageInfoModel.setLinkAddress(jSONObject.getString("linkAddress"));
                    messageInfoModel.setLinkType(string);
                    Intent intent = new Intent((Context) this.c, (Class<?>) MessageDetailActivity.class);
                    intent.putExtra("message", messageInfoModel);
                    this.c.startActivity(intent);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
