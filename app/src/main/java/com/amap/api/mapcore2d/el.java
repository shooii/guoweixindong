package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class el {
    private String a;

    public el(String str) {
        this.a = cx.b(TextUtils.isDigitsOnly(str) ? "SPUtil" : str);
    }

    public void a(Context context, String str, boolean z) {
        try {
            SharedPreferences$Editor sharedPreferences$EditorEdit = context.getSharedPreferences(this.a, 0).edit();
            sharedPreferences$EditorEdit.putBoolean(str, z);
            a(sharedPreferences$EditorEdit);
        } catch (Throwable unused) {
        }
    }

    public boolean b(Context context, String str, boolean z) {
        if (context != null) {
            try {
                return context.getSharedPreferences(this.a, 0).getBoolean(str, z);
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    private void a(SharedPreferences$Editor sharedPreferences$Editor) {
        if (sharedPreferences$Editor == null) {
            return;
        }
        sharedPreferences$Editor.apply();
    }
}
