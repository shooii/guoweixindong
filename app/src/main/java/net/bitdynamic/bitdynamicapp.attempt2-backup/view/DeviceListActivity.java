package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile.ServiceListener;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.a;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import defpackage.a01;
import defpackage.b01;
import defpackage.fy1;
import defpackage.k01;
import defpackage.m42;
import defpackage.nw3;
import defpackage.oo;
import defpackage.p11;
import defpackage.p91;
import defpackage.sz0;
import defpackage.tz0;
import defpackage.us;
import defpackage.uz0;
import defpackage.vz0;
import defpackage.wz0;
import defpackage.xg4;
import defpackage.xz0;
import defpackage.yz0;
import defpackage.zz0;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.db.AppDatabase;
import net.bitdynamic.bitdynamicapp.db.dao.DeviceDao;
import net.bitdynamic.bitdynamicapp.model.Device;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceListActivity extends oo {
    public ImageView F;
    public ImageView G;
    public k01 H;
    public ListView I;
    public BluetoothAdapter L;
    public BluetoothHeadset M;
    public a Q;
    public DeviceDao R;
    public boolean J = false;
    public boolean K = false;
    public List N = new ArrayList();
    public final List O = new ArrayList();
    public final Handler P = new Handler(Looper.getMainLooper());
    public final BluetoothProfile.ServiceListener S = new DeviceListActivity$d(this);

    public static /* synthetic */ void J0(DeviceListActivity deviceListActivity, int i, Device device) {
        deviceListActivity.o1(i, device);
    }

    public static /* synthetic */ void K0(DeviceListActivity deviceListActivity, View view) {
        deviceListActivity.i1(view);
    }

    public static /* synthetic */ void L0(DeviceListActivity deviceListActivity) {
        deviceListActivity.h1();
    }

    public static /* synthetic */ void M0(DeviceListActivity deviceListActivity) {
        deviceListActivity.g1();
    }

    public static /* synthetic */ void N0(DeviceListActivity deviceListActivity, int i, Device device) {
        deviceListActivity.l1(i, device);
    }

    public static /* synthetic */ void O0(DeviceListActivity deviceListActivity, Device device) {
        deviceListActivity.p1(device);
    }

    public static /* synthetic */ void P0(DeviceListActivity deviceListActivity) {
        deviceListActivity.m1();
    }

    public static /* synthetic */ void Q0(DeviceListActivity deviceListActivity, View view) {
        deviceListActivity.j1(view);
    }

    public static /* synthetic */ void R0(DeviceListActivity deviceListActivity, Device device) {
        deviceListActivity.k1(device);
    }

    public static /* synthetic */ void S0(DeviceListActivity deviceListActivity, Device device) {
        deviceListActivity.n1(device);
    }

    public static /* bridge */ /* synthetic */ List T0(DeviceListActivity deviceListActivity) {
        return deviceListActivity.N;
    }

    public static /* bridge */ /* synthetic */ k01 U0(DeviceListActivity deviceListActivity) {
        return deviceListActivity.H;
    }

    public static /* bridge */ /* synthetic */ DeviceDao V0(DeviceListActivity deviceListActivity) {
        return deviceListActivity.R;
    }

    public static /* bridge */ /* synthetic */ List W0(DeviceListActivity deviceListActivity) {
        return deviceListActivity.O;
    }

    public static /* bridge */ /* synthetic */ a X0(DeviceListActivity deviceListActivity) {
        return deviceListActivity.Q;
    }

    public static /* bridge */ /* synthetic */ void Y0(DeviceListActivity deviceListActivity, BluetoothHeadset bluetoothHeadset) {
        deviceListActivity.M = bluetoothHeadset;
    }

    public static /* bridge */ /* synthetic */ void Z0(DeviceListActivity deviceListActivity, boolean z) {
        deviceListActivity.K = z;
    }

    public static /* bridge */ /* synthetic */ void a1(DeviceListActivity deviceListActivity, a aVar) {
        deviceListActivity.Q = aVar;
    }

    public static /* bridge */ /* synthetic */ Device b1(DeviceListActivity deviceListActivity, Device device) {
        return deviceListActivity.c1(device);
    }

    public final Device c1(Device device) {
        for (Device device2 : this.O) {
            if (device2.address.equals(device.address)) {
                if (device2.name.equals(device.name) && device2.modelUrl.equals(device.modelUrl) && device2.iconUrl.equals(device.iconUrl)) {
                    return device2;
                }
                device2.name = device.name;
                device2.modelUrl = device.modelUrl;
                device2.iconUrl = device.iconUrl;
                this.R.update(device2);
                return device2;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d1() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.L = defaultAdapter;
        defaultAdapter.getProfileProxy(this, this.S, 2);
        this.L.getProfileProxy(this, this.S, 1);
    }

    public final void e1() {
        this.O.clear();
        new Thread(new sz0(this)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f1() {
        ImageView imageView = (ImageView) findViewById(R.id.f);
        this.F = imageView;
        imageView.setOnClickListener(new tz0(this));
        ImageView imageView2 = (ImageView) findViewById(R.id.g);
        this.G = imageView2;
        imageView2.setOnClickListener(new uz0(this));
        this.I = (ListView) findViewById(R.id.k5);
        k01 k01Var = new k01(this, 1);
        this.H = k01Var;
        this.I.setAdapter((ListAdapter) k01Var);
        this.H.j(new vz0(this));
        this.H.l(new wz0(this));
        this.I.setOnScrollListener(new DeviceListActivity$c(this));
    }

    public final /* synthetic */ void g1() {
        this.H.d(this.O);
        this.H.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void h1() {
        List<Device> all = this.R.getAll();
        if (all != null) {
            if (!all.isEmpty()) {
                for (Device device : all) {
                    device.state = this.N.contains(device.address) ? 1 : 2;
                }
            }
            this.O.addAll(all);
            runOnUiThread(new xz0(this));
        }
        new m42().C(new DeviceListActivity$a(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void i1(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void j1(View view) {
        fy1.g = false;
        startActivity(new Intent((Context) this, (Class<?>) DeviceAddActivity.class));
    }

    public final /* synthetic */ void k1(Device device) {
        if (this.K) {
            return;
        }
        q1(device);
    }

    public final /* synthetic */ void l1(int i, Device device) {
        this.P.postDelayed(new yz0(this, device), 30L);
    }

    public final /* synthetic */ void m1() {
        a aVar = this.Q;
        if (aVar != null) {
            aVar.dismiss();
            this.Q = null;
        }
    }

    public final /* synthetic */ void n1(Device device) {
        try {
            new m42().l(device.address, new DeviceListActivity$b(this, device));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void o1(int i, Device device) {
        a aVarE = p11.e(this);
        this.Q = aVarE;
        aVarE.show();
        this.P.postDelayed(new zz0(this), 5000L);
        new Thread(new a01(this, device)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        F0();
        setContentView(R.layout.r);
        fy1.g = false;
        f1();
        d1();
        this.R = AppDatabase.getInstance(this).deviceDao();
        e1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*bt1*/.onResume();
        if (fy1.g && fy1.a) {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void p1(Device device) {
        try {
            fy1.b = true;
            fy1.c = device.address;
            p91.e();
            new nw3().w(device.name, device.modelUrl);
            DeviceInfoRepository.getInstance().updateDeviceName(device.name);
            DeviceInfoRepository.getInstance().updateModelUrl(device.modelUrl);
            us.g(device.name, device.address);
            if (device.state == 1) {
                p91.c(device.name, device.address);
            }
            if (!device.address.equals(fy1.c)) {
                SystemClock.sleep(300L);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q1(Device device) {
        if (!device.address.equals(fy1.c) || !fy1.a) {
            new Thread(new b01(this, device)).start();
            return;
        }
        DeviceInfoRepository.getInstance().updateDeviceName(device.name);
        DeviceInfoRepository.getInstance().updateModelUrl(device.modelUrl);
        xg4.f().B(device.address);
        finish();
    }
}
