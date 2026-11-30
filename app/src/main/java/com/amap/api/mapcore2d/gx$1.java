package com.amap.api.mapcore2d;

import android.content.SharedPreferences$Editor;
import android.os.AsyncTask;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gx$1 extends AsyncTask<Void, Void, Void> {
    final /* synthetic */ SharedPreferences$Editor a;

    public gx$1(SharedPreferences$Editor sharedPreferences$Editor) {
        this.a = sharedPreferences$Editor;
    }

    private Void a() {
        try {
            SharedPreferences$Editor sharedPreferences$Editor = this.a;
            if (sharedPreferences$Editor == null) {
                return null;
            }
            sharedPreferences$Editor.commit();
            return null;
        } catch (Throwable th) {
            gu.a(th, "SpUtil", "commit");
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ Void doInBackground(Void[] voidArr) {
        return a();
    }
}
