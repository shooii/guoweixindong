package cn.jiguang.ad;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e extends Exception {
    public final int a;

    public e(int i, String str) {
        super(str);
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "JException(" + this.a + "):" + getLocalizedMessage();
    }
}
