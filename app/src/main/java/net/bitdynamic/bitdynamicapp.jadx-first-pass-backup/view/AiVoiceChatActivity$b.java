package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import defpackage.gj2;
import defpackage.q8;
import defpackage.r8;
import defpackage.s8;
import defpackage.t8;
import java.io.IOException;
import java.nio.ByteBuffer;
import net.bitdynamic.bitdynamicapp.model.AiChatModel;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiVoiceChatActivity$b implements Callback {
    public final /* synthetic */ AiChatModel a;
    public final /* synthetic */ String b;
    public final /* synthetic */ AiVoiceChatActivity c;

    public AiVoiceChatActivity$b(AiVoiceChatActivity aiVoiceChatActivity, AiChatModel aiChatModel, String str) {
        this.c = aiVoiceChatActivity;
        this.a = aiChatModel;
        this.b = str;
    }

    public static /* synthetic */ void a(AiVoiceChatActivity$b aiVoiceChatActivity.b) {
        aiVoiceChatActivity.b.f();
    }

    public static /* synthetic */ void b(AiVoiceChatActivity$b aiVoiceChatActivity.b, StringBuilder sb, AiChatModel aiChatModel) {
        aiVoiceChatActivity.b.h(sb, aiChatModel);
    }

    public static /* synthetic */ void c(AiVoiceChatActivity$b aiVoiceChatActivity.b, String str, String str2) {
        aiVoiceChatActivity.b.g(str, str2);
    }

    public static /* synthetic */ void d(AiVoiceChatActivity$b aiVoiceChatActivity.b) {
        aiVoiceChatActivity.b.e();
    }

    private /* synthetic */ void e() {
        AiVoiceChatActivity.p1(this.c, false);
        AiVoiceChatActivity.r1(this.c);
    }

    private /* synthetic */ void f() {
        this.c.runOnUiThread(new t8(this));
    }

    public final /* synthetic */ void g(String str, String str2) {
        boolean zG1 = AiVoiceChatActivity.g1(this.c);
        AiVoiceChatActivity aiVoiceChatActivity = this.c;
        if (zG1) {
            if (AiVoiceChatActivity.m1(aiVoiceChatActivity) != null) {
                if (str.equals("zh")) {
                    str = "cn";
                }
                AiVoiceChatActivity.m1(this.c).j(str2, str);
                return;
            }
            return;
        }
        if (AiVoiceChatActivity.h1(aiVoiceChatActivity) == null || !AiVoiceChatActivity.f1(this.c)) {
            return;
        }
        ByteBuffer byteBufferQ = AiVoiceChatActivity.h1(this.c).Q(str2, gj2.h.getSpeechCode());
        if (AiVoiceChatActivity.f1(this.c)) {
            AiVoiceChatActivity.i1(this.c).c(byteBufferQ.array(), AiVoiceChatActivity.l1(this.c), new s8(this));
        }
    }

    public final /* synthetic */ void h(StringBuilder sb, AiChatModel aiChatModel) {
        AiVoiceChatActivity.c1(this.c).h(sb.toString().trim());
        aiChatModel.setAiMessage(sb.toString().trim());
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        db dbVar;
        Runnable r8Var;
        try {
            StringBuilder sb = new StringBuilder();
            try {
                try {
                    ResponseBody responseBodyBody = response.body();
                    try {
                        BufferedSource bufferedSourceSource = responseBodyBody.source();
                        while (!bufferedSourceSource.exhausted()) {
                            String utf8Line = bufferedSourceSource.readUtf8Line();
                            if (utf8Line != null && utf8Line.startsWith("data:")) {
                                String strTrim = utf8Line.substring(5).trim();
                                if (strTrim.equals("[DONE]")) {
                                    break;
                                }
                                JSONArray jSONArray = JSON.parseObject(strTrim).getJSONArray("choices");
                                if (jSONArray.size() > 0) {
                                    JSONObject jSONObject = jSONArray.getJSONObject(0).getJSONObject("delta");
                                    if (jSONObject.containsKey("content")) {
                                        String string = jSONObject.getString("content");
                                        if (TextUtils.isEmpty(string)) {
                                            continue;
                                        } else {
                                            sb.append(string);
                                            this.c.x1(this.a, sb.toString());
                                            SystemClock.sleep(5L);
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        responseBodyBody.close();
                        String strTrim2 = sb.toString().trim();
                        if (!TextUtils.isEmpty(strTrim2)) {
                            new Thread(new q8(this, this.b, strTrim2)).start();
                        }
                        AiVoiceChatActivity.k1(this.c).y(AiVoiceChatActivity.k1(this.c).k() + 1);
                        AiVoiceChatActivity.v1(this.c, this.a, sb.toString().trim());
                        dbVar = this.c;
                        r8Var = new r8(this, sb, this.a);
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
                } catch (Exception e) {
                    e.getMessage();
                    String strTrim3 = sb.toString().trim();
                    if (!TextUtils.isEmpty(strTrim3)) {
                        new Thread(new q8(this, this.b, strTrim3)).start();
                    }
                    AiVoiceChatActivity.k1(this.c).y(AiVoiceChatActivity.k1(this.c).k() + 1);
                    AiVoiceChatActivity.v1(this.c, this.a, sb.toString().trim());
                    dbVar = this.c;
                    r8Var = new r8(this, sb, this.a);
                }
                dbVar.runOnUiThread(r8Var);
            } catch (Throwable th3) {
                String strTrim4 = sb.toString().trim();
                if (!TextUtils.isEmpty(strTrim4)) {
                    new Thread(new q8(this, this.b, strTrim4)).start();
                }
                AiVoiceChatActivity.k1(this.c).y(AiVoiceChatActivity.k1(this.c).k() + 1);
                AiVoiceChatActivity.v1(this.c, this.a, sb.toString().trim());
                this.c.runOnUiThread(new r8(this, sb, this.a));
                throw th3;
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }
}
