package cn.jiguang.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import cn.jiguang.w.f;
import java.util.HashMap;
import java.util.Map$Entry;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$1 extends cn.jiguang.au.b {
    final /* synthetic */ a[] a;
    final /* synthetic */ Context b;

    public b$1(a[] aVarArr, Context context) {
        this.a = aVarArr;
        this.b = context;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        SharedPreferences sharedPreferencesB;
        try {
            HashMap map = new HashMap();
            for (a aVar : this.a) {
                SharedPreferences$Editor sharedPreferences$EditorEdit = (SharedPreferences$Editor) map.get(aVar.b);
                if (sharedPreferences$EditorEdit == null && (sharedPreferencesB = b.b(this.b, aVar.b)) != null) {
                    sharedPreferences$EditorEdit = sharedPreferencesB.edit();
                    map.put(aVar.b, sharedPreferences$EditorEdit);
                }
                b.a(sharedPreferences$EditorEdit, aVar.c, aVar.d, aVar.f);
            }
            for (Map$Entry map$Entry : map.entrySet()) {
                SharedPreferences$Editor sharedPreferences$Editor = (SharedPreferences$Editor) map$Entry.getValue();
                if (sharedPreferences$Editor != null) {
                    sharedPreferences$Editor.apply();
                }
            }
        } catch (Throwable th) {
            f.i("Sp", "sp commit failed, " + th.getMessage());
        }
    }
}
