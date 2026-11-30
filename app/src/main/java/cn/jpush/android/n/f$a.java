package cn.jpush.android.n;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$a {
    public long a;
    public double b;
    public double c;
    final /* synthetic */ f d;

    public f$a(f fVar) {
        this.d = fVar;
    }

    public void a(JSONObject jSONObject) {
        f.d(this.d).b = jSONObject.optDouble("lat", 200.0d);
        f.d(this.d).c = jSONObject.optDouble("lng", 200.0d);
        f.d(this.d).a = jSONObject.optLong(DeepLinkPresetEvent.UMEventParamTime, 0L);
    }

    public void a(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Logger.d("GeofencePullHelper", "saveGeofenceLastPullState:" + jSONObject.toString());
        a(jSONObject);
        cn.jpush.android.cache.a.f(f.e(this.d), jSONObject.toString());
    }

    public void a(Context context) {
        String strM = cn.jpush.android.cache.a.m(context);
        if (TextUtils.isEmpty(strM)) {
            return;
        }
        Logger.d("GeofencePullHelper", "last pull state:" + strM);
        try {
            a(new JSONObject(strM));
        } catch (JSONException unused) {
        }
    }
}
