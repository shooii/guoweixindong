package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.widget.TextView;
import net.bitdynamic.bitdynamicapp.component.VerticalEqSlider$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class EffectActivity$a implements VerticalEqSlider$a {
    public final /* synthetic */ int a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ EffectActivity c;

    public EffectActivity$a(EffectActivity effectActivity, int i, TextView textView) {
        this.c = effectActivity;
        this.a = i;
        this.b = textView;
    }

    @Override // net.bitdynamic.bitdynamicapp.component.VerticalEqSlider$a
    public void a(float f) {
        this.b.setText(String.valueOf(Math.round(f)));
    }

    @Override // net.bitdynamic.bitdynamicapp.component.VerticalEqSlider$a
    public void b(float f) {
        EffectActivity.O0(this.c)[this.a] = (byte) Math.round(f);
        EffectActivity.P0(this.c);
    }
}
