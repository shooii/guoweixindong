package cn.jpush.android.asus;

import android.content.Context;
import cn.jpush.android.ac.e;
import cn.jpush.android.e.c;
import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 implements c {
    final /* synthetic */ Context a;

    public a$1(Context context) {
        this.a = context;
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(cn.jpush.android.e.b bVar) {
        try {
            Logger.dd("AsusPushHelper", "tokenResult:" + bVar);
            a.a(this.a, bVar.a());
            e.a().a(this.a, (byte) 6, bVar.b());
        } catch (Throwable unused) {
        }
    }

    @Override // cn.jpush.android.e.a
    public /* bridge */ /* synthetic */ void a(cn.jpush.android.e.b bVar) {
        a2(bVar);
    }
}
