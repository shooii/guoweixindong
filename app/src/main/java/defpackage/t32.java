package defpackage;

import android.R$color;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile$ServiceListener;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.Window;
import android.view.WindowManager$LayoutParams;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.appcompat.app.a$a;
import androidx.lifecycle.w;
import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.devicemanager.cmd.request.DeviceInfoRequest;
import com.bluetrum.devicemanager.cmd.request.GestureDisabledRequest;
import com.bluetrum.devicemanager.cmd.request.GestureSpecificRequest;
import com.bluetrum.devicemanager.cmd.request.WorkModeRequest;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import com.bluetrum.devicemanager.eventbus.BluetoothConnectEvent;
import com.bluetrum.devicemanager.eventbus.DeviceInfoEvent;
import com.bluetrum.devicemanager.models.DeviceComponentPower;
import com.bluetrum.devicemanager.models.DevicePower;
import com.bluetrum.devicemanager.models.DeviceProfile;
import com.bluetrum.devicemanager.models.RemoteEqSetting;
import io.netty.handler.codec.rtsp.RtspHeaders$Values;
import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.bitdynamic.bitdynamicapp.BleServices;
import net.bitdynamic.bitdynamicapp.R$anim;
import net.bitdynamic.bitdynamicapp.R$drawable;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$mipmap;
import net.bitdynamic.bitdynamicapp.R$string;
import net.bitdynamic.bitdynamicapp.component.RefreshScrollView;
import net.bitdynamic.bitdynamicapp.component.TSwitchView;
import net.bitdynamic.bitdynamicapp.model.AdvertisingModel;
import net.bitdynamic.bitdynamicapp.view.AMapLiteActivity;
import net.bitdynamic.bitdynamicapp.view.AiMeetingListActivity;
import net.bitdynamic.bitdynamicapp.view.CallInitActivity;
import net.bitdynamic.bitdynamicapp.view.CallTranslateActivity;
import net.bitdynamic.bitdynamicapp.view.DeviceActivateActivity;
import net.bitdynamic.bitdynamicapp.view.DeviceListActivity;
import net.bitdynamic.bitdynamicapp.view.EffectActivity;
import net.bitdynamic.bitdynamicapp.view.FaceToFaceActivity;
import net.bitdynamic.bitdynamicapp.view.HelpSupportActivity;
import net.bitdynamic.bitdynamicapp.view.MoreTranslateActivity;
import net.bitdynamic.bitdynamicapp.view.PhotoTranslationActivity;
import net.bitdynamic.bitdynamicapp.view.SimultaneousActivity;
import net.bitdynamic.bitdynamicapp.view.TouchIcActivity;
import net.bitdynamic.bitdynamicapp.view.WarrantyServiceActivity;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class t32 extends ws1 {
    public static Handler m1;
    public LinearLayout A0;
    public LinearLayout B0;
    public LinearLayout C0;
    public LinearLayout D0;
    public LinearLayout E0;
    public LinearLayout F0;
    public LinearLayout G0;
    public LinearLayout H0;
    public RelativeLayout I0;
    public RefreshScrollView J0;
    public BluetoothAdapter K0;
    public BluetoothHeadset L0;
    public rz0 O0;
    public xg4 P0;
    public nl3 Q0;
    public ImageView R0;
    public ImageView S0;
    public ImageView T0;
    public LinearLayout U0;
    public LinearLayout V0;
    public TSwitchView W0;
    public TSwitchView X0;
    public float a1;
    public TextView f0;
    public d3 f1;
    public TextView g0;
    public d3 g1;
    public TextView h0;
    public sl0 h1;
    public TextView i0;
    public TextView j0;
    public TextView k0;
    public TextView l0;
    public TextView m0;
    public TSwitchView n0;
    public ImageView o0;
    public ImageView p0;
    public ImageView q0;
    public ImageView r0;
    public ImageView s0;
    public LinearLayout t0;
    public LinearLayout u0;
    public LinearLayout v0;
    public LinearLayout w0;
    public LinearLayout x0;
    public LinearLayout y0;
    public LinearLayout z0;
    public a M0 = null;
    public nw3 N0 = new nw3();
    public final m42 Y0 = new m42();
    public BroadcastReceiver Z0 = new t32$a(this);
    public boolean b1 = false;
    public int c1 = 200;
    public final BluetoothProfile$ServiceListener d1 = new t32$b(this);
    public File e1 = null;
    public final Handler i1 = new Handler();
    public x34 j1 = null;
    public boolean k1 = false;
    public boolean l1 = false;

    public static /* synthetic */ void A2(t32 t32Var, View view) {
        t32Var.O4(view);
    }

    public static /* synthetic */ void B2(t32 t32Var, View view) {
        t32Var.p4(view);
    }

    public static /* synthetic */ void C2() {
        us.e(fy1.e);
    }

    private void C3() {
        m1 = new t32$d(this, Looper.getMainLooper());
    }

    public static /* synthetic */ void D2(t32 t32Var, DevicePower devicePower) {
        t32Var.a4(devicePower);
    }

    public static /* synthetic */ void E2(t32 t32Var, mm0 mm0Var) {
        t32Var.L4(mm0Var);
    }

    public static /* synthetic */ void F2(t32 t32Var) {
        t32Var.K3();
    }

    private void F3(View view) {
        this.z0 = (LinearLayout) view.findViewById(R$id.j3);
        this.A0 = (LinearLayout) view.findViewById(R$id.q3);
        this.z0.setVisibility(8);
        this.A0.setVisibility(8);
        this.i0 = (TextView) view.findViewById(R$id.T6);
        this.j0 = (TextView) view.findViewById(R$id.s7);
        this.E0 = (LinearLayout) view.findViewById(R$id.Q3);
        this.F0 = (LinearLayout) view.findViewById(R$id.A4);
        this.G0 = (LinearLayout) view.findViewById(R$id.X2);
        this.R0 = (ImageView) view.findViewById(R$id.M1);
        this.S0 = (ImageView) view.findViewById(R$id.N1);
        this.T0 = (ImageView) view.findViewById(R$id.L1);
        this.H0 = (LinearLayout) view.findViewById(R$id.V3);
        this.f0 = (TextView) view.findViewById(R$id.S7);
        this.g0 = (TextView) view.findViewById(R$id.H8);
        this.h0 = (TextView) view.findViewById(R$id.E6);
        this.k0 = (TextView) view.findViewById(R$id.S6);
        this.D0 = (LinearLayout) view.findViewById(R$id.i3);
        try {
            this.I0 = (RelativeLayout) view.findViewById(R$id.I2);
            this.r0 = (ImageView) view.findViewById(R$id.U0);
            ImageView imageView = (ImageView) view.findViewById(R$id.V0);
            this.s0 = imageView;
            imageView.setOnClickListener(new n12(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
        ImageView imageView2 = (ImageView) view.findViewById(R$id.L);
        this.p0 = imageView2;
        imageView2.setOnClickListener(new z12(this));
        ImageView imageView3 = (ImageView) view.findViewById(R$id.M);
        this.o0 = imageView3;
        imageView3.setOnClickListener(new b22(this));
        this.J0 = (RefreshScrollView) view.findViewById(R$id.x9);
        this.B0 = (LinearLayout) view.findViewById(R$id.r3);
        this.m0 = (TextView) view.findViewById(R$id.t7);
        TSwitchView tSwitchView = (TSwitchView) view.findViewById(R$id.b6);
        this.n0 = tSwitchView;
        tSwitchView.setOnSwitchChangedListener(new c22());
        this.C0 = (LinearLayout) view.findViewById(R$id.s3);
        this.q0 = (ImageView) view.findViewById(R$id.t1);
        this.l0 = (TextView) view.findViewById(R$id.Y7);
        q5();
        this.B0.setOnClickListener(new d22(this));
        this.C0.setOnClickListener(new e22(this));
        this.t0 = (LinearLayout) view.findViewById(R$id.u3);
        this.u0 = (LinearLayout) view.findViewById(R$id.L4);
        this.v0 = (LinearLayout) view.findViewById(R$id.U2);
        this.w0 = (LinearLayout) view.findViewById(R$id.V2);
        this.x0 = (LinearLayout) view.findViewById(R$id.Z3);
        this.y0 = (LinearLayout) view.findViewById(R$id.m4);
        this.x0.setOnClickListener(new f22(this));
        this.t0.setOnClickListener(new h22(this));
        this.v0.setOnClickListener(new i22(this));
        this.w0.setOnClickListener(new j22(this));
        this.u0.setOnClickListener(new o12(this));
        this.y0.setOnClickListener(new p12(this));
        this.H0.setOnClickListener(new q12(this));
        X4(view);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.e3);
        this.U0 = linearLayout;
        linearLayout.setVisibility(8);
        this.U0.setOnClickListener(new r12(this));
        view.findViewById(R$id.Q4).setOnClickListener(new s12(this));
        TSwitchView tSwitchView2 = (TSwitchView) view.findViewById(R$id.c6);
        this.W0 = tSwitchView2;
        tSwitchView2.setOnSwitchChangedListener(new t12(this));
        view.findViewById(R$id.N).setOnClickListener(new u12(this));
        view.findViewById(R$id.e4).setOnClickListener(new w12(this));
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R$id.U3);
        this.V0 = linearLayout2;
        linearLayout2.setVisibility(8);
        this.X0 = (TSwitchView) view.findViewById(R$id.d6);
        this.V0.setOnClickListener(new x12(this));
        view.findViewById(R$id.R4).setOnClickListener(new y12(this));
        this.X0.setOnSwitchChangedListener(new a22(this));
    }

    public static /* synthetic */ void G2(t32 t32Var, String str) {
        t32Var.Y3(str);
    }

    public static /* synthetic */ void H2(Map map) {
        if (map != null) {
            fy1.l.clear();
            fy1.l.putAll(map);
        }
    }

    public static /* synthetic */ void I2(t32 t32Var, View view) {
        t32Var.i4(view);
    }

    public static /* synthetic */ void J2(t32 t32Var, String str) {
        t32Var.S3(str);
    }

    private /* synthetic */ void J3() {
        this.Q0.p(false);
        this.Q0 = null;
        T4(SimultaneousActivity.class);
    }

    public static /* synthetic */ void K2(t32 t32Var, View view) {
        t32Var.j4(view);
    }

    private /* synthetic */ void K3() {
        this.Q0.o(new pl3(this.u0, null, W(R$string.o0), null));
    }

    public static /* synthetic */ void L2(t32 t32Var, View view) {
        t32Var.h4(view);
    }

    public static /* synthetic */ void M2(a aVar, View view) {
        aVar.dismiss();
    }

    public static /* synthetic */ void N2(t32 t32Var, Request request) {
        t32Var.I4(request);
    }

    public static /* synthetic */ void O1(t32 t32Var) {
        t32Var.P4();
    }

    public static /* synthetic */ void O2(boolean z) {
        DeviceInfoRepository.getInstance().updateWorkMode(Integer.valueOf(z ? 1 : 0));
        us.m(new WorkModeRequest(z ? (byte) 1 : (byte) 0));
    }

    public static /* synthetic */ void P1(t32 t32Var, View view, ValueAnimator valueAnimator) {
        t32Var.G3(view, valueAnimator);
    }

    public static /* synthetic */ void P2(t32 t32Var) {
        t32Var.y4();
    }

    public static /* synthetic */ void Q1(t32 t32Var, String str) {
        t32Var.Z3(str);
    }

    public static /* synthetic */ void Q2(t32 t32Var, mm0 mm0Var, View view) {
        t32Var.K4(mm0Var, view);
    }

    public static /* synthetic */ void R1(t32 t32Var, View view) {
        t32Var.o4(view);
    }

    public static /* synthetic */ void R2(Request request) {
        if (fy1.L == 3) {
            us.m(request);
        }
    }

    public static /* synthetic */ void S1(t32 t32Var, Request request) {
        t32Var.H4(request);
    }

    public static /* synthetic */ void S2(t32 t32Var, View view) {
        t32Var.q4(view);
    }

    private void S4() {
        BluetoothDevice bluetoothDevice = fy1.e;
        if (bluetoothDevice != null) {
            fy1.f = bluetoothDevice;
            ea2 ea2Var = new ea2(v1());
            ea2Var.h(DeviceActivateActivity.class);
            ea2Var.i(false);
            ea2Var.f();
        }
    }

    public static /* synthetic */ void T1(t32 t32Var, View view) {
        t32Var.g4(view);
    }

    public static /* synthetic */ void T2(t32 t32Var, String str) {
        t32Var.R3(str);
    }

    public static /* synthetic */ void U1(t32 t32Var, View view) {
        t32Var.f4(view);
    }

    public static /* synthetic */ void U2(t32 t32Var) {
        t32Var.G4();
    }

    public static /* synthetic */ void V1(t32 t32Var, AdvertisingModel advertisingModel, View view) {
        t32Var.W3(advertisingModel, view);
    }

    public static /* synthetic */ void V2(t32 t32Var, View view) {
        t32Var.k4(view);
    }

    private void V4(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (TextUtils.isEmpty(fy1.d) || !str2.equals(fy1.d)) {
            fy1.d = str2;
            new Handler().postDelayed(new z02(), 3000L);
            W4(null, null, null, str, str2);
        }
    }

    public static /* synthetic */ void W1(t32 t32Var, View view) {
        t32Var.l4(view);
    }

    public static /* synthetic */ void W2(t32 t32Var, View view) {
        t32Var.n4(view);
    }

    public static /* synthetic */ void X1(t32 t32Var, View view) {
        t32Var.w4(view);
    }

    public static /* synthetic */ void X2(mm0 mm0Var, View view) {
        mm0Var.dismiss();
    }

    public static /* synthetic */ void Y1(t32 t32Var, View view, ValueAnimator valueAnimator) {
        t32Var.Q4(view, valueAnimator);
    }

    public static /* synthetic */ void Y2(t32 t32Var, View view) {
        t32Var.t4(view);
    }

    private void Y4() {
        this.f1 = t1(new c3(), new l12(this));
        this.g1 = t1(new c3(), new m12(this));
    }

    public static /* synthetic */ void Z1(t32 t32Var, Boolean bool) {
        t32Var.O3(bool);
    }

    public static /* synthetic */ void Z2(t32 t32Var, AdvertisingModel advertisingModel) {
        t32Var.U3(advertisingModel);
    }

    public static /* synthetic */ void a2(t32 t32Var, View view) {
        t32Var.N4(view);
    }

    public static /* synthetic */ void a3(t32 t32Var, View view) {
        t32Var.r4(view);
    }

    public static void a5() {
        if (m1 != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = 10;
            m1.sendMessage(messageObtain);
        }
    }

    public static /* synthetic */ void b2(t32 t32Var, boolean z) {
        t32Var.s4(z);
    }

    public static /* synthetic */ void b3(t32 t32Var, View view) {
        t32Var.v4(view);
    }

    private void b5() {
        m42 m42Var = this.Y0;
        Objects.requireNonNull(m42Var);
        new Thread(new m22(m42Var)).start();
    }

    public static /* synthetic */ void c2(t32 t32Var, boolean z) {
        t32Var.x4(z);
    }

    public static /* synthetic */ void c3(t32 t32Var, LinearLayout linearLayout, LinearLayout linearLayout2) {
        t32Var.M4(linearLayout, linearLayout2);
    }

    private void c5() {
        GestureSpecificRequest gestureSpecificRequest = new GestureSpecificRequest((byte) 0);
        us.m(gestureSpecificRequest);
        fy1.L = 3;
        this.i1.postDelayed(new w22(this, gestureSpecificRequest), 2000L);
    }

    public static /* synthetic */ void d2(t32 t32Var, boolean z) {
        t32Var.c4(z);
    }

    public static /* synthetic */ void d3(t32 t32Var, AdvertisingModel advertisingModel) {
        t32Var.V3(advertisingModel);
    }

    public static /* synthetic */ void e2(t32 t32Var, ImageView imageView, View view) {
        t32Var.R4(imageView, view);
    }

    public static /* synthetic */ void e3(t32 t32Var) {
        t32Var.M3();
    }

    public static void e5(int i) {
        if (m1 != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = Integer.valueOf(i);
            m1.sendMessage(messageObtain);
        }
    }

    public static /* synthetic */ boolean f2(t32 t32Var, View view, View view2, View view3, MotionEvent motionEvent) {
        return t32Var.A4(view, view2, view3, motionEvent);
    }

    public static /* synthetic */ void f3(t32 t32Var, String str) {
        t32Var.Q3(str);
    }

    public static /* synthetic */ void g2(t32 t32Var, Integer num) {
        t32Var.d4(num);
    }

    public static /* synthetic */ void g3(t32 t32Var) {
        t32Var.F4();
    }

    public static /* synthetic */ void h2(t32 t32Var, String str) {
        t32Var.P3(str);
    }

    public static /* bridge */ /* synthetic */ nw3 h3(t32 t32Var) {
        return t32Var.N0;
    }

    public static /* synthetic */ void i2(t32 t32Var) {
        t32Var.z4();
    }

    public static /* bridge */ /* synthetic */ x34 i3(t32 t32Var) {
        return t32Var.j1;
    }

    public static /* synthetic */ void j2(t32 t32Var, RemoteEqSetting remoteEqSetting) {
        t32Var.N3(remoteEqSetting);
    }

    public static /* bridge */ /* synthetic */ void j3(t32 t32Var, BluetoothHeadset bluetoothHeadset) {
        t32Var.L0 = bluetoothHeadset;
    }

    public static /* synthetic */ void k2(t32 t32Var, View view) {
        t32Var.m4(view);
    }

    public static /* bridge */ /* synthetic */ void k3(t32 t32Var) {
        t32Var.s3();
    }

    public static /* synthetic */ void l2(t32 t32Var) {
        t32Var.L3();
    }

    public static /* bridge */ /* synthetic */ void l3(t32 t32Var) {
        t32Var.A3();
    }

    public static /* synthetic */ void m2(t32 t32Var) {
        t32Var.J3();
    }

    public static /* bridge */ /* synthetic */ void m3(t32 t32Var) {
        t32Var.U4();
    }

    public static /* synthetic */ void n2(t32 t32Var, DeviceProfile deviceProfile) {
        t32Var.b4(deviceProfile);
    }

    public static /* bridge */ /* synthetic */ void n3(t32 t32Var, String str, String str2) {
        t32Var.V4(str, str2);
    }

    public static /* synthetic */ void o2(t32 t32Var, AdvertisingModel advertisingModel, a aVar, View view) {
        t32Var.T3(advertisingModel, aVar, view);
    }

    public static /* bridge */ /* synthetic */ void o3(t32 t32Var) {
        t32Var.b5();
    }

    public static /* synthetic */ void p2(t32 t32Var, AdvertisingModel advertisingModel) {
        t32Var.X3(advertisingModel);
    }

    public static /* bridge */ /* synthetic */ void p3(t32 t32Var) {
        t32Var.n5();
    }

    public static /* synthetic */ void q2(t32 t32Var, View view) {
        t32Var.e4(view);
    }

    public static /* bridge */ /* synthetic */ void q3(t32 t32Var) {
        t32Var.q5();
    }

    public static /* synthetic */ void r2(t32 t32Var, v2 v2Var) {
        t32Var.C4(v2Var);
    }

    public static /* synthetic */ void s2() {
        fy1.d = null;
    }

    public static /* synthetic */ void t2(t32 t32Var, mm0 mm0Var, View view) {
        t32Var.J4(mm0Var, view);
    }

    public static /* synthetic */ void u2(t32 t32Var, View view) {
        t32Var.I3(view);
    }

    private void u3() {
        if (ar3.q(v1())) {
            S4();
        } else {
            ar3.A(v1());
        }
    }

    public static /* synthetic */ void v2(t32 t32Var, v2 v2Var) {
        t32Var.D4(v2Var);
    }

    private void v5() {
        try {
            s3();
            us.l(1);
            us.m = 1;
            this.i1.postDelayed(new e32(this), 6000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void w2(t32 t32Var) {
        t32Var.B4();
    }

    public static /* synthetic */ void x2(t32 t32Var, View view) {
        t32Var.H3(view);
    }

    public static /* synthetic */ void y2(t32 t32Var, View view) {
        t32Var.u4(view);
    }

    public static /* synthetic */ void z2(t32 t32Var, Request request) {
        t32Var.E4(request);
    }

    public final void A3() {
        c5();
        y5();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    public final /* synthetic */ boolean A4(View view, View view2, View view3, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.a1 = motionEvent.getY();
            this.b1 = this.J0.getScrollY() == 0;
        } else if (action == 1) {
            if (view.getLayoutParams().height >= this.c1 / 2) {
                w5(view, view2);
            } else {
                v3(view);
            }
            this.b1 = false;
        } else if (action != 2) {
            if (action == 3) {
                if (view.getLayoutParams().height >= this.c1 / 2) {
                    w5(view, view2);
                } else {
                    v3(view);
                }
                this.b1 = false;
            }
        } else {
            if (!this.b1) {
                return false;
            }
            float y = motionEvent.getY() - this.a1;
            if (y > 0.0f) {
                z5(view, Math.min((int) (((double) y) * 0.5d), this.c1));
                return true;
            }
        }
        return false;
    }

    public final boolean A5(AdvertisingModel advertisingModel) {
        try {
            long time = 0;
            long time2 = advertisingModel.getAdvertisingBeginDate() == null ? 0L : advertisingModel.getAdvertisingBeginDate().getTime();
            if (advertisingModel.getAdvertisingEndDate() != null) {
                time = advertisingModel.getAdvertisingEndDate().getTime();
            }
            long time3 = new Date().getTime();
            return time3 >= time2 && time3 <= time && !TextUtils.isEmpty(advertisingModel.getAdvertisingImage());
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void B3() {
        try {
            if (m() == null) {
                return;
            }
            if (Build$VERSION.SDK_INT >= 31) {
                if (!ar3.p(m()) && !lq3.b()) {
                    return;
                }
                if (!ar3.r(m()) && !lq3.d()) {
                    return;
                }
            }
            if (!ol3.a()) {
                if (this.Q0 == null) {
                    nl3 nl3Var = new nl3(m());
                    this.Q0 = nl3Var;
                    nl3Var.l(new g22(this));
                    this.t0.post(new r22(this));
                    return;
                }
                return;
            }
            if (!ol3.b() && this.Q0 == null) {
                nl3 nl3Var2 = new nl3(m());
                this.Q0 = nl3Var2;
                nl3Var2.l(new k12(this));
                this.u0.post(new v12(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void B4() {
        this.j1.C();
    }

    public final /* synthetic */ void C4(v2 v2Var) {
        Intent intentA;
        cj2 cj2Var;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null || (cj2Var = (cj2) intentA.getSerializableExtra("language")) == null) {
            return;
        }
        boolean booleanExtra = intentA.getBooleanExtra("side", true);
        boolean booleanExtra2 = intentA.getBooleanExtra("isQwenLive", false);
        if (booleanExtra) {
            if (booleanExtra2) {
                ej2.d0(cj2Var);
            } else {
                ej2.Z(cj2Var);
            }
            sl0 sl0Var = this.h1;
            if (sl0Var != null) {
                sl0Var.o(cj2Var);
            }
        } else {
            if (booleanExtra2) {
                ej2.e0(cj2Var);
            } else {
                ej2.a0(cj2Var);
            }
            sl0 sl0Var2 = this.h1;
            if (sl0Var2 != null) {
                sl0Var2.q(cj2Var);
            }
        }
        if (booleanExtra2) {
            f5();
        } else {
            g5();
        }
        this.j1.G();
        this.i1.postDelayed(new k22(this), 500L);
    }

    public final void D3() {
        DeviceInfoRepository.getInstance().getDevicePower().h(this, new n32(this));
        DeviceInfoRepository.getInstance().getDeviceProfile().h(this, new a12(this));
        DeviceInfoRepository.getInstance().getWorkMode().h(this, new b12(this));
        DeviceInfoRepository.getInstance().getKeyMap().h(this, new c12());
        DeviceInfoRepository.getInstance().getEqSetting().h(this, new d12(this));
        DeviceInfoRepository.getInstance().getLinkState().h(this, new e12(this));
        DeviceInfoRepository.getInstance().getDeviceName().h(this, new f12(this));
        DeviceInfoRepository.getInstance().getModelUrl().h(this, new g12(this));
        mn0.a().b().h(this, new h12(this));
        xg4.f().k().h(this, new i12(this));
        xg4.f().l().h(this, new q32(this));
        xg4.f().s().h(this, new r32(this));
        xg4.f().q().h(this, new s32(this));
    }

    public final /* synthetic */ void D4(v2 v2Var) {
        if (v2Var.b() == 0 && Settings.canDrawOverlays(m())) {
            if (this.k1) {
                m5();
                h5();
            } else if (this.l1) {
                t5();
                p5();
            }
        }
    }

    public final void E3() {
        this.j1 = new x34(m());
        g5();
        this.j1.C();
    }

    public final /* synthetic */ void E4(Request request) {
        if (fy1.L == 3) {
            us.m(request);
            this.i1.postDelayed(new h32(request), 2000L);
        }
    }

    public final /* synthetic */ void F4() {
        r05.c(m(), W(R$string.o2));
    }

    public final /* synthetic */ void G3(View view, ValueAnimator valueAnimator) {
        z5(view, ((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    public final /* synthetic */ void G4() {
        if (fy1.L == 1) {
            fy1.L = 0;
            bt1 bt1VarM = m();
            Objects.requireNonNull(bt1VarM);
            bt1VarM.runOnUiThread(new p32(this));
        }
    }

    public final /* synthetic */ void H3(View view) {
        this.g1.a(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + m().getPackageName())));
    }

    public final /* synthetic */ void H4(Request request) {
        if (fy1.L == 1) {
            us.m(request);
            this.i1.postDelayed(new o32(this), 2000L);
        }
    }

    public final /* synthetic */ void I3(View view) {
        this.g1.a(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + m().getPackageName())));
    }

    public final /* synthetic */ void I4(Request request) {
        if (fy1.L == 1) {
            us.m(request);
            this.i1.postDelayed(new k32(this, request), 2000L);
        }
    }

    public final /* synthetic */ void J4(mm0 mm0Var, View view) {
        l5(2);
        mm0Var.dismiss();
    }

    public final /* synthetic */ void K4(mm0 mm0Var, View view) {
        l5(1);
        mm0Var.dismiss();
    }

    public final /* synthetic */ void L3() {
        this.Q0.p(false);
        this.Q0 = null;
        k5();
    }

    public final /* synthetic */ void L4(mm0 mm0Var) {
        this.Q0.p(false);
        this.Q0 = null;
        l5(1);
        if (mm0Var.isShowing()) {
            mm0Var.dismiss();
        }
    }

    public final /* synthetic */ void M3() {
        this.Q0.o(new pl3(this.t0, null, W(R$string.n0), null));
    }

    public final /* synthetic */ void M4(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.Q0.o(new pl3(linearLayout, null, W(R$string.Z), new pl3(linearLayout2, null, W(R$string.a0), null)));
    }

    public void N0(int i, String[] strArr, int[] iArr) {
        super.N0(i, strArr, iArr);
        if (i == 2006) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                lq3.i(true);
            } else {
                S4();
            }
        }
    }

    public final /* synthetic */ void N3(RemoteEqSetting remoteEqSetting) {
        if (remoteEqSetting != null) {
            byte mode = remoteEqSetting.getMode();
            HashMap map = new HashMap();
            map.put((byte) 2, W(R$string.R));
            map.put((byte) 3, W(R$string.S));
            map.put((byte) 4, W(R$string.N));
            map.put((byte) 5, W(R$string.Q));
            map.put((byte) 6, W(R$string.T));
            map.put((byte) 32, W(R$string.O));
            this.m0.setText((String) map.getOrDefault(Byte.valueOf(mode), W(R$string.P)));
        }
    }

    public final /* synthetic */ void N4(View view) {
        this.g1.a(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + m().getPackageName())));
    }

    public void O0() {
        super.O0();
        n5();
        new Thread(new c32(this)).start();
    }

    public final /* synthetic */ void O3(Boolean bool) {
        fy1.a = bool.booleanValue();
        o5(bool.booleanValue());
    }

    public final /* synthetic */ void O4(View view) {
        this.g1.a(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + m().getPackageName())));
    }

    public void P0(Bundle bundle) {
        super.P0(bundle);
    }

    public final /* synthetic */ void P3(String str) {
        if (str != null) {
            this.i0.setText(str);
            this.j0.setText(str);
            if (((String) DeviceInfoRepository.getInstance().getModelUrl().e()) == null) {
                U4();
            }
        }
    }

    public final /* synthetic */ void P4() {
        if (us.m == 1) {
            us.m = 0;
            y5();
            r05.c(m(), W(R$string.p2));
        }
    }

    public final /* synthetic */ void Q3(String str) {
        try {
            com.bumptech.glide.a.u(m()).s(str).h(R$drawable.i).y0(this.q0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void Q4(View view, ValueAnimator valueAnimator) {
        z5(view, ((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    public final /* synthetic */ void R3(String str) {
        try {
            m().runOnUiThread(new v22(this, str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void R4(ImageView imageView, View view) {
        imageView.clearAnimation();
        v3(view);
    }

    public final /* synthetic */ void S3(String str) {
        r5(str);
    }

    public final /* synthetic */ void T3(AdvertisingModel advertisingModel, a aVar, View view) {
        r3(advertisingModel);
        aVar.dismiss();
    }

    public final void T4(Class cls) {
        try {
            b5();
            A3();
            if (m() != null) {
                K1(new Intent((Context) m(), (Class<?>) cls));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void U3(AdvertisingModel advertisingModel) {
        if (advertisingModel != null) {
            try {
                if (m() != null && A5(advertisingModel)) {
                    a$a a_a = new a$a(m());
                    View viewInflate = F().inflate(R$layout.g0, (ViewGroup) null);
                    a_a.setView(viewInflate);
                    a aVarCreate = a_a.create();
                    Window window = aVarCreate.getWindow();
                    if (window != null) {
                        window.setBackgroundDrawableResource(R$color.transparent);
                        WindowManager$LayoutParams attributes = window.getAttributes();
                        attributes.width = -1;
                        attributes.height = -1;
                        window.setAttributes(attributes);
                    }
                    ImageView imageView = (ImageView) viewInflate.findViewById(R$id.a1);
                    ImageView imageView2 = (ImageView) viewInflate.findViewById(R$id.N0);
                    ViewGroup$LayoutParams layoutParams = imageView2.getLayoutParams();
                    int i = (int) (Q().getDisplayMetrics().widthPixels * 0.8f);
                    layoutParams.width = i;
                    layoutParams.height = (int) (i * 1.5f);
                    imageView2.setLayoutParams(layoutParams);
                    com.bumptech.glide.a.u(v1()).s(advertisingModel.getAdvertisingImage()).y0(imageView2);
                    imageView2.setOnClickListener(new b32(this, advertisingModel, aVarCreate));
                    imageView.setOnClickListener(new d32(aVarCreate));
                    aVarCreate.setCanceledOnTouchOutside(false);
                    aVarCreate.setCancelable(false);
                    aVarCreate.show();
                    if (!TextUtils.isEmpty(advertisingModel.getAdvertisingId())) {
                        this.Y0.b(advertisingModel.getAdvertisingId(), 1);
                    }
                    xg4.f().K(null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void U4() {
        try {
            if (!new nw3().c().equals("") || this.q0 == null) {
                return;
            }
            m().runOnUiThread(new j12(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void V3(AdvertisingModel advertisingModel) {
        int measuredWidth = this.r0.getMeasuredWidth();
        ViewGroup$LayoutParams layoutParams = this.r0.getLayoutParams();
        layoutParams.width = measuredWidth;
        layoutParams.height = (measuredWidth * 2) / 5;
        this.r0.setLayoutParams(layoutParams);
        com.bumptech.glide.a.u(v1()).s(advertisingModel.getAdvertisingImage()).y0(this.r0);
        if (TextUtils.isEmpty(advertisingModel.getAdvertisingId())) {
            return;
        }
        this.Y0.b(advertisingModel.getAdvertisingId(), 1);
    }

    public final /* synthetic */ void W3(AdvertisingModel advertisingModel, View view) {
        r3(advertisingModel);
    }

    public final void W4(String str, String str2, String str3, String str4, String str5) {
        this.Y0.B(str, str2, str3, str4, str5, new t32$c(this));
    }

    public final /* synthetic */ void X3(AdvertisingModel advertisingModel) {
        if (advertisingModel == null) {
            this.I0.setVisibility(8);
            return;
        }
        try {
            if (A5(advertisingModel)) {
                this.I0.setVisibility(0);
                if (TextUtils.isEmpty(advertisingModel.getAdvertisingImage())) {
                    return;
                }
                this.r0.post(new f32(this, advertisingModel));
                this.r0.setOnClickListener(new g32(this, advertisingModel));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void X4(View view) {
        this.J0.setOnTouchEventListener(new l22(this, view.findViewById(R$id.z3), view));
    }

    public final /* synthetic */ void Y3(String str) {
        if (TextUtils.isEmpty(str) || !"0".equals(str)) {
            this.v0.setVisibility(8);
            this.V0.setVisibility(8);
        } else {
            this.v0.setVisibility(0);
            this.V0.setVisibility(0);
        }
    }

    public final /* synthetic */ void Z3(String str) {
        if (TextUtils.isEmpty(str) || !"0".equals(str)) {
            this.U0.setVisibility(8);
        } else {
            this.U0.setVisibility(0);
        }
    }

    public final void Z4() {
        IntentFilter intentFilter = new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
        bt1 bt1VarM = m();
        Objects.requireNonNull(bt1VarM);
        bt1VarM.registerReceiver(this.Z0, intentFilter);
    }

    public final /* synthetic */ void a4(DevicePower devicePower) {
        LinearLayout linearLayout = this.z0;
        if (devicePower == null) {
            linearLayout.setVisibility(8);
            this.A0.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        this.A0.setVisibility(0);
        t3(devicePower.getLeftSidePower(), this.E0, this.f0, this.R0);
        t3(devicePower.getRightSidePower(), this.F0, this.g0, this.S0);
        t3(devicePower.getCasePower(), this.G0, this.h0, this.T0);
    }

    public final /* synthetic */ void b4(DeviceProfile deviceProfile) {
        if (deviceProfile != null) {
            String str = String.format("0x%04X", Integer.valueOf(deviceProfile.getCid().intValue() & 65535));
            String str2 = String.format("0x%04X", Integer.valueOf(deviceProfile.getBid().intValue() & 65535));
            String str3 = String.format("0x%04X", Integer.valueOf(deviceProfile.getPid().intValue() & 65535));
            if ("0x5200".equals(str3) || "0x520B".equals(str3)) {
                this.C0.setVisibility(8);
            } else {
                this.C0.setVisibility(0);
            }
            String strD = new nw3().d();
            if (TextUtils.isEmpty(strD)) {
                strD = null;
            }
            W4(str, str2, str3, strD, fy1.c);
        }
    }

    public final /* synthetic */ void c4(boolean z) {
        this.n0.setOn(z);
    }

    public final /* synthetic */ void d4(Integer num) {
        boolean z = false;
        if (num != null && num.intValue() == 1) {
            z = true;
        }
        new Handler().postDelayed(new a32(this, z), 200L);
    }

    public final void d5() {
        GestureSpecificRequest gestureSpecificRequest = new GestureSpecificRequest((byte) 1);
        us.m(gestureSpecificRequest);
        fy1.L = 1;
        this.i1.postDelayed(new y22(this, gestureSpecificRequest), 2000L);
    }

    public final /* synthetic */ void e4(View view) {
        this.I0.setVisibility(8);
        xg4.f().L(null);
    }

    public final /* synthetic */ void f4(View view) {
        i5();
    }

    public final void f5() {
        this.j1.w(true);
        this.j1.v(ej2.k());
        this.j1.x(ej2.l());
    }

    public final /* synthetic */ void g4(View view) {
        j5();
    }

    public final void g5() {
        this.j1.v(ej2.g());
        this.j1.x(ej2.h());
    }

    public final /* synthetic */ void h4(View view) {
        K1(new Intent((Context) m(), (Class<?>) EffectActivity.class));
    }

    public final void h5() {
        sl0 sl0Var = new sl0(m(), this.f1);
        this.h1 = sl0Var;
        sl0Var.r(m());
    }

    public final /* synthetic */ void i4(View view) {
        K1(new Intent((Context) m(), (Class<?>) TouchIcActivity.class));
    }

    public final void i5() {
        if (fy1.e == null) {
            r05.f(v1(), W(R$string.s));
        } else {
            u3();
        }
    }

    public final /* synthetic */ void j4(View view) {
        fj3.h().q();
        T4(AiMeetingListActivity.class);
    }

    public final void j5() {
        K1(new Intent((Context) m(), (Class<?>) DeviceListActivity.class));
    }

    public final /* synthetic */ void k4(View view) {
        k5();
    }

    public final void k5() {
        b5();
        A3();
        DeviceProfile deviceProfile = (DeviceProfile) DeviceInfoRepository.getInstance().getDeviceProfile().e();
        if (deviceProfile != null) {
            String str = String.format("0x%04X", Integer.valueOf(deviceProfile.getPid().intValue() & 65535));
            if ("0x5200".equals(str) || "0x520B".equals(str)) {
                l5(1);
                return;
            }
        }
        View viewInflate = F().inflate(R$layout.s0, (ViewGroup) null);
        Activity activityM = m();
        Objects.requireNonNull(activityM);
        mm0 mm0Var = new mm0(activityM, viewInflate);
        ((ImageView) viewInflate.findViewById(R$id.A)).setOnClickListener(new n22(mm0Var));
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R$id.o3);
        linearLayout.setOnClickListener(new o22(this, mm0Var));
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R$id.p3);
        linearLayout2.setOnClickListener(new p22(this, mm0Var));
        mm0Var.show();
        if (!ol3.a() && this.Q0 == null) {
            nl3 nl3Var = new nl3(m());
            this.Q0 = nl3Var;
            nl3Var.m(0);
            this.Q0.l(new q22(this, mm0Var));
            linearLayout.post(new s22(this, linearLayout, linearLayout2));
        }
    }

    public final /* synthetic */ void l4(View view) {
        fj3.h().q();
        T4(CallTranslateActivity.class);
    }

    public final void l5(int i) {
        fj3.h().q();
        DeviceProfile deviceProfile = (DeviceProfile) DeviceInfoRepository.getInstance().getDeviceProfile().e();
        if (deviceProfile != null && "0x1020".equals(String.format("0x%04X", Integer.valueOf(deviceProfile.getPid().intValue() & 65535)))) {
            us.m(new GestureDisabledRequest((byte) 0));
        }
        Intent intent = new Intent((Context) m(), (Class<?>) FaceToFaceActivity.class);
        intent.putExtra(RtspHeaders$Values.MODE, i);
        intent.putExtra("left", ej2.T());
        intent.putExtra("right", ej2.q());
        K1(intent);
    }

    public final /* synthetic */ void m4(View view) {
        fj3.h().q();
        T4(CallInitActivity.class);
    }

    public final void m5() {
        BleServices.g0();
        d5();
        E3();
    }

    public final /* synthetic */ void n4(View view) {
        fj3.h().q();
        T4(SimultaneousActivity.class);
    }

    public final void n5() {
        nw3 nw3Var = new nw3();
        if (fy1.a || fy1.c != null) {
            if (nw3Var.d().equals("")) {
                return;
            }
            nw3Var.d();
            DeviceInfoRepository.getInstance().updateDeviceName(nw3Var.d());
            if (nw3Var.c().equals("")) {
                U4();
            } else {
                DeviceInfoRepository.getInstance().updateModelUrl(nw3Var.c());
            }
            DeviceInfoRepository.getInstance().updateLinkState(Boolean.valueOf(fy1.a));
            return;
        }
        if (!nw3Var.d().equals("")) {
            DeviceInfoRepository.getInstance().updateDeviceName(nw3Var.d());
            if (nw3Var.c().equals("")) {
                U4();
            } else {
                DeviceInfoRepository.getInstance().updateModelUrl(nw3Var.c());
            }
            DeviceInfoRepository.getInstance().updateLinkState(Boolean.valueOf(fy1.a));
            return;
        }
        if (DeviceInfoRepository.getInstance().getModelUrl().e() == null) {
            U4();
        }
        if (DeviceInfoRepository.getInstance().getDeviceName().e() == null) {
            DeviceInfoRepository.getInstance().updateDeviceName("BITDYNAMIC");
            new nw3().u("");
            U4();
        }
        DeviceInfoRepository.getInstance().updateLinkState(Boolean.valueOf(fy1.a));
    }

    public final /* synthetic */ void o4(View view) {
        fj3.h().q();
        T4(PhotoTranslationActivity.class);
    }

    public final void o5(boolean z) {
        if (z) {
            this.k0.setVisibility(8);
            this.D0.setVisibility(0);
        } else {
            this.D0.setVisibility(8);
            this.k0.setVisibility(0);
        }
    }

    @mp4(threadMode = ThreadMode.MAIN)
    public void onBluetoothConnectEvent(BluetoothConnectEvent bluetoothConnectEvent) {
        if (bluetoothConnectEvent.getType() != 4) {
            if (bluetoothConnectEvent.getType() == 0) {
                fy1.s = false;
                DeviceInfoRepository.getInstance().updateLinkState(Boolean.FALSE);
                return;
            }
            return;
        }
        DeviceInfoRepository.getInstance().updateLinkState(Boolean.TRUE);
        String name = bluetoothConnectEvent.getName();
        String address = bluetoothConnectEvent.getAddress();
        String str = (String) DeviceInfoRepository.getInstance().getDeviceName().e();
        if (address != null && !TextUtils.isEmpty(name) && !name.equals(str)) {
            DeviceInfoRepository.getInstance().updateDeviceName(name);
            this.N0.u(null);
            V4(name, address);
        }
        if (!TextUtils.isEmpty(address)) {
            this.N0.q();
            q5();
        }
        a aVar = this.M0;
        if (aVar != null) {
            aVar.dismiss();
            this.M0 = null;
        }
    }

    @mp4(threadMode = ThreadMode.MAIN)
    public void onDeviceInfoEvent(DeviceInfoEvent deviceInfoEvent) {
        if (deviceInfoEvent.getLinkState() != -1) {
            DeviceInfoRepository.getInstance().updateLinkState(Boolean.valueOf(deviceInfoEvent.getLinkState() == 1));
        }
    }

    @mp4(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(jx2 jx2Var) {
        if (jx2Var.b() == 0) {
            if (fy1.a) {
                return;
            }
            w3();
        } else if (jx2Var.b() == 7) {
            fy1.a = false;
            fy1.s = false;
            DeviceInfoRepository.getInstance().updateLinkState(Boolean.FALSE);
            DeviceInfoRepository.getInstance().updateDevicePower(null);
        }
    }

    public final /* synthetic */ void p4(View view) {
        K1(new Intent((Context) m(), (Class<?>) AMapLiteActivity.class));
    }

    public final void p5() {
        sl0 sl0Var = new sl0(m(), this.f1);
        this.h1 = sl0Var;
        sl0Var.p(1);
        this.h1.r(m());
    }

    public final /* synthetic */ void q4(View view) {
        this.W0.setOn(true);
        this.k1 = true;
        s5();
    }

    public final void q5() {
        nw3 nw3Var = this.N0;
        r5(nw3Var.f(nw3Var.e()));
    }

    public final void r3(AdvertisingModel advertisingModel) {
        try {
            String advertisingLink = advertisingModel.getAdvertisingLink();
            if (TextUtils.isEmpty(advertisingLink)) {
                return;
            }
            if (!"10".equals(advertisingModel.getLinkType())) {
                if ("20".equals(advertisingModel.getLinkType()) && "20".equals(advertisingLink)) {
                    if (!TextUtils.isEmpty(advertisingModel.getAdvertisingId())) {
                        this.Y0.b(advertisingModel.getAdvertisingId(), 2);
                    }
                    if (m() == null) {
                        return;
                    }
                    K1(new Intent((Context) m(), (Class<?>) WarrantyServiceActivity.class));
                    return;
                }
                return;
            }
            try {
                if (!TextUtils.isEmpty(advertisingModel.getAdvertisingId())) {
                    this.Y0.b(advertisingModel.getAdvertisingId(), 2);
                }
                if (!advertisingLink.startsWith("http://") && !advertisingLink.startsWith("https://")) {
                    advertisingLink = "http://".concat(advertisingLink);
                }
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(advertisingLink));
                intent.setFlags(268435456);
                K1(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final /* synthetic */ void r4(View view) {
        boolean z = !this.W0.e();
        this.W0.setOn(z);
        y3(z);
    }

    public final void r5(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.l0;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            this.l0.setText(str);
        }
    }

    public final void s3() {
        try {
            bt1 bt1VarM = m();
            Objects.requireNonNull(bt1VarM);
            AudioManager audioManager = (AudioManager) bt1VarM.getSystemService(AudioManager.class);
            audioManager.setMode(3);
            if (audioManager.isBluetoothScoAvailableOffCall()) {
                audioManager.startBluetoothSco();
                audioManager.setBluetoothScoOn(true);
            }
            audioManager.isBluetoothScoOn();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void s4(boolean z) {
        y3(z);
    }

    public final void s5() {
        if (m() == null) {
            return;
        }
        fj3.h().q();
        if (!Settings.canDrawOverlays(m())) {
            ar3.C(m(), new x22(this));
        } else {
            m5();
            h5();
        }
    }

    public final void t3(DeviceComponentPower deviceComponentPower, LinearLayout linearLayout, TextView textView, ImageView imageView) {
        if (deviceComponentPower == null) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        int powerLevel = deviceComponentPower.getPowerLevel();
        textView.setText(String.format("%d%%", Integer.valueOf(powerLevel)));
        if (powerLevel > 75) {
            imageView.setImageResource(R$mipmap.H);
            return;
        }
        if (powerLevel > 50) {
            imageView.setImageResource(R$mipmap.L);
            return;
        }
        if (powerLevel > 25) {
            imageView.setImageResource(R$mipmap.K);
        } else if (powerLevel > 0) {
            imageView.setImageResource(R$mipmap.J);
        } else {
            imageView.setImageResource(R$mipmap.I);
        }
    }

    public final /* synthetic */ void t4(View view) {
        T4(HelpSupportActivity.class);
    }

    public final void t5() {
        if (!this.X0.e()) {
            this.X0.setOn(true);
        }
        v5();
        BleServices.g0();
        this.j1 = new x34(m());
        f5();
        this.j1.C();
        s3();
    }

    public final /* synthetic */ void u4(View view) {
        T4(MoreTranslateActivity.class);
    }

    public final void u5() {
        if (m() == null) {
            return;
        }
        fj3.h().q();
        if (!Settings.canDrawOverlays(m())) {
            ar3.C(m(), new z22(this));
        } else {
            t5();
            p5();
        }
    }

    public final void v3(View view) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getLayoutParams().height, 0);
        valueAnimatorOfInt.addUpdateListener(new l32(this, view));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
    }

    public final /* synthetic */ void v4(View view) {
        this.l1 = true;
        u5();
    }

    public final void w3() {
        try {
            if (ar3.p(m())) {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                this.K0 = defaultAdapter;
                defaultAdapter.getProfileProxy(m(), this.d1, 2);
                this.K0.getProfileProxy(m(), this.d1, 1);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final /* synthetic */ void w4(View view) {
        boolean z = !this.X0.e();
        this.X0.setOn(z);
        z3(z);
    }

    public final void w5(View view, View view2) {
        ImageView imageView = (ImageView) view2.findViewById(R$id.M0);
        imageView.startAnimation(AnimationUtils.loadAnimation(m(), R$anim.a));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getLayoutParams().height, 80);
        valueAnimatorOfInt.addUpdateListener(new i32(this, view));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
        x3();
        view.postDelayed(new j32(this, imageView, view), 2000L);
    }

    public View x0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.v0, viewGroup, false);
        this.P0 = (xg4) new w(this).b(xg4.class);
        this.O0 = (rz0) new w(v1()).b(rz0.class);
        F3(viewInflate);
        l91.c().p(this);
        D3();
        Y4();
        C3();
        Z4();
        return viewInflate;
    }

    public final void x3() {
        try {
            if (fy1.s && !us.d) {
                if (us.f != null) {
                    us.m(new DeviceInfoRequest((byte) -1));
                    return;
                } else {
                    us.j();
                    new Handler(Looper.getMainLooper()).postDelayed(new m32(), 500L);
                    return;
                }
            }
            if (!ar3.p(m())) {
                ar3.z(m());
                return;
            }
            if (!fy1.s) {
                w3();
                return;
            }
            String str = (String) DeviceInfoRepository.getInstance().getDeviceName().e();
            if (!TextUtils.isEmpty(fy1.c)) {
                V4(str, fy1.c);
            }
            us.m(new DeviceInfoRequest((byte) -1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void x4(boolean z) {
        z3(z);
    }

    public final void x5() {
        us.l(0);
        y5();
        ug2 ug2Var = us.g;
        if (ug2Var != null) {
            ug2Var.o();
            us.g.p();
            us.g = null;
        }
    }

    public void y0() {
        super.y0();
        l91.c().r(this);
        bt1 bt1VarM = m();
        Objects.requireNonNull(bt1VarM);
        bt1VarM.unregisterReceiver(this.Z0);
    }

    public final void y3(boolean z) {
        try {
            if (!z) {
                A3();
                return;
            }
            this.k1 = false;
            if (m() == null) {
                return;
            }
            fj3.h().q();
            if (Settings.canDrawOverlays(m())) {
                m5();
            } else {
                ar3.C(m(), new u22(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void y4() {
        com.bumptech.glide.a.u(m()).r(Integer.valueOf(R$drawable.i)).y0(this.q0);
    }

    public final void y5() {
        BleServices.D();
        x34 x34Var = this.j1;
        if (x34Var != null) {
            x34Var.G();
            this.j1.F();
            this.j1 = null;
        }
    }

    public final void z3(boolean z) {
        try {
            if (!z) {
                x5();
                return;
            }
            this.l1 = false;
            if (m() == null) {
                return;
            }
            fj3.h().q();
            if (Settings.canDrawOverlays(m())) {
                t5();
            } else {
                ar3.C(m(), new t22(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void z4() {
        B3();
        if (fy1.a || fy1.b) {
            return;
        }
        w3();
    }

    public final void z5(View view, int i) {
        ViewGroup$LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }
}
