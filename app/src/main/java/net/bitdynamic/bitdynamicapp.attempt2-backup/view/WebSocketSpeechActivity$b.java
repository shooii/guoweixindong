package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.util.Objects;
import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketSpeechActivity$b implements Callback {
    public final /* synthetic */ FaceDialogueModel a;
    public final /* synthetic */ WebSocketSpeechActivity b;

    public WebSocketSpeechActivity$b(WebSocketSpeechActivity webSocketSpeechActivity, FaceDialogueModel faceDialogueModel) {
        this.b = webSocketSpeechActivity;
        this.a = faceDialogueModel;
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        if (response.code() == 200) {
            try {
                JSONObject object = JSON.parseObject(response.body().string());
                Objects.toString(object);
                if (object == null || object.getIntValue("code") != 200) {
                    return;
                }
                String string = object.getString("data");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                this.a.setTranslateText(string);
                WebSocketSpeechActivity.S0(this.b);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
    }
}
