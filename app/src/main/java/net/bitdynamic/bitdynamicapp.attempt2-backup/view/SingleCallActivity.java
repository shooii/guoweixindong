package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Bundle;
import android.widget.FrameLayout;
import defpackage.oo;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SingleCallActivity extends oo {
    public FrameLayout F;
    public FrameLayout G;
    public FrameLayout H;
    public FrameLayout I;
    public FrameLayout J;
    public FrameLayout K;

    private void J0() {
        this.J = (FrameLayout) findViewById(R.id.E5);
        this.I = (FrameLayout) findViewById(R.id.F5);
        this.G = (FrameLayout) findViewById(R.id.I5);
        this.F = (FrameLayout) findViewById(R.id.H5);
        this.H = (FrameLayout) findViewById(R.id.G5);
        this.K = (FrameLayout) findViewById(R.id.B);
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        F0();
        setContentView(R.layout.S);
        J0();
    }
}
