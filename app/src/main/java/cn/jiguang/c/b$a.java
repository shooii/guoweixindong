package cn.jiguang.c;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a implements Callable<Map<String, String>> {
    private Context a;
    private Integer b;

    public b$a(Context context, Integer num) {
        this.a = context;
        this.b = num;
    }

    public Map<String, String> a() {
        return cn.jiguang.dy.b.c(this.a, this.b.intValue());
    }

    @Override // java.util.concurrent.Callable
    public /* synthetic */ Map<String, String> call() {
        return a();
    }
}
