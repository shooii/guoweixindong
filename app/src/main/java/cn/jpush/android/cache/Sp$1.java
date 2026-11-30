package cn.jpush.android.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import cn.jpush.android.ad.h;
import cn.jpush.android.helper.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Sp$1 extends h {
    final /* synthetic */ Key[] a;
    final /* synthetic */ Context b;

    public Sp$1(Key[] keyArr, Context context) {
        this.a = keyArr;
        this.b = context;
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        SharedPreferences sharedPreferencesA;
        try {
            HashMap map = new HashMap();
            for (Key key : this.a) {
                SharedPreferences$Editor sharedPreferences$EditorEdit = (SharedPreferences$Editor) map.get(key.a);
                if (sharedPreferences$EditorEdit == null && (sharedPreferencesA = Sp.a(this.b, key.a)) != null) {
                    sharedPreferences$EditorEdit = sharedPreferencesA.edit();
                    map.put(key.a, sharedPreferences$EditorEdit);
                }
                Sp.a(sharedPreferences$EditorEdit, key.b, key.c, key.e);
            }
            for (String str : map.keySet()) {
                SharedPreferences$Editor sharedPreferences$Editor = (SharedPreferences$Editor) map.get(str);
                if (sharedPreferences$Editor != null && !sharedPreferences$Editor.commit()) {
                    Logger.w("Sp", "sp commit failed, sp_file: " + str);
                }
            }
        } catch (Throwable th) {
            Logger.w("Sp", "sp commit failed, " + th.getMessage());
        }
    }
}
