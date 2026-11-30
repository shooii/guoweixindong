package cn.jiguang.y;

import android.content.Context;
import android.util.Base64;
import cn.jiguang.aj.i;
import cn.jiguang.av.v;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private Context a;
    private byte[] b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private g$a h;

    public b(Context context, g$a g_a) {
        this.a = context;
        this.h = g_a;
        this.b = g_a.b();
    }

    public void a() {
        String str;
        String strC;
        try {
            cn.jiguang.w.f.c("AuthenticationHeaders", "buildHeaders authentication headers...");
            int iD = this.h.d().d();
            Integer numValueOf = Integer.valueOf(iD);
            cn.jiguang.w.f.c("AuthenticationHeaders", "keyType: " + numValueOf);
            g$a g_a = this.h;
            if (1 == iD) {
                strC = g_a.d().c();
                this.c = "5.2";
            } else {
                String strEncodeToString = Base64.encodeToString(g_a.d().a(), 2);
                if (3 == iD) {
                    str = "5.0";
                } else {
                    if (2 == iD) {
                        str = "5.1";
                    } else {
                        cn.jiguang.w.f.m("AuthenticationHeaders", "unknown keyType = " + numValueOf);
                    }
                    strC = strEncodeToString;
                }
                this.c = str;
                strC = strEncodeToString;
            }
            cn.jiguang.w.f.c("AuthenticationHeaders", "aesSecret: " + strC);
            cn.jiguang.w.f.c("AuthenticationHeaders", "Version set: " + this.c);
            this.d = "Basic " + Base64.encodeToString((cn.jiguang.d.a.e(this.a) + ":" + strC).getBytes(), 2);
            cn.jiguang.w.f.c("AuthenticationHeaders", "Authorization header: " + this.d);
            this.e = Base64.encodeToString((cn.jiguang.d.a.f(this.a) + ":" + cn.jiguang.a.a.c + "_jcore_android:" + this.h.c()).getBytes(), 2);
            this.g = String.valueOf(System.currentTimeMillis());
            String strD = v.d(cn.jiguang.d.a.j(this.a));
            StringBuilder sb = new StringBuilder();
            sb.append(strD);
            sb.append(this.g);
            this.f = i.a(v.d(sb.toString()), this.d + this.e + this.g + this.c + v.d(this.b));
            StringBuilder sb2 = new StringBuilder("");
            sb2.append(this);
            cn.jiguang.w.f.c("AuthenticationHeaders", sb2.toString());
        } catch (Throwable th) {
            cn.jiguang.w.f.d("AuthenticationHeaders", "Exception in init: " + th.getMessage(), th);
        }
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }

    public String e() {
        return this.g;
    }

    public String f() {
        return this.c;
    }

    public String toString() {
        return "AuthenticationHeaders{version='" + this.c + "', body='" + Arrays.toString(this.b) + "', authorization='" + this.d + "', token='" + this.e + "', sign='" + this.f + "', timestamp='" + this.g + "'}";
    }
}
