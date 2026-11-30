package cn.jpush.android.x;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$a {
    private long a;
    private boolean b;
    private cn.jpush.android.d.d c;
    private int d;
    private boolean e;

    public e$a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getLong("operationTime");
            this.b = jSONObject.optBoolean("showOrDismiss");
            String strOptString = jSONObject.optString("pushEntity");
            if (!TextUtils.isEmpty(strOptString)) {
                this.c = cn.jpush.android.d.d.b(strOptString);
            }
            this.d = jSONObject.optInt("notifyId");
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ boolean b(e$a e_a) {
        return e_a.e;
    }

    public static /* synthetic */ cn.jpush.android.d.d c(e$a e_a) {
        return e_a.c;
    }

    public static /* synthetic */ boolean d(e$a e_a) {
        return e_a.b;
    }

    public static /* synthetic */ int e(e$a e_a) {
        return e_a.d;
    }

    public JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("operationTime", this.a);
            jSONObject.put("showOrDismiss", this.b);
            if (!this.b) {
                jSONObject.put("notifyId", this.d);
                return jSONObject;
            }
            cn.jpush.android.d.d dVar = this.c;
            jSONObject.put("pushEntity", dVar != null ? dVar.c() : null);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String toString() {
        return "Item{operationTime=" + this.a + ", showOrDismiss=" + this.b + ", pushEntity=" + this.c + ", notifyId=" + this.d + ", isDelayByInapp=" + this.e + '}';
    }

    public e$a(long j, cn.jpush.android.d.d dVar, boolean z) {
        this.a = j;
        this.b = true;
        this.c = dVar;
        this.e = z;
    }

    public e$a(long j, int i) {
        this.a = j;
        this.b = false;
        this.d = i;
    }

    public static /* synthetic */ long a(e$a e_a) {
        return e_a.a;
    }
}
