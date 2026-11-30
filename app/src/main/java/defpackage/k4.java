package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnTouchListener;
import net.bitdynamic.bitdynamicapp.view.AiDynamicMainActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class k4 implements View$OnTouchListener {
    public final /* synthetic */ AiDynamicMainActivity a;

    public /* synthetic */ k4(AiDynamicMainActivity aiDynamicMainActivity) {
        this.a = aiDynamicMainActivity;
    }

    @Override // android.view.View$OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return AiDynamicMainActivity.Q0(this.a, view, motionEvent);
    }
}
