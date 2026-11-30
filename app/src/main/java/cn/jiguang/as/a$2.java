package cn.jiguang.as;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$2 extends cn.jiguang.au.b {
    final /* synthetic */ a a;

    public a$2(a aVar) {
        this.a = aVar;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        a.a(this.a).set(true);
        try {
            ArrayList arrayList = new ArrayList();
            while (true) {
                Bundle bundle = (Bundle) a.c(this.a).poll();
                if (bundle == null) {
                    break;
                }
                arrayList.add(bundle);
                a.d(this.a).decrementAndGet();
            }
            if (!arrayList.isEmpty()) {
                a.a(this.a, arrayList);
            }
        } finally {
            a.a(this.a).set(false);
        }
    }
}
