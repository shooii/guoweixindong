package cn.jiguang.commons.J;

import android.location.Location;
import cn.jiguang.commons.p001c.m;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a implements Runnable {
    final /* synthetic */ a$f a;
    final /* synthetic */ m b;
    final /* synthetic */ a c;

    public a$a(a aVar, a$f a_f, m mVar) {
        this.c = aVar;
        this.a = a_f;
        this.b = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Location locationA = a.a(this.c);
        if (a.a(this.c, locationA)) {
            this.a.c(a.c(this.c, locationA));
        } else {
            a.a(this.c, this.b, this.a);
        }
    }
}
