package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.g;
import defpackage.e92;
import defpackage.uk2;
import defpackage.xc;
import defpackage.zh0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class EmojiCompatInitializer implements e92 {
    @Override // defpackage.e92
    public List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.e92
    public /* bridge */ /* synthetic */ Object b(Context context) {
        return c(context);
    }

    public Boolean c(Context context) {
        c.g(new EmojiCompatInitializer$b(context));
        d(context);
        return Boolean.TRUE;
    }

    public void d(Context context) {
        g lifecycle = ((uk2) xc.e(context).f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.a(new EmojiCompatInitializer$a(this, lifecycle));
    }

    public void e() {
        zh0.c().postDelayed(new EmojiCompatInitializer$d(), 500L);
    }
}
