package cn.jiguang.v;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.av.v;
import cn.jiguang.internal.ActionManager;
import cn.jpush.android.api.JThirdPlatFormInterface;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i$a extends cn.jiguang.au.b {
    private Context a;

    public i$a(Context context) {
        this.a = context;
        this.h = "JLimitConfig";
    }

    private int a(Context context) {
        String str;
        try {
            String strA = a.a(context);
            if (TextUtils.isEmpty(strA)) {
                cn.jiguang.w.f.i("JSDKDeveloperIdLimitHelper", "request bannedConfig failed because can't get appKey");
                return -1;
            }
            v.a(context, i.d());
            for (String str2 : i.d()) {
                JSONObject jSONObject = new JSONObject();
                ActionManager.getInstance();
                if (!ActionManager.wrapSdkTypeVersionInfo(jSONObject)) {
                    cn.jiguang.w.f.i("JSDKDeveloperIdLimitHelper", "request bannedConfig wrapSdkTypeVersionInfo is false");
                    return -1;
                }
                if (jSONObject.length() > 0) {
                    jSONObject.put("appkey", strA);
                    jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "android");
                }
                cn.jiguang.w.f.c("JSDKDeveloperIdLimitHelper", "request url: " + str2 + ", param json:" + jSONObject.toString());
                if (TextUtils.isEmpty(str2)) {
                    cn.jiguang.w.f.i("JSDKDeveloperIdLimitHelper", "can't get url, give up upload");
                    return -1;
                }
                Context context2 = context;
                cn.jiguang.y.h hVarA = cn.jiguang.y.c.a(str2, jSONObject.toString(), context2, false, 3, 3);
                int iA = hVarA.a();
                String strB = hVarA.b();
                cn.jiguang.w.f.c("JSDKDeveloperIdLimitHelper", "code: " + iA + ", responseBody:" + strB);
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
                            i.a(context2, new JSONObject(strB));
                            return 0;
                        }
                        str = "upload" + jSONObject.toString() + " failed";
                    }
                    cn.jiguang.w.f.c("JSDKDeveloperIdLimitHelper", str);
                } else {
                    i.a((Boolean) null);
                }
                context = context2;
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // cn.jiguang.au.b
    public void a() {
        cn.jiguang.w.f.c("JSDKDeveloperIdLimitHelper", "start request sdk limit config");
        int iA = a(this.a);
        if (iA != 0) {
            cn.jiguang.w.f.i("JSDKDeveloperIdLimitHelper", "request limit config failed, code: " + iA);
        }
    }
}
