package cn.jiguang.commons.p000a;

import cn.jiguang.commons.C.a;
import cn.jiguang.commons.C.a$g;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$b implements Runnable {
    final /* synthetic */ Runnable a;
    final /* synthetic */ a$g b;
    final /* synthetic */ c c;

    public c$b(c cVar, Runnable runnable, a$g a_g) {
        this.c = cVar;
        this.a = runnable;
        this.b = a_g;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.c().a(this.a, this.b);
    }
}
