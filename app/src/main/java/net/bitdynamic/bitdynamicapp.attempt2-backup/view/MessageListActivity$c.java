package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.tx2;
import java.io.IOException;
import java.util.ArrayList;
import net.bitdynamic.bitdynamicapp.model.MessageHeaderModel;
import net.bitdynamic.bitdynamicapp.model.MessageInfoModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MessageListActivity$c implements Callback {
    public final /* synthetic */ MessageListActivity a;

    public MessageListActivity$c(MessageListActivity messageListActivity) {
        this.a = messageListActivity;
    }

    public static /* synthetic */ void a(MessageListActivity$c messageListActivity$c) {
        messageListActivity$c.b();
    }

    private /* synthetic */ void b() {
        MessageListActivity.N0(this.a).l();
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONObject object;
        JSONArray jSONArray;
        try {
            if (response.body() != null) {
                String strString = response.body().string();
                if (response.code() != 200 || (object = JSON.parseObject(strString)) == null || object.getIntValue("code") != 200 || object.getIntValue("total") <= 0 || (jSONArray = object.getJSONArray("rows")) == null) {
                    return;
                }
                MessageListActivity.O0(this.a).clear();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.size(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject != null) {
                        String string = jSONObject.getString("batchId");
                        if (!TextUtils.isEmpty(string)) {
                            String string2 = jSONObject.getString("createTime");
                            String strR0 = MessageListActivity.R0(this.a, string2);
                            if (!TextUtils.isEmpty(strR0) && !arrayList.contains(strR0)) {
                                arrayList.add(strR0);
                                MessageListActivity.O0(this.a).add(new MessageHeaderModel(strR0));
                            }
                            String string3 = jSONObject.getString("status");
                            if ("10".equals(string3)) {
                                MessageListActivity messageListActivity = this.a;
                                MessageListActivity.Q0(messageListActivity, MessageListActivity.P0(messageListActivity) + 1);
                            }
                            MessageInfoModel messageInfoModel = new MessageInfoModel();
                            messageInfoModel.setBatchId(string);
                            messageInfoModel.setCreateTime(string2);
                            messageInfoModel.setTitle(jSONObject.getString("title"));
                            messageInfoModel.setIntro(jSONObject.getString("intro"));
                            messageInfoModel.setContent(jSONObject.getString("content"));
                            messageInfoModel.setStatus(string3);
                            messageInfoModel.setLinkAddress(jSONObject.getString("linkAddress"));
                            messageInfoModel.setLinkType(jSONObject.getString("linkType"));
                            MessageListActivity.O0(this.a).add(messageInfoModel);
                        }
                    }
                }
                if (MessageListActivity.O0(this.a).isEmpty()) {
                    return;
                }
                MessageListActivity.N0(this.a).B(MessageListActivity.O0(this.a));
                this.a.runOnUiThread(new tx2(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
