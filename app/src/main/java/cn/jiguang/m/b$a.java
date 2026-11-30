package cn.jiguang.m;

import android.content.Context;
import cn.jiguang.internal.JConstants;
import cn.jiguang.w.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a extends cn.jiguang.au.b {
    private Context a;
    private JSONObject b;

    public b$a(Context context, JSONObject jSONObject) {
        this.a = context;
        this.b = jSONObject;
        this.h = "JWakeCmd#WakeAction";
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            long jD = cn.jiguang.h.b.d(this.a, "JWakeCmdcmd");
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = this.b;
            if (jSONObject == null && jCurrentTimeMillis - jD < JConstants.HOUR) {
                f.i("JWakeCmd", "is not cmd wake time");
                return;
            }
            b.b(this.a, jSONObject);
        } catch (Throwable th) {
            f.i("JWakeCmd", "WakeAction failed:" + th.getMessage());
        }
    }
}
