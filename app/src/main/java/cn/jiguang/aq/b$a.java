package cn.jiguang.aq;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a {
    private int a;
    private long b;
    private long c;
    private long d;
    private Map<String, Integer> e = new HashMap();

    public void a(String str) {
        Map map = this.e;
        if (map == null) {
            map = new HashMap();
            this.e = map;
        }
        Integer num = (Integer) map.get(str);
        if (num == null) {
            num = 0;
        }
        this.e.put(str, Integer.valueOf(num.intValue() + 1));
    }

    public long b() {
        return this.b;
    }

    public long c() {
        return this.c;
    }

    public long d() {
        return this.d;
    }

    public Map<String, Integer> e() {
        return this.e;
    }

    public static /* synthetic */ long b(b$a b_a) {
        return b_a.b;
    }

    public static /* synthetic */ long c(b$a b_a) {
        return b_a.c;
    }

    public static /* synthetic */ long d(b$a b_a) {
        return b_a.d;
    }

    public static /* synthetic */ Map e(b$a b_a) {
        return b_a.e;
    }

    public static /* synthetic */ long b(b$a b_a, long j) {
        b_a.c = j;
        return j;
    }

    public static /* synthetic */ long c(b$a b_a, long j) {
        b_a.d = j;
        return j;
    }

    public void b(long j) {
        this.c = j;
    }

    public void c(long j) {
        this.d = j;
    }

    public static /* synthetic */ int a(b$a b_a) {
        return b_a.a;
    }

    public static /* synthetic */ int a(b$a b_a, int i) {
        b_a.a = i;
        return i;
    }

    public static /* synthetic */ long a(b$a b_a, long j) {
        b_a.b = j;
        return j;
    }

    public static /* synthetic */ Map a(b$a b_a, Map map) {
        b_a.e = map;
        return map;
    }

    public void a(int i) {
        this.a = i;
    }

    public void a(long j) {
        this.b = j;
    }

    public int a() {
        return this.a;
    }

    public void a(Map<String, Integer> map) {
        this.e = map != null ? new HashMap(map) : new HashMap();
    }
}
