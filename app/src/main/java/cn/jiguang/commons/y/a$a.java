package cn.jiguang.commons.y;

import cn.jiguang.commons.C.a$g;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Runnable b;

    public a$a(String str, Runnable runnable) {
        this.a = str;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            cn.jiguang.commons.C.a.c().a(new a$a$a(this), a$g.NETWORK);
        } finally {
            a.a().remove(this.a);
        }
    }
}
