package cn.jpush.android.b;

import cn.jpush.android.n.e$a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$1 implements e$a {
    final /* synthetic */ c a;

    public c$1(c cVar) {
        this.a = cVar;
    }

    @Override // cn.jpush.android.n.e$a
    public void a(boolean z) {
        c cVar = this.a;
        if (z) {
            cVar.a();
        } else {
            cVar.b();
        }
    }

    @Override // cn.jpush.android.n.e$a
    public void b(b bVar) {
        this.a.b(bVar);
    }

    @Override // cn.jpush.android.n.e$a
    public void a(b bVar, b bVar2) {
        this.a.a(bVar, bVar2);
    }

    @Override // cn.jpush.android.n.e$a
    public void a(b bVar) {
        this.a.a(bVar);
    }
}
