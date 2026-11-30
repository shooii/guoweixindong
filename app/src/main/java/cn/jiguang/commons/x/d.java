package cn.jiguang.commons.x;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    private String a;
    private String c;
    private byte[] d;
    private int f = -1;
    private Map e = new HashMap();

    public d(String str) {
        this.a = str;
    }

    public void a(String str, String str2) {
        Map map = this.e;
        if (map != null) {
            map.put(str, str2);
        }
    }

    public byte[] c() {
        return this.d;
    }

    public int d() {
        return this.f;
    }

    public Map e() {
        return this.e;
    }

    public String toString() {
        return "HttpResponse{responseBody='" + this.c + "', responseCode=" + this.f + '}';
    }

    public void a(int i) {
        this.f = i;
    }

    public void a(String str) {
        this.c = str;
    }

    public String a() {
        return this.c;
    }

    public void a(byte[] bArr) {
        this.d = bArr;
    }

    public d() {
    }
}
