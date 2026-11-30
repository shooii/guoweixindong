package cn.jiguang.commons.p001c;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class n {
    private final ConcurrentHashMap a;
    private final List c;
    private final String d;
    private final String e;
    private final String f;
    private final int g;

    public n(ConcurrentHashMap concurrentHashMap, List list, String str, String str2, String str3, int i) {
        this.a = new ConcurrentHashMap(concurrentHashMap);
        this.c = new ArrayList(list);
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = i;
    }

    public int a() {
        return this.g;
    }

    public ConcurrentHashMap c() {
        return this.a;
    }

    public String d() {
        return this.f;
    }
}
