package cn.jpush.android.aa;

import android.text.TextUtils;
import cn.jpush.android.ad.h;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.d;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a extends h {
    final /* synthetic */ a a;
    private String b;

    public a$a(a aVar, String str) {
        this.a = aVar;
        this.b = str;
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        try {
            boolean zIsEmpty = TextUtils.isEmpty(this.b);
            a aVar = this.a;
            if (!zIsEmpty) {
                a.a(aVar).a(this.b);
                return;
            }
            Map<String, Integer> mapA = a.a(aVar).a();
            if (mapA == null || mapA.size() <= 0) {
                return;
            }
            Sp.set(a.b(this.a), Key.LastReportApiStatisticTime().set(Long.valueOf(System.currentTimeMillis())));
            if (d.a(a.b(this.a), mapA)) {
                a.a(this.a).b();
            }
        } catch (Throwable unused) {
        }
    }
}
