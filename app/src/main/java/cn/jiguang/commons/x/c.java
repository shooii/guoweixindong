package cn.jiguang.commons.x;

import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private String a;
    private String c;
    private byte[] g;
    private Object i;
    private X509TrustManager j;
    private HostnameVerifier k;
    private boolean h = true;
    private int d = -1;
    private int e = -1;
    private Map f = new HashMap();

    public c(String str) {
        this.a = str;
    }

    public void a(String str) {
        byte[] bytes;
        if (str == null) {
            bytes = null;
        } else {
            try {
                this.g = str.getBytes("UTF-8");
                return;
            } catch (Exception unused) {
                bytes = str.getBytes();
            }
        }
        this.g = bytes;
    }

    public void c(int i) {
        if (i >= 0) {
            this.e = i;
        } else {
            xm5.a("timeout can not be negative");
        }
    }

    public String d() {
        return this.c;
    }

    public Object e() {
        return this.i;
    }

    public int f() {
        return this.e;
    }

    public byte[] g() {
        return this.g;
    }

    public Map h() {
        return this.f;
    }

    public X509TrustManager i() {
        return this.j;
    }

    public String j() {
        return this.a;
    }

    public boolean k() {
        return this.h;
    }

    public HostnameVerifier c() {
        return this.k;
    }

    public void c(String str) {
        this.c = str;
    }

    public void a(int i) {
        if (i >= 0) {
            this.d = i;
        } else {
            xm5.a("timeout can not be negative");
        }
    }

    public void a(Object obj) {
        this.i = obj;
    }

    public int a() {
        return this.d;
    }

    public void a(String str, String str2) {
        this.f.put(str, str2);
    }

    public void a(Map map) {
        if (map != null) {
            this.f.putAll(map);
        }
    }

    public void a(boolean z) {
        this.h = z;
    }

    public void a(byte[] bArr) {
        this.g = bArr;
    }
}
