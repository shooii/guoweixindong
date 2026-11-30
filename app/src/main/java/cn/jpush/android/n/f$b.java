package cn.jpush.android.n;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import com.amap.api.services.core.AMapException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$b {
    public int a = AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING;
    public int b = 10800;
    public int c = 900;
    public int d = 20;
    final /* synthetic */ f e;

    public f$b(f fVar) {
        this.e = fVar;
    }

    private void a(JSONObject jSONObject) {
        f.a(this.e).a = jSONObject.optInt("minInterval", f.a(this.e).a);
        f.a(this.e).b = jSONObject.optInt("nextInterval", f.a(this.e).b);
        f.a(this.e).c = jSONObject.optInt("minLBSInterval", f.a(this.e).c);
        f.a(this.e).d = jSONObject.optInt("minLBSKilo", f.a(this.e).d);
    }

    public void a(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            a(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            a(jSONObject, jSONObject2, "minInterval", f.a(this.e).a);
            a(jSONObject, jSONObject2, "nextInterval", f.a(this.e).b);
            a(jSONObject, jSONObject2, "minLBSInterval", f.a(this.e).c);
            a(jSONObject, jSONObject2, "minLBSKilo", f.a(this.e).d);
            cn.jpush.android.cache.a.e(context, jSONObject2.toString());
        } catch (Throwable unused) {
            Logger.d("GeofencePullHelper", "save limit failed");
        }
    }

    public void a(Context context) {
        String strL = cn.jpush.android.cache.a.l(context);
        if (TextUtils.isEmpty(strL)) {
            return;
        }
        Logger.d("GeofencePullHelper", "pull limit:" + strL);
        try {
            a(new JSONObject(strL));
        } catch (Throwable unused) {
        }
    }

    private void a(JSONObject jSONObject, JSONObject jSONObject2, String str, int i) throws JSONException {
        if (jSONObject.has(str)) {
            jSONObject2.put(str, i);
        }
    }
}
