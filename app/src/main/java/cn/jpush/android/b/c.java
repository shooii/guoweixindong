package cn.jpush.android.b;

import android.content.Context;
import android.location.Location;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.n.e;
import com.amap.api.services.geocoder.GeocodeSearch;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c {
    protected Context a;

    public c(Context context) {
        this.a = context.getApplicationContext();
        e.a().a(new c$1(this));
    }

    private void a(Context context, b bVar, Location location) {
        try {
            Logger.d("GeofenceAction", "geofence report id=" + bVar.a);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("geofence_id", bVar.a);
            if (location != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("lat", location.getLatitude() + "");
                jSONObject2.put("lng", location.getLongitude() + "");
                jSONObject.put(GeocodeSearch.GPS, jSONObject2);
            }
            if (JCoreManager.onEvent(null, null, 26, null, null, jSONObject, "geo_fence") instanceof JSONObject) {
                JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 15, null, null, jSONObject, new c$2(this));
            }
        } catch (Throwable th) {
            Logger.w("GeofenceAction", "report geofence error:" + th);
        }
    }

    public abstract void a(b bVar);

    public abstract void a(b bVar, b bVar2);

    public abstract void b(b bVar);

    public void b() {
    }

    public void a(long j) {
    }

    public void a() {
    }

    public void a(b bVar, Location location) {
        if (bVar != null) {
            try {
                if (bVar.i == 2) {
                    a(this.a, bVar, location);
                    return;
                }
                cn.jpush.android.d.d dVar = bVar.t;
                if (dVar != null) {
                    cn.jpush.android.d.b.a(this.a, dVar);
                } else {
                    Logger.w("GeofenceAction", "there is no push entity, won't show notification");
                }
            } catch (Throwable th) {
                Logger.ww("GeofenceAction", "process geofence error:" + th);
            }
        }
    }
}
