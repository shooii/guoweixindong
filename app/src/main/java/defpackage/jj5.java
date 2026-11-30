package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings$System;
import android.text.TextUtils;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.stateless.b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jj5 {
    public static final String e = fr5.t("SU2hhcmVkUHJlZmVyZW5jZUFkaXU");
    public static jj5 f;
    public List a;
    public String b;
    public final Context c;
    public final Handler d;

    public jj5(Context context) {
        this.c = context.getApplicationContext();
        this.d = Looper.myLooper() == null ? new jj5$b(Looper.getMainLooper(), this) : new jj5$b(this);
    }

    public static jj5 a(Context context) {
        jj5 jj5Var;
        jj5 jj5Var2 = f;
        if (jj5Var2 != null) {
            return jj5Var2;
        }
        synchronized (jj5.class) {
            try {
                jj5Var = f;
                if (jj5Var == null) {
                    jj5Var = new jj5(context);
                    f = jj5Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jj5Var;
    }

    public static /* synthetic */ Context b(jj5 jj5Var) {
        return jj5Var.c;
    }

    public static /* synthetic */ void c(jj5 jj5Var, String str, int i) {
        jj5Var.e(str, i);
    }

    public static /* synthetic */ String f(jj5 jj5Var) {
        return jj5Var.b;
    }

    public final void d(String str) {
        this.b = str;
    }

    public final synchronized void e(String str, int i) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new jj5$a(this, str, i).start();
            return;
        }
        String strH = tj5.h(str);
        if (!TextUtils.isEmpty(strH)) {
            if ((i & 1) > 0) {
                try {
                    Settings$System.putString(this.c.getContentResolver(), this.b, strH);
                } catch (Exception unused) {
                }
            }
            if ((i & 16) > 0) {
                pj5.b(this.c, this.b, strH);
            }
            if ((i & bc.e) > 0) {
                SharedPreferences$Editor sharedPreferences$EditorEdit = this.c.getSharedPreferences(e, 0).edit();
                sharedPreferences$EditorEdit.putString(this.b, strH);
                sharedPreferences$EditorEdit.apply();
            }
        }
    }

    public final void g(String str) {
        List list = this.a;
        if (list != null) {
            list.clear();
            this.a.add(str);
        }
        e(str, b.a);
    }
}
