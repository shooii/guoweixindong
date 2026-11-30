package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob$j {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static xm2 b(Configuration configuration) {
        return xm2.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(xm2 xm2Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(xm2Var.g()));
    }

    public static void d(Configuration configuration, xm2 xm2Var) {
        configuration.setLocales(LocaleList.forLanguageTags(xm2Var.g()));
    }
}
