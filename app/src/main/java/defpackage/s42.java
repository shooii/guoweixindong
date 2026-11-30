package defpackage;

import android.text.TextUtils;
import io.netty.handler.codec.http.HttpHeaders$Values;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class s42 {
    public String a = sp0.l;
    public String b = sp0.j;
    public String c = sp0.n;

    public static /* synthetic */ void a(String str, s42$a s42_a, String str2) {
        if (str != null) {
            s42_a.onSuccess(str);
        } else {
            s42_a.a(str2);
        }
    }

    public static /* synthetic */ void b(s42 s42Var, String str, String str2, s42$a s42_a) {
        s42Var.c(str, str2, s42_a);
    }

    public final /* synthetic */ void c(String str, String str2, s42$a s42_a) {
        String str3;
        String string = null;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.b).openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Authorization", "Bearer " + this.a);
            httpURLConnection.setRequestProperty("Content-Type", HttpHeaders$Values.APPLICATION_JSON);
            httpURLConnection.setDoOutput(true);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("model", this.c);
            JSONArray jSONArray = new JSONArray();
            if (str != null) {
                jSONArray.put(new JSONObject().put("role", "system").put("content", str));
            }
            jSONArray.put(new JSONObject().put("role", "user").put("content", str2));
            if (sp0.s == 3) {
                jSONObject.put("input", jSONArray);
            } else {
                jSONObject.put("messages", jSONArray);
            }
            jSONObject.put("stream", false);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(jSONObject.toString().getBytes());
            outputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb.append(line);
                    }
                }
                string = sb.toString();
                str3 = null;
            } else {
                str3 = "HTTP Error: " + responseCode;
            }
        } catch (Exception e) {
            str3 = "Error: " + e.getMessage();
        }
        tc.d.post(new r42(string, s42_a, str3));
    }

    public void d(int i, String str, String str2, s42$a s42_a) {
        String str3 = sp0.u;
        this.a = str3;
        this.b = sp0.t;
        this.c = sp0.v;
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) {
            return;
        }
        f(null, "请帮我用" + str + "来总结一份会议记录，突出会议目标、讨论的主要问题及解决方案、关键决策、待办事项和重要行动点。按决策事项、责任人、完成时间的结构进行梳理。会议记录如下: " + str2, s42_a);
    }

    public void e(int i, String str, String str2, s42$a s42_a) {
        String str3 = sp0.u;
        this.a = str3;
        this.b = sp0.t;
        this.c = sp0.v;
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) {
            return;
        }
        f(null, "请用" + str + "尽量简短总结生成标题，限制在20个字节以内，只给标题就行，不要带引号换行等任何标点符号。内容如下: " + str2, s42_a);
    }

    public final void f(String str, String str2, s42$a s42_a) {
        tc.a.a(new q42(this, str, str2, s42_a));
    }
}
