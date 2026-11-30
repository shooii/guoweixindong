package defpackage;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator$AnimatorUpdateListener;
import net.bitdynamic.bitdynamicapp.view.VoicePlayActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class nd5 implements ValueAnimator$AnimatorUpdateListener {
    public final /* synthetic */ VoicePlayActivity a;

    public /* synthetic */ nd5(VoicePlayActivity voicePlayActivity) {
        this.a = voicePlayActivity;
    }

    @Override // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        VoicePlayActivity.T0(this.a, valueAnimator);
    }
}
