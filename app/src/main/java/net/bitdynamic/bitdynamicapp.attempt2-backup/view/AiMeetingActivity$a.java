package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.m5;
import defpackage.n5;
import defpackage.xg4;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.MyApplication;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingActivity$a implements Callback {
    public final /* synthetic */ AiMeetingActivity a;

    public AiMeetingActivity$a(AiMeetingActivity aiMeetingActivity) {
        this.a = aiMeetingActivity;
    }

    public static /* synthetic */ void a(AiMeetingActivity$a aiMeetingActivity$a) {
        aiMeetingActivity$a.c();
    }

    public static /* synthetic */ void b(AiMeetingActivity$a aiMeetingActivity$a) {
        aiMeetingActivity$a.d();
    }

    private /* synthetic */ void c() {
        MyApplication.e.aiMeetingDao().update(AiMeetingActivity.N0(this.a));
    }

    private /* synthetic */ void d() {
        xg4.f().A(AiMeetingActivity.N0(this.a));
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        try {
            JSONObject object = JSON.parseObject(response.body().string());
            StringBuilder sb = new StringBuilder();
            if (object.containsKey("choices")) {
                JSONArray jSONArray = object.getJSONArray("choices");
                for (int i = 0; i < jSONArray.size(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject.containsKey("message")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("message");
                        if (jSONObject2.containsKey("content")) {
                            sb.append(jSONObject2.getString("content"));
                        }
                    }
                }
            }
            AiMeetingActivity.N0(this.a).setSummary(sb.toString());
            new Thread(new m5(this)).start();
            this.a.runOnUiThread(new n5(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
    }
}
