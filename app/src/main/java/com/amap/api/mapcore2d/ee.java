package com.amap.api.mapcore2d;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@du(a = "file")
public class ee {

    @dv(a = "fname", b = 6)
    private String a;

    @dv(a = "md", b = 6)
    private String b;

    @dv(a = "sname", b = 6)
    private String c;

    @dv(a = "version", b = 6)
    private String d;

    @dv(a = "dversion", b = 6)
    private String e;

    @dv(a = "status", b = 6)
    private String f;

    public ee(ee$a ee_a) {
        this.a = ee$a.a(ee_a);
        this.b = ee$a.b(ee_a);
        this.c = ee$a.c(ee_a);
        this.d = ee$a.d(ee_a);
        this.e = ee$a.e(ee_a);
        this.f = ee$a.f(ee_a);
    }

    public static String a(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("fname", str);
        map.put("sname", str2);
        map.put("dversion", str4);
        map.put("version", str3);
        return dt.a((Map<String, String>) map);
    }

    public static String b(String str, String str2) {
        HashMap map = new HashMap();
        map.put("sname", str);
        map.put("status", str2);
        return dt.a((Map<String, String>) map);
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public String f() {
        return this.f;
    }

    public void c(String str) {
        this.f = str;
    }

    public static String b(String str) {
        HashMap map = new HashMap();
        map.put("fname", str);
        return dt.a((Map<String, String>) map);
    }

    public String b() {
        return this.b;
    }

    public static String a(String str) {
        HashMap map = new HashMap();
        map.put("sname", str);
        return dt.a((Map<String, String>) map);
    }

    public static String a(String str, String str2) {
        HashMap map = new HashMap();
        map.put("sname", str);
        map.put("dversion", str2);
        return dt.a((Map<String, String>) map);
    }

    public String a() {
        return this.a;
    }

    private ee() {
    }
}
