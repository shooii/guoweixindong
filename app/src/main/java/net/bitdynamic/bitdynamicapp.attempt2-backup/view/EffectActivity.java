package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.R.color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.lifecycle.w;
import com.bluetrum.devicemanager.cmd.request.DeviceInfoRequest;
import com.bluetrum.devicemanager.cmd.request.EqRequest;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import com.bluetrum.devicemanager.models.DeviceProfile;
import com.bluetrum.devicemanager.models.RemoteEqSetting;
import com.bluetrum.utils.ParserUtils;
import defpackage.oo;
import defpackage.p61;
import defpackage.pw3;
import defpackage.q61;
import defpackage.r61;
import defpackage.rz0;
import defpackage.s61;
import defpackage.t61;
import defpackage.u61;
import defpackage.us;
import defpackage.xg4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.component.EqLayout;
import net.bitdynamic.bitdynamicapp.component.VerticalEqSlider;
import net.bitdynamic.bitdynamicapp.model.EffectModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class EffectActivity extends oo {
    public final byte[] G;
    public byte[] N;
    public ImageView O;
    public GridView P;
    public u61 Q;
    public EqLayout R;
    public List S;
    public rz0 U;
    public xg4 V;
    public final String[] F = {"31", "63", "125", "250", "500", "1K", "2K", "4K", "8K", "16K"};
    public final byte[] H = {0, 4, 0, -2, 3, -2, 1, -3, 1, -3};
    public final byte[] I = {0, 2, -1, 1, 0, 1, 1, 2, 0, 2};
    public final byte[] J = {2, 4, -1, -3, 1, 3, 2, 5, 1, 3};
    public final byte[] K = {3, 6, -2, 1, 2, 4, 3, 6, 1, 3};
    public final byte[] L = {1, 3, 0, 2, 0, 1, -1, 2, 0, 2};
    public final byte[] M = {1, 3, -2, 0, 2, 4, 3, 5, 1, 3};
    public List T = new ArrayList();
    public float W = -12.0f;
    public float X = 12.0f;

    public EffectActivity() {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        this.G = bArr;
        this.N = bArr;
    }

    public static /* synthetic */ void J0(EffectActivity effectActivity, RemoteEqSetting remoteEqSetting) {
        effectActivity.Y0(remoteEqSetting);
    }

    public static /* synthetic */ void K0(EffectActivity effectActivity, DeviceProfile deviceProfile) {
        effectActivity.X0(deviceProfile);
    }

    public static /* synthetic */ void L0(EffectActivity effectActivity, AdapterView adapterView, View view, int i, long j) {
        effectActivity.W0(adapterView, view, i, j);
    }

    public static /* synthetic */ void M0(EffectActivity effectActivity, View view) {
        effectActivity.V0(view);
    }

    public static /* synthetic */ void N0() {
        us.m(new DeviceInfoRequest().requireEqSettings());
    }

    public static /* bridge */ /* synthetic */ byte[] O0(EffectActivity effectActivity) {
        return effectActivity.N;
    }

    public static /* bridge */ /* synthetic */ void P0(EffectActivity effectActivity) {
        effectActivity.a1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void R0() {
        ArrayList arrayList = new ArrayList();
        this.S = arrayList;
        arrayList.add(new EffectModel(getString(R.string.P), R.mipmap.o));
        this.S.add(new EffectModel(getString(R.string.R), R.mipmap.q));
        this.S.add(new EffectModel(getString(R.string.S), R.mipmap.r));
        this.S.add(new EffectModel(getString(R.string.N), R.mipmap.n));
        this.S.add(new EffectModel(getString(R.string.Q), R.mipmap.p));
        this.S.add(new EffectModel(getString(R.string.T), R.mipmap.s));
        this.S.add(new EffectModel(getString(R.string.O), R.mipmap.A));
        u61 u61Var = new u61(this, this.S);
        this.Q = u61Var;
        this.P.setAdapter((ListAdapter) u61Var);
    }

    private void T0() {
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.O = imageView;
        imageView.setOnClickListener(new r61(this));
        this.R = (EqLayout) findViewById(R.id.t3);
        Q0();
        GridView gridView = (GridView) findViewById(R.id.J);
        this.P = gridView;
        gridView.setSelector(R.color.transparent);
        this.P.setDrawSelectorOnTop(false);
        this.P.setOnItemClickListener(new s61(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void V0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0() {
        this.R.removeAllViews();
        this.T.clear();
        for (int i = 0; i < this.F.length; i++) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.L0, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.k7);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.j7);
            textView.setText(this.F[i]);
            VerticalEqSlider verticalEqSlider = (VerticalEqSlider) viewInflate.findViewById(R.id.v);
            verticalEqSlider.e(this.W, this.X);
            verticalEqSlider.setOnDbChangeListener(new EffectActivity$a(this, i, textView2));
            this.T.add(verticalEqSlider);
            this.R.addView(viewInflate);
        }
    }

    public final void S0() {
        for (int i = 0; i < this.T.size(); i++) {
            VerticalEqSlider verticalEqSlider = (VerticalEqSlider) this.T.get(i);
            byte[] bArr = this.N;
            if (i < bArr.length) {
                verticalEqSlider.setDb(bArr[i]);
            }
            verticalEqSlider.a();
        }
    }

    public final void U0() {
        DeviceInfoRepository.getInstance().getDeviceProfile().h(this, new p61(this));
        DeviceInfoRepository.getInstance().getEqSetting().h(this, new q61(this));
    }

    public final /* synthetic */ void W0(AdapterView adapterView, View view, int i, long j) {
        this.Q.a(i);
        this.Q.notifyDataSetChanged();
        f1(i == 6);
        switch (i) {
            case 1:
                c1((byte) 2, this.J);
                break;
            case 2:
                c1((byte) 3, this.K);
                break;
            case 3:
                c1((byte) 4, this.I);
                break;
            case 4:
                c1((byte) 5, this.L);
                break;
            case 5:
                c1((byte) 6, this.M);
                break;
            case 6:
                b1();
                break;
            default:
                c1((byte) 1, this.H);
                break;
        }
        S0();
    }

    public final /* synthetic */ void X0(DeviceProfile deviceProfile) {
        if (deviceProfile == null) {
            return;
        }
        String str = String.format("0x%04X", Integer.valueOf(deviceProfile.getPid().intValue() & 65535));
        if ("0x0540".equals(str) || "0x0880".equals(str)) {
            this.W = -7.0f;
            this.X = 7.0f;
            Q0();
            S0();
        }
    }

    public final /* synthetic */ void Y0(RemoteEqSetting remoteEqSetting) {
        byte mode = remoteEqSetting == null ? (byte) 1 : remoteEqSetting.getMode();
        this.R.setAlpha(mode == 32 ? 1.0f : 0.3f);
        byte[] bArr = (remoteEqSetting == null || remoteEqSetting.getGains() == null) ? this.G : (byte[]) remoteEqSetting.getGains().clone();
        this.N = bArr;
        if (mode == 32) {
            Z0();
        }
        f1(mode == 32);
        S0();
        HashMap map = new HashMap();
        map.put(1, 0);
        map.put(2, 1);
        map.put(3, 2);
        map.put(4, 3);
        map.put(5, 4);
        map.put(6, 5);
        map.put(32, 6);
        this.Q.a(((Integer) map.getOrDefault(Integer.valueOf(mode), 0)).intValue());
        this.Q.notifyDataSetChanged();
    }

    public final void Z0() {
        pw3.F(ParserUtils.bytesToHex(this.N, false));
    }

    public final void a1() {
        try {
            Arrays.toString(this.N);
            e1(new EqRequest((byte) 10, (byte) 32, this.N));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void b1() {
        String strG = pw3.g();
        if (strG != null) {
            try {
                this.N = ParserUtils.toByteArray(strG);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        a1();
    }

    public final void c1(byte b, byte[] bArr) {
        this.N = bArr;
        e1(new EqRequest((byte) 10, b, bArr));
        d1(b, bArr);
    }

    public final void d1(byte b, byte[] bArr) {
        DeviceInfoRepository.getInstance().updateEqSetting(new RemoteEqSetting(b, bArr));
    }

    public final void e1(EqRequest eqRequest) {
        us.m(eqRequest);
        new Handler(Looper.getMainLooper()).postDelayed(new t61(), 500L);
    }

    public final void f1(boolean z) {
        this.R.setAlpha(z ? 1.0f : 0.3f);
        Iterator it = this.T.iterator();
        while (it.hasNext()) {
            ((VerticalEqSlider) it.next()).setEnable(z);
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.t);
        this.U = (rz0) new w(this).b(rz0.class);
        this.V = (xg4) new w(this).b(xg4.class);
        T0();
        R0();
        U0();
    }
}
