package cn.jpush.android.aa;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private SharedPreferences a;
    private SharedPreferences$Editor b;

    public b(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jpush.statistics", 0);
        this.a = sharedPreferences;
        this.b = sharedPreferences.edit();
    }

    public void a(String str) {
        this.b.putInt(str, this.a.getInt(str, 0) + 1);
        this.b.apply();
    }

    public void b() {
        this.b.clear();
        this.b.apply();
    }

    public Map<String, Integer> a() {
        return this.a.getAll();
    }
}
