package cn.jpush.android.helper;

import android.content.Context;
import android.content.Intent;
import cn.jpush.android.ad.h;
import cn.jpush.android.service.JPushMessageReceiver;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a extends h {
    final /* synthetic */ b a;
    private Context b;
    private JPushMessageReceiver c;
    private Intent d;

    public b$a(b bVar, Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
        this.a = bVar;
        this.b = context;
        this.c = jPushMessageReceiver;
        this.d = intent;
        this.e = "JMessageReceiverHelper#MessageReceiverRunable";
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        b.b(this.b, this.c, this.d);
        cn.jpush.android.ac.e.a().a(this.b, this.d);
    }
}
