package cn.jpush.android.u;

import cn.jpush.android.r.a$a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$2$1 implements a$a {
    final /* synthetic */ b$2 a;

    public b$2$1(b$2 b_2) {
        this.a = b_2;
    }

    @Override // cn.jpush.android.r.a$a
    public void a() {
        b$2 b_2 = this.a;
        b bVar = b_2.b;
        b$a b_a = bVar.a;
        if (b_a != null) {
            b_a.a(bVar.d, b_2.a, bVar.b);
        }
    }
}
