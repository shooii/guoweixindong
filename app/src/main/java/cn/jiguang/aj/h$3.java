package cn.jiguang.aj;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$3 extends cn.jiguang.au.b {
    final /* synthetic */ Context a;
    final /* synthetic */ JSONObject b;
    final /* synthetic */ String c;
    final /* synthetic */ h d;

    public h$3(h hVar, Context context, JSONObject jSONObject, String str) {
        this.d = hVar;
        this.a = context;
        this.b = jSONObject;
        this.c = str;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        cn.jiguang.y.g.a(this.a, this.b, new h$3$1(this));
    }
}
