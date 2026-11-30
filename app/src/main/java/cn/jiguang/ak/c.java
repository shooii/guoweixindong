package cn.jiguang.ak;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c {
    private final transient Thread a;
    private String b;
    private Boolean c;

    public c(Thread thread) {
        this.a = thread;
    }

    public String a() {
        return this.b;
    }

    public Boolean b() {
        return this.c;
    }

    public void a(Boolean bool) {
        this.c = bool;
    }

    public void a(String str) {
        this.b = str;
    }

    public c() {
        this(null);
    }
}
