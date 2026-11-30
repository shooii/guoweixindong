package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothAdapter.LeScanCallback;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.le.ScanCallback;
import android.content.Context;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.a;
import com.umeng.analytics.MobclickAgent;
import defpackage.a95;
import defpackage.aq2;
import defpackage.ar3;
import defpackage.as3;
import defpackage.bq2;
import defpackage.ci5;
import defpackage.cq2;
import defpackage.dq2;
import defpackage.eq2;
import defpackage.fq2;
import defpackage.fy1;
import defpackage.gj2;
import defpackage.gq2;
import defpackage.hj4;
import defpackage.hq2;
import defpackage.iq2;
import defpackage.jq2;
import defpackage.jx2;
import defpackage.kq2;
import defpackage.l91;
import defpackage.lq2;
import defpackage.lq3;
import defpackage.m42;
import defpackage.m7;
import defpackage.mn0;
import defpackage.mp4;
import defpackage.mq2;
import defpackage.n;
import defpackage.nd2;
import defpackage.nq2;
import defpackage.nw3;
import defpackage.oo;
import defpackage.oq2;
import defpackage.p11;
import defpackage.p91;
import defpackage.pq2;
import defpackage.pw3;
import defpackage.qq2;
import defpackage.rq2;
import defpackage.sq2;
import defpackage.t32;
import defpackage.tq2;
import defpackage.wm2;
import defpackage.xg4;
import defpackage.z05;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.bitdynamic.bitdynamicapp.BleServices;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.drawable;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.raw;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MainActivity extends oo implements LocationListener {
    public static MainActivity j0;
    public ImageView F;
    public ImageView G;
    public ImageView H;
    public ImageView I;
    public TextView J;
    public TextView K;
    public TextView L;
    public TextView M;
    public ws1 N;
    public ws1 O;
    public ws1 P;
    public ws1 Q;
    public a S;
    public d3 V;
    public BluetoothAdapter W;
    public d3 X;
    public BluetoothGatt c0;
    public LocationManager h0;
    public final Handler R = new Handler(Looper.getMainLooper());
    public final m42 T = new m42();
    public int U = 0;
    public String Y = null;
    public ScanCallback Z = new MainActivity$c(this);
    public int d0 = 0;
    public final BluetoothGattCallback e0 = new MainActivity$d(this);
    public List f0 = new ArrayList();
    public BluetoothAdapter.LeScanCallback g0 = new aq2(this);
    public AudioManager i0 = null;

    private void H1() {
        if (this.W.isEnabled()) {
            p91.d();
        } else {
            this.X.a(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
        }
    }

    public static void I1(boolean z) {
        MainActivity mainActivity = j0;
        if (mainActivity != null) {
            mainActivity.j1(z);
        }
    }

    public static /* synthetic */ void J0(MainActivity mainActivity, BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        mainActivity.w1(bluetoothDevice, i, bArr);
    }

    public static /* synthetic */ void K0(MainActivity mainActivity, Boolean bool) {
        mainActivity.x1(bool);
    }

    private void K1() {
        this.V = V(new c3(), new cq2(this));
    }

    public static /* synthetic */ void L0(MainActivity mainActivity, v2 v2Var) {
        mainActivity.F1(v2Var);
    }

    public static /* synthetic */ void M0(MainActivity mainActivity) {
        mainActivity.G1();
    }

    public static /* synthetic */ void N0(MainActivity mainActivity, v2 v2Var) {
        mainActivity.E1(v2Var);
    }

    public static /* synthetic */ void O0(MainActivity mainActivity, Location location) {
        mainActivity.D1(location);
    }

    public static /* synthetic */ void P0(MainActivity mainActivity, View view) {
        mainActivity.s1(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void P1(int i) {
        fy1.j = i;
        du1 du1VarM = c0().m();
        l1();
        if (i == R.id.Q2) {
            this.J.setTextColor(getResources().getColor(R.color.j));
            this.F.setImageResource(R.mipmap.y);
            ws1 t32Var = this.N;
            if (t32Var == null) {
                t32Var = new t32();
                this.N = t32Var;
            }
            du1VarM.p(R.id.D, t32Var, "HomeFragment");
        } else if (i == R.id.P2) {
            this.K.setTextColor(getResources().getColor(R.color.j));
            this.G.setImageResource(R.mipmap.b0);
            ws1 nVar = this.O;
            if (nVar == null) {
                nVar = new n();
                this.O = nVar;
            }
            du1VarM.p(R.id.D, nVar, "AIFragment");
        } else if (i == R.id.R2) {
            this.L.setTextColor(getResources().getColor(R.color.j));
            this.H.setImageResource(R.mipmap.e0);
            ws1 as3Var = this.P;
            if (as3Var == null) {
                as3Var = new as3();
                this.P = as3Var;
            }
            du1VarM.p(R.id.D, as3Var, "PersionalFragment");
        } else if (i == R.id.S2) {
            this.M.setTextColor(getColor(R.color.j));
            this.I.setImageResource(R.drawable.C);
            ws1 hj4Var = this.Q;
            if (hj4Var == null) {
                hj4Var = new hj4();
                this.Q = hj4Var;
            }
            du1VarM.p(R.id.D, hj4Var, "SleepFragment");
        }
        du1VarM.g();
    }

    public static /* synthetic */ void Q0(MainActivity mainActivity, Boolean bool) {
        mainActivity.B1(bool);
    }

    public static /* synthetic */ void R0(MainActivity mainActivity, String str) {
        mainActivity.q1(str);
    }

    public static /* synthetic */ void S0(MainActivity mainActivity, View view) {
        mainActivity.A1(view);
    }

    public static /* synthetic */ void T0(MainActivity mainActivity, Boolean bool) {
        mainActivity.z1(bool);
    }

    public static /* synthetic */ void U0(MainActivity mainActivity, BluetoothDevice bluetoothDevice) {
        mainActivity.v1(bluetoothDevice);
    }

    public static /* synthetic */ void V0(MainActivity mainActivity, View view) {
        mainActivity.r1(view);
    }

    public static /* synthetic */ void W0(MainActivity mainActivity, BluetoothDevice bluetoothDevice) {
        mainActivity.o1(bluetoothDevice);
    }

    public static /* synthetic */ void X0(MainActivity mainActivity, BluetoothDevice bluetoothDevice) {
        mainActivity.n1(bluetoothDevice);
    }

    public static /* synthetic */ void Y0(MainActivity mainActivity, double d, double d2) {
        mainActivity.p1(d, d2);
    }

    public static /* synthetic */ void Z0(MainActivity mainActivity, View view) {
        mainActivity.u1(view);
    }

    public static /* synthetic */ void a1(MainActivity mainActivity) {
        mainActivity.C1();
    }

    public static /* synthetic */ void b1(MainActivity mainActivity, View view) {
        mainActivity.y1(view);
    }

    public static /* synthetic */ void c1(MainActivity mainActivity, View view) {
        mainActivity.t1(view);
    }

    public static /* bridge */ /* synthetic */ String d1(MainActivity mainActivity) {
        return mainActivity.Y;
    }

    public static /* bridge */ /* synthetic */ void e1(MainActivity mainActivity, String str) {
        mainActivity.Y = str;
    }

    public static /* bridge */ /* synthetic */ void f1(MainActivity mainActivity, BluetoothDevice bluetoothDevice) {
        mainActivity.g1(bluetoothDevice);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void k1() {
        if (pw3.u()) {
            startActivity(new Intent((Context) this, (Class<?>) DeviceGuideActivity.class));
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.W = defaultAdapter;
        if (defaultAdapter == null) {
            Toast.makeText((Context) this, (CharSequence) "设备不支持蓝牙", 0).show();
        } else {
            H1();
        }
    }

    private void m1() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.Q2);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.P2);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.R2);
        LinearLayout linearLayout4 = (LinearLayout) findViewById(R.id.S2);
        this.F = (ImageView) findViewById(R.id.P);
        this.G = (ImageView) findViewById(R.id.O);
        this.H = (ImageView) findViewById(R.id.Q);
        this.I = (ImageView) findViewById(R.id.R);
        this.J = (TextView) findViewById(R.id.y6);
        this.K = (TextView) findViewById(R.id.x6);
        this.L = (TextView) findViewById(R.id.z6);
        this.M = (TextView) findViewById(R.id.A6);
        linearLayout.setOnClickListener(new qq2(this));
        linearLayout2.setOnClickListener(new rq2(this));
        linearLayout3.setOnClickListener(new sq2(this));
        linearLayout4.setOnClickListener(new tq2(this));
        P1(fy1.j);
    }

    public final /* synthetic */ void A1(View view) {
        a aVar = this.S;
        if (aVar != null) {
            aVar.dismiss();
            this.S = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void B1(Boolean bool) {
        if (bool != null) {
            try {
                if (bool.booleanValue()) {
                    if (this.S == null) {
                        a aVarF = p11.f(this, new bq2(this));
                        this.S = aVarF;
                        aVarF.show();
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        a aVar = this.S;
        if (aVar != null) {
            aVar.dismiss();
            this.S = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void C1() {
        this.T.s();
        SystemClock.sleep(200L);
        this.T.o();
        new ci5().c();
        new sv().a(getExternalFilesDir(Environment.DIRECTORY_PICTURES));
        new sv().a(new File(getExternalCacheDir(), "temp/images"));
        i1();
        SystemClock.sleep(200L);
        this.T.n();
        SystemClock.sleep(200L);
        this.T.t(new MainActivity$b(this));
        new nd2().d(this);
        new nd2().e();
        new nd2().a(this);
    }

    public final /* synthetic */ void D1(Location location) {
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        StringBuilder sb = new StringBuilder("纬度: ");
        sb.append(latitude);
        sb.append("\n经度: ");
        sb.append(longitude);
        h1(latitude, longitude);
        this.h0.removeUpdates(this);
    }

    public final /* synthetic */ void E1(v2 v2Var) {
        if (v2Var.b() == -1) {
            H1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void F1(v2 v2Var) {
        if (v2Var.b() == 0 && Settings.canDrawOverlays(this) && fy1.t != null) {
            O1();
        }
    }

    public final /* synthetic */ void G1() {
        N1(this.U < 3 ? "network" : "gps");
    }

    public final void J1() {
        this.X = V(new c3(), new fq2(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L1(String str) {
        try {
            LocationManager locationManager = (LocationManager) getSystemService("location");
            this.h0 = locationManager;
            if (locationManager.isProviderEnabled(str)) {
                this.h0.requestLocationUpdates(str, 3000L, 1.0f, this);
            }
        } catch (Exception e) {
            Log.e("AABB", "定位权限被拒绝: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M1() {
        if (Build.VERSION.SDK_INT < 31) {
            if (!ar3.r(this)) {
                if (lq3.d()) {
                    return;
                }
                ar3.y(this);
                return;
            } else {
                k1();
                if (ar3.r(this)) {
                    N1("network");
                    return;
                }
                return;
            }
        }
        if (!ar3.p(this)) {
            if (!lq3.b()) {
                ar3.z(this);
                return;
            } else {
                if (ar3.r(this)) {
                    N1("network");
                    return;
                }
                return;
            }
        }
        k1();
        if (ar3.r(this)) {
            N1("network");
        } else {
            if (lq3.d()) {
                return;
            }
            ar3.B(this);
        }
    }

    public final void N1(String str) {
        if (!fy1.k.equals("")) {
            this.U = 0;
            return;
        }
        L1(str);
        if (this.U < 6) {
            this.R.postDelayed(new gq2(this), 10000L);
        }
        this.U++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O1() {
        Intent intent = new Intent((Context) this, (Class<?>) BleServices.class);
        intent.setAction("ACTION_SHOW_FLOATING");
        startService(intent);
    }

    public final void Q1() {
        try {
            ws1 ws1Var = this.N;
            if (ws1Var != null) {
                ((t32) ws1Var).B3();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R1() {
        startActivity(new Intent((Context) this, (Class<?>) WarrantyServiceActivity.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g1(BluetoothDevice bluetoothDevice) {
        int i;
        if (mk0.a(this, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return;
        }
        runOnUiThread(new jq2(this, bluetoothDevice));
        if (this.c0 != null || (i = this.d0) >= 3) {
            return;
        }
        this.d0 = i + 1;
        new Handler().postDelayed(new kq2(this, bluetoothDevice), 2000L);
    }

    public final void h1(double d, double d2) {
        new Thread(new dq2(this, d, d2)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1() {
        String stringExtra = getIntent().getStringExtra("extra_inner_action");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        runOnUiThread(new hq2(this, stringExtra));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j1(boolean z) {
        AudioManager audioManager = this.i0;
        if (audioManager == null) {
            audioManager = (AudioManager) getSystemService("audio");
            this.i0 = audioManager;
        }
        double streamVolume = audioManager.getStreamVolume(3);
        double streamMaxVolume = ((double) this.i0.getStreamMaxVolume(3)) * 0.8d;
        if (streamVolume < streamMaxVolume) {
            this.i0.setStreamVolume(3, (int) streamMaxVolume, 0);
        }
        MediaPlayer.create((Context) this, z ? R.raw.c : R.raw.b).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l1() {
        this.J.setTextColor(getResources().getColor(R.color.k));
        this.K.setTextColor(getResources().getColor(R.color.k));
        this.L.setTextColor(getResources().getColor(R.color.k));
        this.M.setTextColor(getColor(R.color.k));
        this.F.setImageResource(R.mipmap.c0);
        this.G.setImageResource(R.mipmap.a0);
        this.H.setImageResource(R.mipmap.d0);
        this.I.setImageResource(R.drawable.o);
    }

    public final /* synthetic */ void n1(BluetoothDevice bluetoothDevice) {
        g1(bluetoothDevice);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void o1(BluetoothDevice bluetoothDevice) {
        this.c0 = bluetoothDevice.connectGatt(this, false, this.e0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        MyApplication.e(getApplicationContext());
        setContentView(R.layout.E);
        j0 = this;
        m1();
        xg4.f().j().h(this, new lq2(this));
        gj2.j(this);
        gj2.r();
        if (fy1.r) {
            MyApplication.c = wm2.a(getApplicationContext());
        } else {
            J1();
            M1();
            new a95().e();
            new a95().l(this);
        }
        xg4.f().m().h(this, new mq2(this));
        xg4.f().n().h(this, new nq2(this));
        new Thread(new oq2(this)).start();
        K1();
        new z05().d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        MobclickAgent.onKillProcess(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        new Handler(getMainLooper()).post(new pq2(this, location));
    }

    @mp4(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(jx2 jx2Var) {
        if (jx2Var.b() == 1) {
            k1();
            return;
        }
        if (jx2Var.b() != 2) {
            if (jx2Var.b() != 6 || jx2Var.a() == null) {
                return;
            }
            m7.d(jx2Var.a());
            return;
        }
        nw3 nw3Var = new nw3();
        int iK = nw3Var.k();
        new m42().O(nw3Var.m(), iK, nw3Var.l(), new MainActivity$a(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*bt1*/.onRequestPermissionsResult(i, strArr, iArr);
        int i2 = 0;
        if (i == 2007) {
            if (strArr.length > 0 && iArr.length > 0) {
                int length = iArr.length;
                while (true) {
                    if (i2 >= length) {
                        k1();
                        break;
                    } else {
                        if (iArr[i2] != 0) {
                            lq3.h(true);
                            break;
                        }
                        i2++;
                    }
                }
            }
            if (ar3.r(this)) {
                L1("network");
                return;
            } else {
                if (lq3.d()) {
                    return;
                }
                ar3.B(this);
                return;
            }
        }
        if (i == 2008) {
            if (strArr.length <= 0 || iArr.length <= 0) {
                return;
            }
            if ("android.permission.ACCESS_FINE_LOCATION".equals(strArr[0])) {
                if (iArr[0] != 0) {
                    lq3.j(true);
                } else {
                    if (Build.VERSION.SDK_INT < 31) {
                        k1();
                    }
                    L1("network");
                }
            }
            Q1();
            return;
        }
        if (i == 2006) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                lq3.i(true);
                return;
            }
            BluetoothDevice bluetoothDevice = fy1.e;
            if (bluetoothDevice != null) {
                fy1.f = bluetoothDevice;
                ea2 ea2Var = new ea2(this);
                ea2Var.h(DeviceActivateActivity.class);
                ea2Var.i(false);
                ea2Var.f();
            }
        }
    }

    public void onResume() {
        super/*bt1*/.onResume();
    }

    @Override // defpackage.oo
    public void onStart() {
        super.onStart();
        l91.c().p(this);
    }

    @Override // defpackage.oo
    public void onStop() {
        super.onStop();
        l91.c().r(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void p1(double d, double d2) {
        List<Address> fromLocation;
        try {
            if (!Geocoder.isPresent() || (fromLocation = new Geocoder(this, Locale.getDefault()).getFromLocation(d, d2, 1)) == null || fromLocation.isEmpty()) {
                new nw3().t("", d, d2);
            } else {
                Address address = fromLocation.get(0);
                String featureName = address.getFeatureName();
                fy1.D = address.getCountryCode();
                if (featureName != null) {
                    fy1.k = featureName;
                    new nw3().t(featureName, d, d2);
                    if (fy1.a) {
                        mn0.a().c(featureName);
                    }
                }
                if (!TextUtils.isEmpty(fy1.D)) {
                    gj2.p();
                    new m42().T(fy1.D, new MainActivity$e(this));
                }
            }
            if (fy1.a) {
                new nw3().q();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void q1(String str) {
        if ("inner_action_warranty".equals(str)) {
            R1();
        }
    }

    public final /* synthetic */ void r1(View view) {
        P1(R.id.Q2);
    }

    public final /* synthetic */ void s1(View view) {
        P1(R.id.P2);
    }

    public final /* synthetic */ void t1(View view) {
        P1(R.id.R2);
    }

    public final /* synthetic */ void u1(View view) {
        P1(R.id.S2);
    }

    public final /* synthetic */ void v1(BluetoothDevice bluetoothDevice) {
        if (this.f0.contains(bluetoothDevice) || bluetoothDevice.getName() == null) {
            return;
        }
        this.f0.add(bluetoothDevice);
        bluetoothDevice.getName();
        bluetoothDevice.getAddress();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void w1(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        runOnUiThread(new iq2(this, bluetoothDevice));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void x1(Boolean bool) {
        if (bool.booleanValue()) {
            xg4.f().J(false);
            xg4.f().G(false);
            Intent intent = getIntent();
            finish();
            startActivity(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void y1(View view) {
        this.V.a(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void z1(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        if (!Settings.canDrawOverlays(this)) {
            ar3.C(this, new eq2(this));
        } else if (fy1.t != null) {
            O1();
        }
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }
}
