package defpackage;

import android.content.SharedPreferences$Editor;
import android.provider.Settings$System;
import android.text.TextUtils;
import com.umeng.analytics.pro.bc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class jj5$a extends Thread {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ jj5 c;

    public jj5$a(jj5 jj5Var, String str, int i) {
        this.c = jj5Var;
        this.a = str;
        this.b = i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        String strH = tj5.h(this.a);
        if (TextUtils.isEmpty(strH)) {
            return;
        }
        if ((this.b & 1) > 0) {
            try {
                if (Settings$System.canWrite(jj5.b(this.c))) {
                    Settings$System.putString(jj5.b(this.c).getContentResolver(), jj5.f(this.c), strH);
                }
            } catch (Exception unused) {
            }
        }
        if ((this.b & 16) > 0) {
            pj5.b(jj5.b(this.c), jj5.f(this.c), strH);
        }
        if ((this.b & bc.e) > 0) {
            SharedPreferences$Editor sharedPreferences$EditorEdit = jj5.b(this.c).getSharedPreferences(jj5.e, 0).edit();
            sharedPreferences$EditorEdit.putString(jj5.f(this.c), strH);
            sharedPreferences$EditorEdit.apply();
        }
    }
}
