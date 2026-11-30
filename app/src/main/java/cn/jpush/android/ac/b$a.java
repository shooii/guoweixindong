package cn.jpush.android.ac;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.ad.h;
import cn.jpush.android.ad.n;
import cn.jpush.android.ad.p;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a extends h {
    private Context a;
    private String b;
    private a c;

    public b$a(Context context, String str, a aVar) {
        this.a = context;
        this.e = "JPConfig";
        this.c = aVar;
        this.b = str;
    }

    private void b() {
        Bundle bundle = JPushConstants.getBundle();
        if (!JConstants.isTestEnv() || bundle == null) {
            return;
        }
        String string = bundle.getString("test_key_config_url");
        if (TextUtils.isEmpty(string) || p.c(string) == null) {
            return;
        }
        b.c().clear();
        b.c().addAll(p.c(string));
        Logger.d("JPConfig", "test env and use the test urls " + b.c());
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        String str;
        String str2;
        try {
            if (System.currentTimeMillis() - cn.jpush.android.cache.a.s(this.a) < JConstants.DAY) {
                Logger.d("JPConfig", "it not sdk config request business time");
                return;
            }
            byte bE = e.a().e(this.a);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dev_key", this.b);
            jSONObject.put("p_name", this.a.getPackageName());
            jSONObject.put(JThirdPlatFormInterface.KEY_ROM_TYPE, (int) bE);
            String upperCase = cn.jpush.android.ad.b.d(this.b + cn.jpush.android.ad.b.d(jSONObject.toString()).toUpperCase()).toUpperCase();
            if (TextUtils.isEmpty(upperCase)) {
                str2 = "authToken is null";
            } else {
                String strEncodeToString = Base64.encodeToString((this.b + ":" + upperCase).getBytes(), 10);
                if (!TextUtils.isEmpty(strEncodeToString)) {
                    String strA = n.a(jSONObject.toString().getBytes(), b.a(), b.b());
                    b();
                    p.a(this.a, b.c());
                    for (String str3 : b.c()) {
                        cn.jpush.android.w.c cVar = new cn.jpush.android.w.c(str3);
                        cVar.a("init_config");
                        cVar.a("Content-Type", "application/json");
                        cVar.a("Accept", "application/json");
                        cVar.a("X-Http-Platform", "android");
                        cVar.a("Authorization", "Basic " + strEncodeToString);
                        cVar.a("Charset", "UTF-8");
                        cVar.a((Object) strA);
                        Logger.d("JPConfig", "url: " + str3 + ", request param: " + jSONObject.toString());
                        cn.jpush.android.w.d dVarA = cn.jpush.android.w.e.a(this.a, cVar);
                        int iB = dVarA.b();
                        Logger.d("JPConfig", "responseCode:" + iB);
                        if (200 == iB) {
                            String strA2 = dVarA.a();
                            Logger.d("JPConfig", "responseBody:" + strA2);
                            if (TextUtils.isEmpty(strA2)) {
                                continue;
                            } else {
                                try {
                                    str = new String(n.a(strA2, b.a(), b.b()));
                                } catch (Throwable th) {
                                    str = "";
                                    Logger.w("JPConfig", "decode response failed, " + th.getMessage());
                                }
                                if (this.c != null && !TextUtils.isEmpty(str)) {
                                    Logger.d("JPConfig", "request response - p2:" + str);
                                    JSONObject jSONObject2 = new JSONObject(str);
                                    if (jSONObject2.optInt(JThirdPlatFormInterface.KEY_CODE) == 2000) {
                                        cn.jpush.android.cache.a.d(this.a, System.currentTimeMillis());
                                        this.c.a(this.a, jSONObject2.optJSONObject(JThirdPlatFormInterface.KEY_DATA).toString());
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    a aVar = this.c;
                    if (aVar != null) {
                        aVar.a();
                        return;
                    }
                    return;
                }
                str2 = "authorization is null";
            }
            Logger.w("JPConfig", str2);
        } catch (Throwable th2) {
            Logger.w("JPConfig", "request JP config failed, " + th2.getMessage());
        }
    }
}
