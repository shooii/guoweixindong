package cn.jiguang.commons.K;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$c implements Runnable {
    private a$c() {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            cn.jiguang.commons.A.a.f().m(1047);
            a.e().c();
        } catch (Throwable th) {
            cn.jiguang.commons.A.a.f().m(1039);
            cn.jiguang.commons.w.a.f("JUaidManager", "throwable e=" + th.getMessage());
        }
    }

    public /* synthetic */ a$c(a$a a_a) {
        this();
    }
}
