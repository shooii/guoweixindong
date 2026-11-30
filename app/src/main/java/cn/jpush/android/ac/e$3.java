package cn.jpush.android.ac;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$3 implements a {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ e c;

    public e$3(e eVar, String str, String str2) {
        this.c = eVar;
        this.a = str;
        this.b = str2;
    }

    @Override // cn.jpush.android.ac.a
    public void a(Context context, String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "plugin response config is empty";
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("j_key");
                String strOptString2 = jSONObject.optString("m_key");
                String strOptString3 = jSONObject.optString("m_id");
                String strOptString4 = jSONObject.optString("m_scrt");
                cn.jpush.android.cache.a.b(context, this.a, strOptString);
                cn.jpush.android.cache.a.c(context, this.a, strOptString2);
                cn.jpush.android.cache.a.d(context, this.a, strOptString3);
                cn.jpush.android.cache.a.e(context, this.a, strOptString4);
                if (TextUtils.isEmpty(this.b)) {
                    Logger.d("ThirdPushManager", "start register sdk, use appKey: " + strOptString);
                    cn.jpush.android.cache.a.f(context, 2);
                    e.a(this.c, context, strOptString, strOptString2, strOptString3, strOptString4);
                    return;
                }
                if (TextUtils.equals(strOptString, this.b)) {
                    return;
                }
                Logger.ww("ThirdPushManager", "push appKey change, old: " + this.b + ", new: " + strOptString);
                return;
            } catch (Throwable th) {
                str2 = "parsing plugin config failed, " + th.getMessage();
            }
        }
        Logger.w("ThirdPushManager", str2);
    }

    @Override // cn.jpush.android.ac.a
    public void a() {
        Logger.w("ThirdPushManager", "plugin config request failed");
    }
}
