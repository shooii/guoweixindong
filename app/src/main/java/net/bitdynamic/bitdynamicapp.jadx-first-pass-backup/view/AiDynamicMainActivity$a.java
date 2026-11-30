package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.f5;
import defpackage.g5;
import defpackage.r05;
import java.io.IOException;
import net.bitdynamic.bitdynamicapp.model.AiChatModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiDynamicMainActivity$a implements Callback {
    public final /* synthetic */ AiChatModel a;
    public final /* synthetic */ AiDynamicMainActivity b;

    public AiDynamicMainActivity$a(AiDynamicMainActivity aiDynamicMainActivity, AiChatModel aiChatModel) {
        this.b = aiDynamicMainActivity;
        this.a = aiChatModel;
    }

    public static /* synthetic */ void a(AiDynamicMainActivity$a aiDynamicMainActivity.a, StringBuilder sb) {
        aiDynamicMainActivity.a.d(sb);
    }

    public static /* synthetic */ void b(AiDynamicMainActivity$a aiDynamicMainActivity.a, JSONObject jSONObject) {
        aiDynamicMainActivity.a.c(jSONObject);
    }

    public final /* synthetic */ void c(JSONObject jSONObject) {
        r05.c(this.b, jSONObject.getString("message"));
    }

    public final /* synthetic */ void d(StringBuilder sb) {
        AiDynamicMainActivity.h1(this.b).h(sb.toString().trim());
        this.b.getWindow().clearFlags(128);
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        db dbVar;
        Runnable g5Var;
        try {
            StringBuilder sb = new StringBuilder();
            response.code();
            try {
                try {
                    ResponseBody responseBodyBody = response.body();
                    try {
                        if (response.code() == 402) {
                            JSONObject jSONObject = JSON.parseObject(response.body().string()).getJSONObject("error");
                            if (jSONObject != null) {
                                this.b.runOnUiThread(new f5(this, jSONObject));
                            }
                            if (responseBodyBody != null) {
                                responseBodyBody.close();
                            }
                            AiDynamicMainActivity.i1(this.b).y(AiDynamicMainActivity.i1(this.b).k() + 1);
                            AiDynamicMainActivity.l1(this.b, this.a, sb.toString().trim());
                            this.b.runOnUiThread(new g5(this, sb));
                            return;
                        }
                        BufferedSource bufferedSourceSource = responseBodyBody.source();
                        while (!bufferedSourceSource.exhausted()) {
                            String utf8Line = bufferedSourceSource.readUtf8Line();
                            if (utf8Line != null && utf8Line.startsWith("data:")) {
                                String strTrim = utf8Line.substring(5).trim();
                                if (strTrim.equals("[DONE]")) {
                                    break;
                                }
                                JSONArray jSONArray = JSON.parseObject(strTrim).getJSONArray("choices");
                                if (!jSONArray.isEmpty()) {
                                    JSONObject jSONObject2 = jSONArray.getJSONObject(0).getJSONObject("delta");
                                    if (jSONObject2.containsKey("content")) {
                                        String string = jSONObject2.getString("content");
                                        if (!TextUtils.isEmpty(string)) {
                                            sb.append(string);
                                            this.b.n1(this.a, sb.toString());
                                            SystemClock.sleep(5L);
                                        }
                                    }
                                }
                            }
                        }
                        responseBodyBody.close();
                        AiDynamicMainActivity.i1(this.b).y(AiDynamicMainActivity.i1(this.b).k() + 1);
                        AiDynamicMainActivity.l1(this.b, this.a, sb.toString().trim());
                        dbVar = this.b;
                        g5Var = new g5(this, sb);
                        dbVar.runOnUiThread(g5Var);
                    } catch (Throwable th) {
                        if (responseBodyBody != null) {
                            try {
                                responseBodyBody.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    AiDynamicMainActivity.i1(this.b).y(AiDynamicMainActivity.i1(this.b).k() + 1);
                    AiDynamicMainActivity.l1(this.b, this.a, sb.toString().trim());
                    this.b.runOnUiThread(new g5(this, sb));
                    throw th3;
                }
            } catch (Exception e) {
                e.getMessage();
                AiDynamicMainActivity.i1(this.b).y(AiDynamicMainActivity.i1(this.b).k() + 1);
                AiDynamicMainActivity.l1(this.b, this.a, sb.toString().trim());
                dbVar = this.b;
                g5Var = new g5(this, sb);
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }
}
