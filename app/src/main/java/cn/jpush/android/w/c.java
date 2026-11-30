package cn.jpush.android.w;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private String a;
    private String b;
    private Map<String, String> e;
    private Object g;
    private boolean h;
    private X509TrustManager l;
    private HostnameVerifier m;
    private boolean i = true;
    private boolean j = false;
    private boolean k = false;
    private int c = -1;
    private int d = -1;
    private Map<String, String> f = new HashMap();

    public c(String str) {
        this.a = str;
    }

    public void a(String str, String str2) {
        this.f.put(str, str2);
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }

    public boolean d() {
        return this.h;
    }

    public boolean e() {
        return this.k;
    }

    public X509TrustManager f() {
        return this.l;
    }

    public HostnameVerifier g() {
        return this.m;
    }

    public byte[] h() {
        Object obj = this.g;
        if (obj != null) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((CharSequence) obj)) {
                    return ((String) this.g).getBytes();
                }
            } else if (obj instanceof byte[]) {
                return (byte[]) obj;
            }
        }
        String strA = e.a(this.e);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return strA.getBytes();
    }

    public Map<String, String> i() {
        return this.f;
    }

    public boolean j() {
        return this.i;
    }

    public boolean k() {
        return this.j;
    }

    public String l() {
        return this.b;
    }

    public void a(Object obj) {
        this.g = obj;
    }

    public void a(String str) {
        this.b = str;
    }

    public String a() {
        return this.a;
    }
}
