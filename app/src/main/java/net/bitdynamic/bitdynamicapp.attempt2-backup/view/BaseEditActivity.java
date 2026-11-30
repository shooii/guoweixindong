package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.bluetrum.devicemanager.cmd.request.BluetoothNameRequest;
import defpackage.gg;
import defpackage.oo;
import defpackage.sn;
import defpackage.tn;
import defpackage.un;
import defpackage.us;
import defpackage.vn;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.component.SoundWaveView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BaseEditActivity extends oo {
    public ImageView F;
    public TextView G;
    public EditText H;
    public gg I;
    public SoundWaveView J;

    public static /* synthetic */ void J0(BaseEditActivity baseEditActivity, View view) {
        baseEditActivity.P0(view);
    }

    public static /* synthetic */ void K0(BaseEditActivity baseEditActivity, View view) {
        baseEditActivity.Q0(view);
    }

    public static /* synthetic */ void L0(BaseEditActivity baseEditActivity, double d) {
        baseEditActivity.R0(d);
    }

    public static /* synthetic */ void M0(BaseEditActivity baseEditActivity, double d) {
        baseEditActivity.S0(d);
    }

    private void N0() {
        this.F = (ImageView) findViewById(R.id.S0);
        this.G = (TextView) findViewById(R.id.L8);
        this.H = (EditText) findViewById(R.id.q);
        this.F.setOnClickListener(new sn(this));
        this.G.setOnClickListener(new tn(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void P0(View view) {
        finish();
    }

    private /* synthetic */ void Q0(View view) {
        us.m(new BluetoothNameRequest(this.H.getText().toString().trim()));
    }

    public final void O0() {
        this.J = (SoundWaveView) findViewById(R.id.G9);
        T0();
    }

    public final /* synthetic */ void R0(double d) {
        if (d <= 0.6d) {
            int i = (d > 0.02d ? 1 : (d == 0.02d ? 0 : -1));
        }
        this.J.a((float) d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void S0(double d) {
        runOnUiThread(new vn(this, d));
    }

    public final void T0() {
        gg ggVar = new gg(new un(this));
        this.I = ggVar;
        ggVar.d();
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        F0();
        setContentView(R.layout.j);
        N0();
        O0();
    }

    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        gg ggVar = this.I;
        if (ggVar != null) {
            ggVar.e();
        }
    }
}
