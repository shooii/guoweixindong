package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothProfile.ServiceListener;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter.Builder;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.bluetooth.le.ScanSettings.Builder;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelUuid;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.a;
import com.bluetrum.devicemanager.eventbus.BluetoothConnectEvent;
import com.bluetrum.devicemanager.models.DeviceBeacon;
import com.bluetrum.utils.BluetoothUtils;
import defpackage.ar3;
import defpackage.fy1;
import defpackage.g85;
import defpackage.k01;
import defpackage.l91;
import defpackage.m42;
import defpackage.mp4;
import defpackage.my0;
import defpackage.ny0;
import defpackage.oo;
import defpackage.oy0;
import defpackage.p11;
import defpackage.py0;
import defpackage.qy0;
import defpackage.ry0;
import defpackage.sy0;
import defpackage.ty0;
import defpackage.us;
import defpackage.uy0;
import defpackage.vy0;
import defpackage.wy0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.model.Device;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceAddActivity extends oo {
    public ListView F;
    public ImageView G;
    public View H;
    public ScrollView I;
    public TextView J;
    public LinearLayout K;
    public FrameLayout L;
    public k01 M;
    public RotateAnimation R;
    public q94 S;
    public m42 U;
    public BluetoothAdapter Z;
    public d3 c0;
    public BluetoothLeScanner d0;
    public BluetoothGatt h0;
    public boolean N = false;
    public boolean O = false;
    public Map P = new HashMap();
    public Handler Q = new Handler();
    public a T = null;
    public Map V = null;
    public List W = new ArrayList();
    public List X = new ArrayList();
    public BroadcastReceiver Y = new DeviceAddActivity$b(this);
    public ScanCallback e0 = new DeviceAddActivity$d(this);
    public BluetoothDevice f0 = null;
    public BluetoothProfile.ServiceListener g0 = new DeviceAddActivity$e(this);
    public final BluetoothGattCallback i0 = new DeviceAddActivity$f(this);
    public List j0 = new ArrayList();

    public static /* synthetic */ void J0(DeviceAddActivity deviceAddActivity, View view) {
        deviceAddActivity.o1(view);
    }

    public static /* synthetic */ void K0(DeviceAddActivity deviceAddActivity, AdapterView adapterView, View view, int i, long j) {
        deviceAddActivity.q1(adapterView, view, i, j);
    }

    public static /* synthetic */ void L0(DeviceAddActivity deviceAddActivity, int i) {
        deviceAddActivity.s1(i);
    }

    public static /* synthetic */ void M0(DeviceAddActivity deviceAddActivity) {
        deviceAddActivity.u1();
    }

    public static /* synthetic */ void N0() {
        new m42().I();
    }

    public static /* synthetic */ void O0(DeviceAddActivity deviceAddActivity, BluetoothDevice bluetoothDevice) {
        deviceAddActivity.l1(bluetoothDevice);
    }

    public static /* synthetic */ void P0(DeviceAddActivity deviceAddActivity, View view) {
        deviceAddActivity.t1(view);
    }

    public static /* synthetic */ void Q0(DeviceAddActivity deviceAddActivity) {
        deviceAddActivity.r1();
    }

    public static /* synthetic */ void R0(DeviceAddActivity deviceAddActivity, v2 v2Var) {
        deviceAddActivity.n1(v2Var);
    }

    public static /* synthetic */ void S0(DeviceAddActivity deviceAddActivity) {
        deviceAddActivity.m1();
    }

    public static /* synthetic */ void T0(DeviceAddActivity deviceAddActivity, View view) {
        deviceAddActivity.p1(view);
    }

    public static /* bridge */ /* synthetic */ k01 U0(DeviceAddActivity deviceAddActivity) {
        return deviceAddActivity.M;
    }

    public static /* bridge */ /* synthetic */ List V0(DeviceAddActivity deviceAddActivity) {
        return deviceAddActivity.W;
    }

    public static /* bridge */ /* synthetic */ Map W0(DeviceAddActivity deviceAddActivity) {
        return deviceAddActivity.P;
    }

    public static /* bridge */ /* synthetic */ List X0(DeviceAddActivity deviceAddActivity) {
        return deviceAddActivity.X;
    }

    public static /* bridge */ /* synthetic */ m42 Y0(DeviceAddActivity deviceAddActivity) {
        return deviceAddActivity.U;
    }

    public static /* bridge */ /* synthetic */ Map Z0(DeviceAddActivity deviceAddActivity) {
        return deviceAddActivity.V;
    }

    public static /* bridge */ /* synthetic */ void a1(DeviceAddActivity deviceAddActivity, BluetoothDevice bluetoothDevice) {
        deviceAddActivity.f1(bluetoothDevice);
    }

    public static /* bridge */ /* synthetic */ void b1(DeviceAddActivity deviceAddActivity, String str, String str2) {
        deviceAddActivity.h1(str, str2);
    }

    public static /* bridge */ /* synthetic */ void c1(DeviceAddActivity deviceAddActivity, String str, String str2) {
        deviceAddActivity.w1(str, str2);
    }

    public static /* bridge */ /* synthetic */ void d1(DeviceAddActivity deviceAddActivity) {
        deviceAddActivity.y1();
    }

    public static /* bridge */ /* synthetic */ void e1(DeviceAddActivity deviceAddActivity, ScanResult scanResult) {
        deviceAddActivity.E1(scanResult);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void k1() {
        this.K = (LinearLayout) findViewById(R.id.k3);
        this.L = (FrameLayout) findViewById(R.id.C);
        this.H = findViewById(R.id.w9);
        ImageView imageView = (ImageView) findViewById(R.id.e);
        this.G = imageView;
        imageView.setOnClickListener(new py0(this));
        this.F = (ListView) findViewById(R.id.l5);
        k01 k01Var = new k01(this, 0);
        this.M = k01Var;
        this.F.setAdapter((ListAdapter) k01Var);
        this.F.setOnItemClickListener(new qy0(this));
        this.M.k(new ry0(this));
        this.L.setOnClickListener(new sy0(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void p1(View view) {
        finish();
    }

    private /* synthetic */ void t1(View view) {
        z1();
    }

    private void y1() {
        new Thread(new ny0()).start();
    }

    public final void A1() {
        if (this.N) {
            this.K.setVisibility(8);
            this.I.setVisibility(0);
        } else {
            this.I.setVisibility(8);
            this.K.setVisibility(0);
        }
    }

    public final void B1() {
        BluetoothLeScanner bluetoothLeScanner = this.Z.getBluetoothLeScanner();
        this.d0 = bluetoothLeScanner;
        if (bluetoothLeScanner != null) {
            try {
                ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(2).build();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ScanFilter.Builder().setServiceUuid(ParcelUuid.fromString("0000fdb3-0000-1000-8000-00805f9b34fb")).build());
                this.d0.startScan(arrayList, scanSettingsBuild, this.e0);
            } catch (Exception e) {
                Log.w("AABB", "扫描蓝牙设备异常: " + e.getMessage());
            }
        }
    }

    public final void C1() {
        if (this.R == null) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.R = rotateAnimation;
            rotateAnimation.setDuration(3000L);
            this.R.setRepeatCount(-1);
            this.R.setInterpolator(new LinearInterpolator());
        }
        this.H.startAnimation(this.R);
        this.Q.postDelayed(new uy0(this), 30000L);
    }

    public final void D1() {
        try {
            BluetoothLeScanner bluetoothLeScanner = this.d0;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(this.e0);
            }
            if (this.Z.isDiscovering()) {
                this.Z.cancelDiscovery();
            }
        } catch (Exception e) {
            Log.w("AABB", "停止扫描蓝牙设备异常: " + e.getMessage());
        }
    }

    public final void E1(ScanResult scanResult) {
        DeviceBeacon deviceBeacon;
        ScanRecord scanRecord = scanResult.getScanRecord();
        if (scanRecord != null) {
            byte[] manufacturerSpecificData = scanRecord.getManufacturerSpecificData(1602);
            if (DeviceBeacon.isDeviceBeacon(manufacturerSpecificData) && (deviceBeacon = DeviceBeacon.getDeviceBeacon(manufacturerSpecificData)) != null && deviceBeacon.getAgentId() == 0) {
                scanRecord.getServiceUuids();
                String address = scanResult.getDevice().getAddress();
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(manufacturerSpecificData).order(ByteOrder.LITTLE_ENDIAN);
                byteBufferOrder.get(new byte[3]);
                byte[] bArr = new byte[6];
                byteBufferOrder.get(bArr);
                g85.d(bArr);
                String addressStringFromByte = BluetoothUtils.getAddressStringFromByte(bArr);
                Device device = new Device();
                device.name = scanResult.getDevice().getName();
                device.bleAddress = scanResult.getDevice().getAddress();
                device.address = addressStringFromByte;
                if (this.P.containsKey(addressStringFromByte)) {
                    return;
                }
                device.toString();
                device.bluetoothDevice = scanResult.getDevice();
                this.P.put(device.address, device);
                this.M.d(new ArrayList(this.P.values()));
                this.M.notifyDataSetChanged();
                if (address.equals("41:42:E8:01:CF:26")) {
                    this.f0 = scanResult.getDevice();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f1(BluetoothDevice bluetoothDevice) {
        BluetoothGatt bluetoothGatt = this.h0;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
            this.h0.close();
            this.h0 = null;
        }
        runOnUiThread(new vy0(this, bluetoothDevice));
    }

    public final void g1() {
        if (this.Z == null) {
            this.Z = BluetoothAdapter.getDefaultAdapter();
        }
        new Handler().postDelayed(new my0(this), 500L);
    }

    public final void h1(String str, String str2) {
        Map map = this.V;
        if (map == null) {
            this.V = new HashMap();
        } else {
            map.clear();
        }
        m42 m42Var = new m42();
        this.U = m42Var;
        m42Var.C(new DeviceAddActivity$a(this, str2, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1() {
        BluetoothAdapter defaultAdapter = this.Z;
        if (defaultAdapter == null) {
            defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            this.Z = defaultAdapter;
        }
        if (defaultAdapter == null) {
            Toast.makeText((Context) this, (CharSequence) "设备不支持蓝牙", 0).show();
            return;
        }
        if (this.c0 == null) {
            this.c0 = V(new c3(), new ty0(this));
        }
        v1();
    }

    public final void j1() {
        this.I = (ScrollView) findViewById(R.id.A9);
        this.J = (TextView) findViewById(R.id.s8);
        A1();
        this.J.setOnClickListener(new oy0(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void l1(BluetoothDevice bluetoothDevice) {
        BluetoothGatt bluetoothGattConnectGatt = bluetoothDevice.connectGatt(this, false, this.i0);
        this.h0 = bluetoothGattConnectGatt;
        bluetoothGattConnectGatt.requestConnectionPriority(1);
        if (bluetoothDevice.getBondState() != 12) {
            bluetoothDevice.createBond();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void m1() {
        this.Z.getProfileProxy(this, this.g0, 2);
    }

    public final /* synthetic */ void n1(v2 v2Var) {
        if (v2Var.b() == -1) {
            v1();
        }
    }

    public final /* synthetic */ void o1(View view) {
        z1();
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        F0();
        setContentView(R.layout.p);
        h1(null, null);
        this.O = false;
        k1();
        j1();
        z1();
        x1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        this.Q.removeCallbacksAndMessages(null);
        D1();
        unregisterReceiver(this.Y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @mp4(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(BluetoothConnectEvent bluetoothConnectEvent) {
        if (bluetoothConnectEvent.getType() == 4 && this.O) {
            fy1.a = true;
            fy1.g = true;
            a aVar = this.T;
            if (aVar != null) {
                aVar.dismiss();
                this.T = null;
            }
            finish();
        }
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
    public final /* synthetic */ void q1(AdapterView adapterView, View view, int i, long j) {
        if (((Device) this.M.getItem(i)).state == 1) {
            boolean z = fy1.a;
            finish();
        }
    }

    public final /* synthetic */ void r1() {
        a aVar = this.T;
        if (aVar != null) {
            aVar.dismiss();
            this.T = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void s1(int i) {
        Device device = (Device) this.M.getItem(i);
        device.toString();
        a aVarE = p11.e(this);
        this.T = aVarE;
        aVarE.show();
        new Handler().postDelayed(new wy0(this), 5000L);
        BluetoothLeScanner bluetoothLeScanner = this.d0;
        if (bluetoothLeScanner != null) {
            bluetoothLeScanner.stopScan(this.e0);
        }
        BluetoothDevice bluetoothDevice = device.bluetoothDevice;
        if (bluetoothDevice != null) {
            us.e(bluetoothDevice);
        }
    }

    public final /* synthetic */ void u1() {
        RotateAnimation rotateAnimation = this.R;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
        }
        D1();
        if (this.P.size() == 0) {
            this.N = true;
            A1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v1() {
        try {
            if (!this.Z.isEnabled()) {
                this.c0.a(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
                return;
            }
            if (Build.VERSION.SDK_INT >= 31) {
                if (!ar3.p(this)) {
                    ar3.z(this);
                    return;
                }
            } else if (!ar3.r(this)) {
                ar3.y(this);
                return;
            }
            B1();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void w1(String str, String str2) {
        new m42().B(null, null, null, str, str2, new DeviceAddActivity$c(this, str, str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x1() {
        IntentFilter intentFilter = new IntentFilter("android.bluetooth.device.action.FOUND");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        int i = Build.VERSION.SDK_INT;
        BroadcastReceiver broadcastReceiver = this.Y;
        if (i >= 33) {
            registerReceiver(broadcastReceiver, intentFilter, 4);
        } else {
            registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z1() {
        try {
            this.S = q94.a(this);
            this.N = false;
            A1();
            i1();
            C1();
            g1();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
