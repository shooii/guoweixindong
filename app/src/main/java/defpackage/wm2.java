package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;
import net.bitdynamic.bitdynamicapp.MyApplication;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class wm2 {
    public static Context a(Context context) {
        if (MyApplication.d == null) {
            return context;
        }
        Locale localeA = gj2.a();
        Locale.setDefault(localeA);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.uiMode = 0;
        configuration.setLocale(localeA);
        configuration.setLayoutDirection(localeA);
        return context.createConfigurationContext(configuration);
    }
}
