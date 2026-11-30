package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnTouchListener;
import net.bitdynamic.bitdynamicapp.model.Device;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class j01 implements View$OnTouchListener {
    public final /* synthetic */ k01 a;
    public final /* synthetic */ k01$d b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Device d;

    public /* synthetic */ j01(k01 k01Var, k01$d k01_d, int i, Device device) {
        this.a = k01Var;
        this.b = k01_d;
        this.c = i;
        this.d = device;
    }

    @Override // android.view.View$OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return k01.a(this.a, this.b, this.c, this.d, view, motionEvent);
    }
}
