package defpackage;

import android.text.TextUtils;
import com.umeng.analytics.pro.bv;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class uq5$f {
    public String a;
    public String b;
    public AtomicInteger c;

    public uq5$f(String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = new AtomicInteger(i);
    }

    public static /* synthetic */ String b(uq5$f uq5_f) {
        return uq5_f.b;
    }

    public static /* synthetic */ AtomicInteger e(uq5$f uq5_f) {
        return uq5_f.c;
    }

    public static uq5$f f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new uq5$f(jSONObject.optString(bv.av), jSONObject.optString("f"), jSONObject.optInt(bv.aG));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ String g(uq5$f uq5_f) {
        return uq5_f.a;
    }

    public final int a() {
        AtomicInteger atomicInteger = this.c;
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    public final void c(String str) {
        this.b = str;
    }

    public final String d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(bv.av, this.a);
            jSONObject.put("f", this.b);
            jSONObject.put(bv.aG, this.c.get());
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
