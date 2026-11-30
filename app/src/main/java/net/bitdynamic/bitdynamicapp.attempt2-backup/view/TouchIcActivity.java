package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.R.color;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bluetrum.devicemanager.cmd.request.DeviceInfoRequest;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import com.bluetrum.devicemanager.models.DeviceProfile;
import com.bumptech.glide.a;
import defpackage.f15;
import defpackage.fy1;
import defpackage.g15;
import defpackage.h15;
import defpackage.i15;
import defpackage.j15;
import defpackage.k15;
import defpackage.l15;
import defpackage.m15;
import defpackage.n15;
import defpackage.nw3;
import defpackage.o15;
import defpackage.oo;
import defpackage.p15;
import defpackage.q15;
import defpackage.us;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class TouchIcActivity extends oo {
    public ImageView F;
    public ImageView G;
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public LinearLayout K;
    public LinearLayout L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public TextView P;
    public TextView Q;
    public TextView R;
    public TextView S;
    public TextView T;
    public TextView U;
    public TextView V;
    public TextView W;
    public d3 X;

    public static /* synthetic */ void J0(TouchIcActivity touchIcActivity, View view) {
        touchIcActivity.c1(view);
    }

    public static /* synthetic */ void K0(TouchIcActivity touchIcActivity, Map map) {
        touchIcActivity.a1(map);
    }

    public static /* synthetic */ void L0(TouchIcActivity touchIcActivity, View view) {
        touchIcActivity.b1(view);
    }

    public static /* synthetic */ void M0(TouchIcActivity touchIcActivity, v2 v2Var) {
        touchIcActivity.j1(v2Var);
    }

    public static /* synthetic */ void N0(TouchIcActivity touchIcActivity, View view) {
        touchIcActivity.f1(view);
    }

    public static /* synthetic */ void O0(TouchIcActivity touchIcActivity, View view) {
        touchIcActivity.Z0(view);
    }

    public static /* synthetic */ void P0(TouchIcActivity touchIcActivity, View view) {
        touchIcActivity.h1(view);
    }

    public static /* synthetic */ void Q0(TouchIcActivity touchIcActivity, View view) {
        touchIcActivity.d1(view);
    }

    public static /* synthetic */ void R0(TouchIcActivity touchIcActivity, View view) {
        touchIcActivity.g1(view);
    }

    public static /* synthetic */ void S0(TouchIcActivity touchIcActivity, DeviceProfile deviceProfile) {
        touchIcActivity.i1(deviceProfile);
    }

    public static /* synthetic */ void T0(TouchIcActivity touchIcActivity, View view) {
        touchIcActivity.Y0(view);
    }

    public static /* synthetic */ void U0(TouchIcActivity touchIcActivity, View view) {
        touchIcActivity.e1(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void W0() {
        Map mapV0 = V0();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map.put(1, this.P);
        map.put(2, this.T);
        map.put(3, this.Q);
        map.put(4, this.U);
        map.put(5, this.R);
        map.put(6, this.V);
        map.put(7, this.S);
        map.put(8, this.W);
        map2.put(1, getString(R.string.J1));
        map2.put(2, getString(R.string.J1));
        map2.put(3, getString(R.string.u0));
        map2.put(4, getString(R.string.s0));
        map2.put(5, getString(R.string.O2));
        map2.put(6, getString(R.string.O2));
        map2.put(7, getString(R.string.R2));
        map2.put(8, getString(R.string.Q2));
        for (Map.Entry map$Entry : fy1.l.entrySet()) {
            Integer num = (Integer) map$Entry.getKey();
            num.intValue();
            Integer num2 = (Integer) map$Entry.getValue();
            num2.intValue();
            TextView textView = (TextView) map.get(num);
            String str = (String) map2.get(num);
            if (textView != null && str != null) {
                textView.setText((CharSequence) mapV0.getOrDefault(num2, str));
            }
        }
    }

    private void X0() {
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.F = imageView;
        imageView.setOnClickListener(new f15(this));
        this.G = (ImageView) findViewById(R.id.d1);
        this.H = (LinearLayout) findViewById(R.id.N3);
        this.I = (LinearLayout) findViewById(R.id.O3);
        this.J = (LinearLayout) findViewById(R.id.T3);
        this.K = (LinearLayout) findViewById(R.id.R3);
        this.L = (LinearLayout) findViewById(R.id.x4);
        this.M = (LinearLayout) findViewById(R.id.y4);
        this.N = (LinearLayout) findViewById(R.id.D4);
        this.O = (LinearLayout) findViewById(R.id.B4);
        this.P = (TextView) findViewById(R.id.P7);
        this.Q = (TextView) findViewById(R.id.Q7);
        this.R = (TextView) findViewById(R.id.V7);
        this.S = (TextView) findViewById(R.id.T7);
        this.T = (TextView) findViewById(R.id.E8);
        this.U = (TextView) findViewById(R.id.F8);
        this.V = (TextView) findViewById(R.id.K8);
        this.W = (TextView) findViewById(R.id.I8);
        this.H.setOnClickListener(new j15(this));
        this.I.setOnClickListener(new k15(this));
        this.J.setOnClickListener(new l15(this));
        this.K.setOnClickListener(new m15(this));
        this.L.setOnClickListener(new n15(this));
        this.M.setOnClickListener(new o15(this));
        this.N.setOnClickListener(new p15(this));
        this.O.setOnClickListener(new q15(this));
        nw3 nw3Var = new nw3();
        if (nw3Var.c().equals("")) {
            this.G.setImageResource(R.color.transparent);
        } else {
            a.u(this).s(nw3Var.c()).y0(this.G);
        }
        DeviceInfoRepository.getInstance().getDeviceProfile().h(this, new g15(this));
        DeviceInfoRepository.getInstance().getKeyMap().h(this, new i15(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void Y0(View view) {
        finish();
    }

    private /* synthetic */ void Z0(View view) {
        l1(1);
    }

    private /* synthetic */ void b1(View view) {
        l1(3);
    }

    private /* synthetic */ void c1(View view) {
        l1(5);
    }

    private /* synthetic */ void d1(View view) {
        l1(7);
    }

    private /* synthetic */ void e1(View view) {
        l1(2);
    }

    private /* synthetic */ void f1(View view) {
        l1(4);
    }

    private /* synthetic */ void g1(View view) {
        l1(6);
    }

    private /* synthetic */ void h1(View view) {
        l1(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void j1(v2 v2Var) {
        Intent intentA;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null) {
            return;
        }
        int intExtra = intentA.getIntExtra("key", 0);
        int intExtra2 = intentA.getIntExtra("value", 0);
        fy1.l.put(Integer.valueOf(intExtra), Integer.valueOf(intExtra2));
        HashMap map = new HashMap();
        map.put(1, this.P);
        map.put(2, this.T);
        map.put(3, this.Q);
        map.put(4, this.U);
        map.put(5, this.R);
        map.put(6, this.V);
        map.put(7, this.S);
        map.put(8, this.W);
        TextView textView = (TextView) map.get(Integer.valueOf(intExtra));
        if (textView != null) {
            textView.setText((CharSequence) V0().getOrDefault(Integer.valueOf(intExtra2), getString(R.string.t0)));
        }
    }

    private void k1() {
        this.X = V(new c3(), new h15(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map V0() {
        HashMap map = new HashMap();
        map.put(0, getString(R.string.t0));
        map.put(1, getString(R.string.q0));
        map.put(2, getString(R.string.O2));
        map.put(3, getString(R.string.u0));
        map.put(4, getString(R.string.s0));
        map.put(5, getString(R.string.R2));
        map.put(6, getString(R.string.Q2));
        map.put(7, getString(R.string.J1));
        map.put(8, getString(R.string.r0));
        map.put(9, getString(R.string.p0));
        return map;
    }

    public final /* synthetic */ void a1(Map map) {
        if (map != null) {
            fy1.l.clear();
            fy1.l.putAll(map);
            W0();
        }
    }

    public final /* synthetic */ void i1(DeviceProfile deviceProfile) {
        if (deviceProfile == null) {
            return;
        }
        String str = String.format("0x%04X", Integer.valueOf(deviceProfile.getPid().intValue() & 65535));
        if ("0x8600".equals(str) || "0x86BB".equals(str)) {
            this.J.setVisibility(8);
            this.N.setVisibility(8);
        } else {
            this.J.setVisibility(0);
            this.N.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l1(int i) {
        HashMap map = new HashMap();
        map.put(1, 7);
        map.put(2, 7);
        map.put(3, 3);
        map.put(4, 4);
        map.put(5, 2);
        map.put(6, 2);
        map.put(7, 5);
        map.put(8, 6);
        int iIntValue = ((Integer) fy1.l.getOrDefault(Integer.valueOf(i), (Integer) map.get(Integer.valueOf(i)))).intValue();
        Intent intent = new Intent((Context) this, (Class<?>) TouchKeySelectActivity.class);
        intent.putExtra("value", iIntValue);
        intent.putExtra("key", i);
        this.X.a(intent);
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        F0();
        setContentView(R.layout.W);
        X0();
        W0();
        k1();
    }

    public void onResume() {
        super/*bt1*/.onResume();
        us.m(new DeviceInfoRequest().requireKeySettings());
    }
}
