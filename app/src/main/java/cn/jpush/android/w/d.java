package cn.jpush.android.w;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    private String a;
    private String b;
    private Map<String, Object> c;
    private int d;
    private boolean e;
    private boolean f;
    private int g;
    private int h;

    public d(String str) {
        this.g = -1;
        this.h = -1;
        this.a = str;
        this.d = 0;
        this.e = false;
        this.f = false;
        this.c = new HashMap();
    }

    public void a(String str, String str2) {
        Map<String, Object> map = this.c;
        if (map != null) {
            map.put(str, str2);
        }
    }

    public int b() {
        return this.g;
    }

    public String toString() {
        return "HttpResponse{responseBody='" + this.b + "', responseCode=" + this.g + '}';
    }

    public void b(int i) {
        this.h = i;
    }

    public void a(int i) {
        this.g = i;
    }

    public void a(String str) {
        this.b = str;
    }

    public String a() {
        return this.b;
    }

    public d() {
        this.g = -1;
        this.h = -1;
        this.c = new HashMap();
    }
}
