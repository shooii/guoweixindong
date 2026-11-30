package cn.jiguang.commons.E;

import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.services.core.AMapException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k extends cn.jiguang.commons.p000a.c {
    private k() {
    }

    public static k c() {
        return k$b.a();
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        String str;
        try {
            List listC = n.a().c(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR, z);
            if (listC == null || listC.isEmpty()) {
                str = "no sdk installed apps found";
            } else {
                JSONArray jSONArrayA = a(listC);
                if (jSONArrayA != null && jSONArrayA.length() != 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(JThirdPlatFormInterface.KEY_DATA, jSONArrayA);
                    cn.jiguang.commons.w.a.a("JAppSDK", "reporting sdk data ok");
                    p.e().a(jSONObject, "app_sdk");
                    super.d("JAppSDK");
                    return;
                }
                str = "no sdk data to report";
            }
            cn.jiguang.commons.w.a.a("JAppSDK", str);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JAppSDK", "sdk err:" + e.getMessage());
        }
    }

    public /* synthetic */ k(k$a k_a) {
        this();
    }

    private JSONArray a(List list) {
        JSONObject jSONObjectF;
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cn.jiguang.commons.p001c.e eVar = (cn.jiguang.commons.p001c.e) it.next();
            if (eVar.g != 0 && (jSONObjectF = eVar.f(128)) != null) {
                jSONArray.put(jSONObjectF);
            }
        }
        return jSONArray;
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JAppSDK";
    }
}
