package androidx.profileinstaller;

import android.content.Context;
import android.os.Looper;
import android.view.Choreographer;
import defpackage.e92;
import defpackage.ky3;
import defpackage.ly3;
import defpackage.my3;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ProfileInstallerInitializer implements e92 {
    public static /* synthetic */ void c(Context context) {
        c.h(context);
    }

    public static /* synthetic */ void d(Context context) {
        h(context);
    }

    public static /* synthetic */ void e(ProfileInstallerInitializer profileInstallerInitializer, Context context, long j) {
        profileInstallerInitializer.g(context);
    }

    public static void h(Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new my3(context));
    }

    @Override // defpackage.e92
    public List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.e92
    public /* bridge */ /* synthetic */ Object b(Context context) {
        return f(context);
    }

    public ProfileInstallerInitializer$b f(Context context) {
        Choreographer.getInstance().postFrameCallback(new ky3(this, context.getApplicationContext()));
        return new ProfileInstallerInitializer$b();
    }

    public void g(Context context) {
        ProfileInstallerInitializer$a.a(Looper.getMainLooper()).postDelayed(new ly3(context), new Random().nextInt(Math.max(1000, 1)) + 5000);
    }
}
