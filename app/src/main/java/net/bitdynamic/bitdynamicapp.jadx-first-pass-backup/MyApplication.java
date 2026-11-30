package net.bitdynamic.bitdynamicapp;

import defpackage.*;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.SystemClock;
import defpackage.fy1;
import defpackage.k33;
import defpackage.nd2;
import defpackage.nw3;
import defpackage.pw3;
import defpackage.us;
import defpackage.wm2;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.bitdynamic.bitdynamicapp.db.AppDatabase;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MyApplication extends Application {
    public static Context c;
    public static SharedPreferences d;
    public static AppDatabase e;
    public List a = new ArrayList();
    public int b = 0;

    public static /* synthetic */ void a(MyApplication myApplication) {
        myApplication.g();
    }

    public static /* bridge */ /* synthetic */ int b(MyApplication myApplication) {
        return myApplication.b;
    }

    public static /* bridge */ /* synthetic */ List c(MyApplication myApplication) {
        return myApplication.a;
    }

    public static /* bridge */ /* synthetic */ void d(MyApplication myApplication, int i) {
        myApplication.b = i;
    }

    public static synchronized void e(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (c == null) {
                c = context;
            }
            if (d == null) {
                d = context.getSharedPreferences("appSharedPreferences", 0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        e(context);
        super.attachBaseContext(wm2.a(context));
    }

    public final boolean f() {
        String processName = Application.getProcessName();
        if (processName != null && !processName.isEmpty()) {
            return getPackageName().equals(processName);
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/self/cmdline")));
            try {
                String line = bufferedReader.readLine();
                if (line == null || line.trim().isEmpty()) {
                    bufferedReader.close();
                    return true;
                }
                boolean zEquals = getPackageName().equals(line.trim());
                bufferedReader.close();
                return zEquals;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable unused) {
            return true;
        }
        return true;
    }

    public final /* synthetic */ void g() {
        try {
            us.h();
            if (pw3.f()) {
                new nd2().b(this);
                SystemClock.sleep(500L);
                new nd2().c(this);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = super.getResources();
        Configuration configuration = new Configuration(resources.getConfiguration());
        configuration.setLocale(Locale.getDefault());
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return resources;
    }

    public final void h() {
        try {
            registerActivityLifecycleCallbacks(new MyApplication$a(this));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        try {
            e(getApplicationContext());
            nb.L(-1);
            if (!f()) {
                Application.getProcessName();
                return;
            }
            if (fy1.h) {
                d.edit().clear().apply();
            }
            c = wm2.a(getApplicationContext());
            h();
            m55.b(this);
            new nw3().o();
            e = AppDatabase.getInstance(this);
            new Thread(new k33(this)).start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
    }
}
