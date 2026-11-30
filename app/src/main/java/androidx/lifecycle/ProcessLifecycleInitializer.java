package androidx.lifecycle;

import android.content.Context;
import defpackage.e92;
import defpackage.uk2;
import defpackage.xc;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ProcessLifecycleInitializer implements e92 {
    @Override // defpackage.e92
    public List a() {
        return hf0.k();
    }

    @Override // defpackage.e92
    public /* bridge */ /* synthetic */ Object b(Context context) {
        return c(context);
    }

    public uk2 c(Context context) {
        context.getClass();
        xc xcVarE = xc.e(context);
        xcVarE.getClass();
        if (!xcVarE.g(ProcessLifecycleInitializer.class)) {
            uk5.a("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        h.a(context);
        n$b n_b = n.i;
        n_b.b(context);
        return n_b.a();
    }
}
