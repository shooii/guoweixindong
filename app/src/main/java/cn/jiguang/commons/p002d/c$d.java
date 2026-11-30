package cn.jiguang.commons.p002d;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$d {
    public final int a;
    public final boolean c;
    public final long d;

    public c$d(int i, boolean z, long j) {
        this.a = Math.min(i, 100);
        this.c = z;
        this.d = j;
    }

    public c$d() {
        this(60, true, 259200000L);
    }
}
