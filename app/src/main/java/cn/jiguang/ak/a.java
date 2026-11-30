package cn.jiguang.ak;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a extends RuntimeException {
    private final Thread a;

    public a(String str, Thread thread) {
        super(str);
        this.a = thread;
        setStackTrace(thread.getStackTrace());
    }

    public Thread a() {
        return this.a;
    }
}
