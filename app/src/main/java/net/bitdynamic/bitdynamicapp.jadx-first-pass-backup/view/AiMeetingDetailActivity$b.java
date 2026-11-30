package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.s42.a;
import defpackage.s6;
import defpackage.sp0;
import defpackage.t6;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingDetailActivity$b implements s42.a {
    public final /* synthetic */ AiMeetingDetailActivity a;

    public AiMeetingDetailActivity$b(AiMeetingDetailActivity aiMeetingDetailActivity) {
        this.a = aiMeetingDetailActivity;
    }

    public static /* synthetic */ void b(AiMeetingDetailActivity$b aiMeetingDetailActivity.b, String str) {
        aiMeetingDetailActivity.b.d(str);
    }

    public static /* synthetic */ void c(AiMeetingDetailActivity$b aiMeetingDetailActivity.b, String str) {
        aiMeetingDetailActivity.b.e(str);
    }

    public final /* synthetic */ void d(String str) {
        AiMeetingDetailActivity.x1(this.a).setText(str);
    }

    public final /* synthetic */ void e(String str) {
        AiMeetingDetailActivity.x1(this.a).setText(str);
    }

    @Override // defpackage.s42.a
    public void onSuccess(String str) {
        try {
            try {
                JSONObject object = JSON.parseObject(str);
                if (sp0.s == 3) {
                    if (object != null && object.containsKey("output")) {
                        JSONArray jSONArray = object.getJSONArray("output");
                        for (int i = 0; i < jSONArray.size(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string = jSONObject.getString("type");
                            if (!TextUtils.isEmpty(string) && "message".equals(string)) {
                                JSONArray jSONArray2 = jSONObject.getJSONArray("content");
                                for (int i2 = 0; i2 < jSONArray2.size(); i2++) {
                                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                                    String string2 = jSONObject2.getString("type");
                                    if (!TextUtils.isEmpty(string2) && "output_text".equals(string2)) {
                                        String string3 = jSONObject2.getString("text");
                                        if (AiMeetingDetailActivity.l1(this.a) != null) {
                                            AiMeetingDetailActivity.l1(this.a).setTitle(string3);
                                            this.a.runOnUiThread(new s6(this, string3));
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (object.containsKey("choices")) {
                    JSONArray jSONArray3 = object.getJSONArray("choices");
                    for (int i3 = 0; i3 < jSONArray3.size(); i3++) {
                        JSONObject jSONObject3 = jSONArray3.getJSONObject(i3);
                        if (jSONObject3.containsKey("message")) {
                            JSONObject jSONObject4 = jSONObject3.getJSONObject("message");
                            if (jSONObject4.containsKey("content")) {
                                String string4 = jSONObject4.getString("content");
                                if (AiMeetingDetailActivity.l1(this.a) != null) {
                                    AiMeetingDetailActivity.l1(this.a).setTitle(string4);
                                    this.a.runOnUiThread(new t6(this, string4));
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                e.getMessage();
            }
            AiMeetingDetailActivity.s1(this.a).y(AiMeetingDetailActivity.s1(this.a).k() + 1);
        } catch (Throwable th) {
            AiMeetingDetailActivity.s1(this.a).y(AiMeetingDetailActivity.s1(this.a).k() + 1);
            throw th;
        }
    }

    @Override // defpackage.s42.a
    public void a(String str) {
    }
}
