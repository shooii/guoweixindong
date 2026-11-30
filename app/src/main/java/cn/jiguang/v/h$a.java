package cn.jiguang.v;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.av.v;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$a extends cn.jiguang.au.b {
    private Context a;

    public h$a(Context context) {
        this.a = context;
        this.h = "JBannedConfig";
    }

    private int a(Context context) {
        String str;
        try {
            String strA = a.a(context);
            if (TextUtils.isEmpty(strA)) {
                cn.jiguang.w.f.i("JSDKBannedHelper", "request bannedConfig failed because can't get appKey");
                return -1;
            }
            long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.M())).longValue();
            v.a(context, h.d());
            for (String str2 : h.d()) {
                String string = UUID.randomUUID().toString();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appkey", strA);
                jSONObject.put("uid", jLongValue);
                jSONObject.put("stoken", string);
                jSONObject.put("ver", 2);
                jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
                cn.jiguang.w.f.c("JSDKBannedHelper", "request url: " + str2 + ", param json:" + jSONObject.toString());
                if (TextUtils.isEmpty(str2)) {
                    cn.jiguang.w.f.i("JSDKBannedHelper", "can't get url, give up upload");
                    return -1;
                }
                Context context2 = context;
                cn.jiguang.y.h hVarA = cn.jiguang.y.c.a(str2, jSONObject.toString(), context2, false, 3, 3);
                int iA = hVarA.a();
                String strB = hVarA.b();
                cn.jiguang.w.f.c("JSDKBannedHelper", "code: " + iA + ", responseBody:" + strB);
                int iA2 = hVarA.a();
                if (iA2 == -3) {
                    return -2;
                }
                if (iA2 != 3006) {
                    if (iA2 == -1) {
                        str = "upload" + jSONObject.toString() + " error:" + hVarA.b();
                    } else {
                        if (iA2 == 0) {
                            if (TextUtils.isEmpty(strB)) {
                                return 0;
                            }
                            String strOptString = new JSONObject(strB).optString("stoken");
                            if (string.equals(strOptString)) {
                                h.a(context2, new JSONObject(strB));
                                return 0;
                            }
                            cn.jiguang.w.f.i("JSDKBannedHelper", "banned config uuid not match, reqUuid: " + string + ", resUuid: " + strOptString);
                            return 0;
                        }
                        str = "upload" + jSONObject.toString() + " failed";
                    }
                    cn.jiguang.w.f.c("JSDKBannedHelper", str);
                } else {
                    h.a((Boolean) null);
                }
                context = context2;
            }
            return -1;
        } catch (Throwable unused) {
        }
    }

    @Override // cn.jiguang.au.b
    public void a() {
        cn.jiguang.w.f.c("JSDKBannedHelper", "start request sdk banned config");
        int iA = a(this.a);
        if (iA != 0) {
            cn.jiguang.w.f.i("JSDKBannedHelper", "request banned config failed, code: " + iA);
        }
    }
}
