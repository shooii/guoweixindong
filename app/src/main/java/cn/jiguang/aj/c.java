package cn.jiguang.aj;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c extends RuntimeException {
    private final cn.jiguang.ak.c a;
    private final Throwable b;
    private final Thread c;
    private final boolean d;

    public c(cn.jiguang.ak.c cVar, Throwable th, Thread thread, boolean z) {
        this.a = cVar;
        this.b = th;
        this.c = thread;
        this.d = z;
    }

    public cn.jiguang.ak.c a() {
        return this.a;
    }

    public Throwable b() {
        return this.b;
    }

    public Thread c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public c(cn.jiguang.ak.c cVar, Throwable th, Thread thread) {
        this(cVar, th, thread, false);
    }
}
