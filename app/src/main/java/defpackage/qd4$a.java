package defpackage;

import android.animation.ValueAnimator;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qd4$a implements i62$i {
    public float a;
    public ValueAnimator b;
    public final /* synthetic */ qd4 c;

    public qd4$a(qd4 qd4Var) {
        this.c = qd4Var;
    }

    @Override // defpackage.i62$i
    public void a(long j, i62$j i62_j) {
        wn2.a("ScreenFlashView", "ScreenFlash#apply");
        this.a = qd4.b(this.c);
        qd4.c(this.c, 1.0f);
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        qd4 qd4Var = this.c;
        Objects.requireNonNull(i62_j);
        this.b = qd4.d(qd4Var, new pd4(i62_j));
    }

    @Override // defpackage.i62$i
    public void clear() {
        wn2.a("ScreenFlashView", "ScreenFlash#clear");
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b = null;
        }
        this.c.setAlpha(BitmapDescriptorFactory.HUE_RED);
        qd4.c(this.c, this.a);
    }
}
