package cn.jiguang.commons.H;

import android.text.TextUtils;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.L.k;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.services.core.AMapException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e extends cn.jiguang.commons.p000a.c {
    private e() {
    }

    public static e c() {
        return e$b.a();
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        String str;
        try {
            JSONObject jSONObject = new JSONObject();
            String strD = n.a().d(AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR, z);
            String strD2 = n.a().d(AMapException.CODE_AMAP_CLIENT_INVALID_PARAMETER, z);
            if (TextUtils.isEmpty(strD) && TextUtils.isEmpty(strD2)) {
                str = "no device ids to report";
            } else {
                if (!TextUtils.isEmpty(strD)) {
                    jSONObject.put("joad", strD);
                }
                if (!TextUtils.isEmpty(strD2)) {
                    jSONObject.put("jgad", strD2);
                }
                String strD3 = k.d(jSONObject.toString());
                if (!TextUtils.equals(strD3, ac.a().a("JDeviceIds-session", ""))) {
                    ac.a().c("JDeviceIds-session", strD3);
                    String strE = ad.e(jSONObject.toString());
                    if (TextUtils.isEmpty(strE)) {
                        cn.jiguang.commons.w.a.f("JDeviceIds", "encrypt device ids failed, skip report");
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(JThirdPlatFormInterface.KEY_DATA, strE);
                    cn.jiguang.commons.w.a.a("JDeviceIds", "device ids changed, report success");
                    p.e().a(jSONObject2, "sdk_joa");
                    if (!TextUtils.isEmpty(strD)) {
                        cn.jiguang.commons.w.a.e("JDevice", "dev_rpt_state|1900_v1=ok");
                    }
                    super.d("JDeviceIds");
                    return;
                }
                str = "device ids unchanged, skip report";
            }
            cn.jiguang.commons.w.a.a("JDeviceIds", str);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JDeviceIds", "ids err:" + th.getMessage());
        }
    }

    public /* synthetic */ e(e$a e_a) {
        this();
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JDeviceIds";
    }
}
