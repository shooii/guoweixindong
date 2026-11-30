package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$NameNotFoundException;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.util.Log;
import defpackage.hw3;
import defpackage.rr1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a {
    public final a$b a;

    public a$a(a$b a_b) {
        this.a = a_b == null ? e() : a_b;
    }

    public static a$b e() {
        return new a$d();
    }

    public final c$c a(Context context, rr1 rr1Var) {
        if (rr1Var == null) {
            return null;
        }
        return new e(context, rr1Var);
    }

    public final List b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return Collections.singletonList(arrayList);
    }

    public c$c c(Context context) {
        return a(context, h(context));
    }

    public final rr1 d(ProviderInfo providerInfo, PackageManager packageManager) {
        String str = providerInfo.authority;
        String str2 = providerInfo.packageName;
        return new rr1(str, str2, "emojicompat-emoji-font", b(this.a.b(packageManager, str2)));
    }

    public final boolean f(ProviderInfo providerInfo) {
        ApplicationInfo applicationInfo;
        return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
    }

    public final ProviderInfo g(PackageManager packageManager) {
        Iterator it = this.a.c(packageManager, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (it.hasNext()) {
            ProviderInfo providerInfoA = this.a.a((ResolveInfo) it.next());
            if (f(providerInfoA)) {
                return providerInfoA;
            }
        }
        return null;
    }

    public rr1 h(Context context) {
        PackageManager packageManager = context.getPackageManager();
        hw3.h(packageManager, "Package manager required to locate emoji font provider");
        ProviderInfo providerInfoG = g(packageManager);
        if (providerInfoG == null) {
            return null;
        }
        try {
            return d(providerInfoG, packageManager);
        } catch (PackageManager$NameNotFoundException e) {
            Log.wtf("emoji2.text.DefaultEmojiConfig", e);
            return null;
        }
    }
}
