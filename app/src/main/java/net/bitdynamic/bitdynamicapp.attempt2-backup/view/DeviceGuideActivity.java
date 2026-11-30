package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.R.color;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator;
import defpackage.ar3;
import defpackage.fy1;
import defpackage.lq3;
import defpackage.mz0;
import defpackage.nz0;
import defpackage.oo;
import defpackage.oz0;
import defpackage.pw3;
import defpackage.r05;
import java.util.ArrayList;
import net.bitdynamic.bitdynamicapp.R.drawable;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.model.DeviceGuideModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceGuideActivity extends oo {
    public ViewPager2 F;
    public WormDotsIndicator G;
    public TextView H;

    public static /* synthetic */ void J0(DeviceGuideActivity deviceGuideActivity, int i, DeviceGuideModel deviceGuideModel) {
        deviceGuideActivity.O0(i, deviceGuideModel);
    }

    public static /* synthetic */ void K0(DeviceGuideActivity deviceGuideActivity, View view) {
        deviceGuideActivity.N0(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void L0() {
        if (ar3.q(this)) {
            P0();
        } else {
            ar3.A(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void M0() {
        this.F = findViewById(R.id.r9);
        this.G = findViewById(R.id.m);
        TextView textView = (TextView) findViewById(R.id.l7);
        this.H = textView;
        textView.setOnClickListener(new mz0(this));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceGuideModel(1, getString(R.string.s2), getString(R.string.w2), R.drawable.a, getString(R.string.A2)));
        arrayList.add(new DeviceGuideModel(2, getString(R.string.t2), getString(R.string.x2), R.color.transparent, null));
        DeviceGuideModel deviceGuideModel = new DeviceGuideModel(3, getString(R.string.u2), getString(R.string.y2), R.drawable.E, getString(R.string.B2));
        deviceGuideModel.setMark(getString(R.string.C2));
        arrayList.add(deviceGuideModel);
        arrayList.add(new DeviceGuideModel(4, getString(R.string.v2), getString(R.string.z2), R.color.transparent, null));
        oz0 oz0Var = new oz0(this, arrayList);
        this.F.setAdapter(oz0Var);
        this.G.f(this.F);
        oz0Var.C(new nz0(this));
        pw3.S(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void N0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void O0(int i, DeviceGuideModel deviceGuideModel) {
        if (deviceGuideModel != null) {
            if (deviceGuideModel.getId() == 1) {
                startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
            } else if (deviceGuideModel.getId() == 3) {
                Q0();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0() {
        BluetoothDevice bluetoothDevice = fy1.e;
        if (bluetoothDevice != null) {
            fy1.f = bluetoothDevice;
            ea2 ea2Var = new ea2(this);
            ea2Var.h(DeviceActivateActivity.class);
            ea2Var.i(false);
            ea2Var.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0() {
        if (fy1.e == null) {
            r05.f(this, getString(R.string.s));
        } else {
            L0();
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.q);
        M0();
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*bt1*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 2006) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                lq3.i(true);
            } else {
                P0();
            }
        }
    }
}
