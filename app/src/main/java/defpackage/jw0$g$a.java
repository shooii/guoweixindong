package defpackage;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jw0$g$a implements Spatializer$OnSpatializerStateChangedListener {
    public final /* synthetic */ jw0 a;
    public final /* synthetic */ jw0$g b;

    public jw0$g$a(jw0$g jw0_g, jw0 jw0Var) {
        this.b = jw0_g;
        this.a = jw0Var;
    }

    public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        jw0.E(this.a);
    }

    public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        jw0.E(this.a);
    }
}
