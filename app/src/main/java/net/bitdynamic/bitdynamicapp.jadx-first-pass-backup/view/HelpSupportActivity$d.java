package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.g85;
import defpackage.o02;
import defpackage.p02;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.model.MessageHeaderModel;
import net.bitdynamic.bitdynamicapp.model.MessageItem;
import net.bitdynamic.bitdynamicapp.model.MessageModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HelpSupportActivity$d implements Callback {
    public final /* synthetic */ String a;
    public final /* synthetic */ HelpSupportActivity b;

    public HelpSupportActivity$d(HelpSupportActivity helpSupportActivity, String str) {
        this.b = helpSupportActivity;
        this.a = str;
    }

    public static /* synthetic */ void a(HelpSupportActivity$d helpSupportActivity.d) {
        helpSupportActivity.d.c();
    }

    public static /* synthetic */ void b(HelpSupportActivity$d helpSupportActivity.d, String str) {
        helpSupportActivity.d.d(str);
    }

    private /* synthetic */ void c() {
        HelpSupportActivity.Y0(this.b).o1(0);
    }

    public final /* synthetic */ void d(String str) {
        HelpSupportActivity.W0(this.b).l();
        if ("0".equals(str)) {
            HelpSupportActivity.Y0(this.b).post(new p02(this));
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        JSONArray jSONArray;
        String localDate;
        try {
            JSONObject object = JSON.parseObject(response.body().string());
            if (object == null || object.getIntValue("code") != 200 || (jSONArray = object.getJSONArray("rows")) == null) {
                return;
            }
            String str = null;
            if (HelpSupportActivity.X0(this.b).isEmpty()) {
                localDate = null;
            } else {
                MessageItem messageItem = (MessageItem) HelpSupportActivity.X0(this.b).get(HelpSupportActivity.X0(this.b).size() - 1);
                if (messageItem instanceof MessageHeaderModel) {
                    localDate = ((MessageHeaderModel) messageItem).getLocalDate();
                } else {
                    localDate = null;
                }
            }
            int i = 0;
            while (i < jSONArray.size()) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString("id");
                String string2 = jSONObject.getString("createTime");
                String string3 = jSONObject.getString("messageType");
                String string4 = jSONObject.getString("fileUrl");
                String string5 = jSONObject.getString("contentOriginal");
                String strT = g85.t(string2);
                if (str != null && !str.equals(strT)) {
                    HelpSupportActivity.X0(this.b).add(new MessageHeaderModel(str));
                }
                if (string4 != null) {
                    MessageModel messageModel = new MessageModel(string, string3, null, string4, strT);
                    boolean zIsEmpty = TextUtils.isEmpty(localDate);
                    HelpSupportActivity helpSupportActivity = this.b;
                    if (zIsEmpty) {
                        HelpSupportActivity.X0(helpSupportActivity).add(messageModel);
                    } else {
                        HelpSupportActivity.X0(helpSupportActivity).add(HelpSupportActivity.X0(this.b).size() - 1, messageModel);
                    }
                }
                if (string5 != null) {
                    MessageModel messageModel2 = new MessageModel(string, string3, string5, null, strT);
                    boolean zIsEmpty2 = TextUtils.isEmpty(localDate);
                    HelpSupportActivity helpSupportActivity2 = this.b;
                    if (zIsEmpty2) {
                        HelpSupportActivity.X0(helpSupportActivity2).add(messageModel2);
                    } else {
                        HelpSupportActivity.X0(helpSupportActivity2).add(HelpSupportActivity.X0(this.b).size() - 1, messageModel2);
                    }
                }
                i++;
                str = strT;
            }
            if (HelpSupportActivity.W0(this.b) == null || HelpSupportActivity.X0(this.b).isEmpty()) {
                return;
            }
            if (!str.equals(localDate)) {
                HelpSupportActivity.X0(this.b).add(new MessageHeaderModel(str));
            }
            HelpSupportActivity.W0(this.b).B(HelpSupportActivity.X0(this.b));
            this.b.runOnUiThread(new o02(this, this.a));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
