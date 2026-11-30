package com.amap.api.col.s;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bs$e {
    private String a;
    private String b;
    private AtomicInteger c;

    public bs$e(String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = new AtomicInteger(i);
    }

    public static /* synthetic */ String c(bs$e bs_e) {
        return bs_e.a;
    }

    public final int a() {
        AtomicInteger atomicInteger = this.c;
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    public final String b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("a", this.a);
            jSONObject.put("f", this.b);
            jSONObject.put("h", this.c.get());
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public final void a(String str) {
        this.b = str;
    }

    public static /* synthetic */ String a(bs$e bs_e) {
        return bs_e.b;
    }

    public static /* synthetic */ AtomicInteger b(bs$e bs_e) {
        return bs_e.c;
    }

    public static bs$e b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new bs$e(jSONObject.optString("a"), jSONObject.optString("f"), jSONObject.optInt("h"));
        } catch (Throwable unused) {
            return null;
        }
    }
}
