package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.sx2;
import defpackage.xg4;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.model.MessageInfoModel;
import net.bitdynamic.bitdynamicapp.model.MessageItem;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MessageListActivity$b implements Callback {
    public final /* synthetic */ MessageListActivity a;

    public MessageListActivity$b(MessageListActivity messageListActivity) {
        this.a = messageListActivity;
    }

    public static /* synthetic */ void a(MessageListActivity$b messageListActivity$b) {
        messageListActivity$b.b();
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
        try {
            if (response.body() != null) {
                String strString = response.body().string();
                if (response.code() == 200) {
                    xg4.f().F(Boolean.FALSE);
                    JSONObject object = JSON.parseObject(strString);
                    if (object == null || object.getIntValue("code") != 200) {
                        return;
                    }
                    for (MessageItem messageItem : MessageListActivity.O0(this.a)) {
                        if (messageItem instanceof MessageInfoModel) {
                            ((MessageInfoModel) messageItem).setStatus("20");
                        }
                    }
                    this.a.runOnUiThread(new sx2(this));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
