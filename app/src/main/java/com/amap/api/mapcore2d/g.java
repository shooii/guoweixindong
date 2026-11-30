package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.amap.api.maps2d.MapsInitializer;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g extends Thread {
    private Context a;
    private y b;

    public g(Context context, y yVar) {
        this.a = context;
        this.b = yVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        cr$a$d cr_a_d;
        try {
            if (MapsInitializer.getNetworkEnable()) {
                cw.a().a(this.a);
                da daVarA = cm.a();
                cr$a cr_aA = cr.a(this.a, daVarA, "002;11K;001;145", null);
                if (cr.a != 1) {
                    Message messageObtainMessage = this.b.getMainHandler().obtainMessage();
                    messageObtainMessage.what = 2;
                    String str = cr_aA.a;
                    if (str != null) {
                        messageObtainMessage.obj = str;
                    }
                    this.b.getMainHandler().sendMessage(messageObtainMessage);
                }
                if (cr_aA != null) {
                    if (cr_aA.x != null) {
                        cm.a().a(cr_aA.x.a);
                    }
                    if (!db.b(this.a) && cr_aA.A != null) {
                        Context context = this.a;
                        cr$a$c cr_a_c = cr_aA.A;
                        new cz(context, "2dmap", cr_a_c.a, cr_a_c.b).a();
                    }
                    JSONObject jSONObject = cr_aA.t;
                    if (jSONObject != null) {
                        int i = q.q;
                        if (jSONObject.has("t")) {
                            i = jSONObject.getInt("t");
                        }
                        bg.a().b("period_day", i);
                        if (jSONObject.has("able")) {
                            boolean zA = cr.a(jSONObject.getString("able"), false);
                            bg.a();
                            bg.b("UpdateDataActiveEnable", zA);
                            MapsInitializer.setUpdateDataActiveEnable(zA);
                        }
                        if (jSONObject.has("oi")) {
                            q.a(cr.a(jSONObject.getString("oi"), false));
                        }
                    }
                }
                if (cr_aA != null && (cr_a_d = cr_aA.y) != null) {
                    if (cr_a_d != null) {
                        String str2 = cr_a_d.b;
                        String str3 = cr_a_d.a;
                        String str4 = cr_a_d.c;
                        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                            new dz(this.a, null, cm.a()).a();
                        } else {
                            new dz(this.a, new ea(str3, str2, str4, cr_aA.a()), cm.a()).a();
                        }
                    } else {
                        new dz(this.a, null, cm.a()).a();
                    }
                }
                q.p = daVarA;
                Cdo.a(this.a, daVarA);
                interrupt();
            }
        } catch (Throwable th) {
            interrupt();
            Cdo.c(th, "AMapDelegateImpGLSurfaceView", "mVerfy");
            th.printStackTrace();
        }
    }
}
