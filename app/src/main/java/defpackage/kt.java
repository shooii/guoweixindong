package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothProfile$ServiceListener;
import android.bluetooth.BluetoothSocket;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build$VERSION;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.devicemanager.cmd.request.DeviceInfoRequest;
import com.bluetrum.devicemanager.common.ComonInfo;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Deque;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kt implements g64 {
    public static final UUID w = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
    public Context c;
    public BluetoothAdapter d;
    public BluetoothSocket e;
    public InputStream f;
    public OutputStream g;
    public v54 i;
    public r74 j;
    public kt$f l;
    public kt$e t;
    public BluetoothDevice a = null;
    public BluetoothDevice b = null;
    public boolean h = false;
    public final Handler k = new Handler(Looper.getMainLooper());
    public boolean m = false;
    public int n = 0;
    public ScheduledExecutorService o = Executors.newSingleThreadScheduledExecutor();
    public BroadcastReceiver p = new kt$a(this);
    public int q = 0;
    public final BluetoothProfile$ServiceListener r = new kt$c(this);
    public BluetoothDevice s = null;
    public final AtomicBoolean u = new AtomicBoolean(false);
    public final Deque v = new ConcurrentLinkedDeque();

    public kt(Context context) {
        this.c = context;
        this.d = ((BluetoothManager) context.getSystemService(BluetoothManager.class)).getAdapter();
        v54 v54Var = new v54();
        this.i = v54Var;
        this.j = new r74(this, v54Var);
        N();
    }

    public static /* synthetic */ void b(kt ktVar, BluetoothDevice bluetoothDevice) {
        ktVar.C(bluetoothDevice);
    }

    public static /* synthetic */ void c(kt ktVar, Request request) {
        ktVar.E(request);
    }

    public static /* synthetic */ void d(kt ktVar, Request request) {
        ktVar.G(request);
    }

    public static /* synthetic */ void e(kt ktVar) {
        ktVar.D();
    }

    public static /* synthetic */ void f(kt ktVar, BluetoothDevice bluetoothDevice) {
        ktVar.K(bluetoothDevice);
    }

    public static /* synthetic */ void g() {
        fy1.d = null;
    }

    public static /* synthetic */ void h() {
        xg4.f().B(null);
    }

    public static /* synthetic */ void i(kt ktVar, Request request) {
        ktVar.F(request);
    }

    public static /* synthetic */ void j(kt ktVar, BluetoothDevice bluetoothDevice) {
        ktVar.I(bluetoothDevice);
    }

    public static /* synthetic */ void k(kt ktVar, byte[] bArr, Runnable runnable) {
        ktVar.H(bArr, runnable);
    }

    public static /* synthetic */ void l(kt ktVar, BluetoothDevice bluetoothDevice) {
        ktVar.J(bluetoothDevice);
    }

    public static /* synthetic */ void m() {
        if (ComonInfo.queryMTUSuccess || TextUtils.isEmpty(fy1.c)) {
            return;
        }
        pw3.y(fy1.c);
    }

    public static /* bridge */ /* synthetic */ int n(kt ktVar) {
        return ktVar.q;
    }

    public static /* bridge */ /* synthetic */ BluetoothDevice o(kt ktVar) {
        return ktVar.a;
    }

    public static /* bridge */ /* synthetic */ void p(kt ktVar, int i) {
        ktVar.q = i;
    }

    public static /* bridge */ /* synthetic */ void q(kt ktVar, BluetoothDevice bluetoothDevice) {
        ktVar.a = bluetoothDevice;
    }

    public static /* bridge */ /* synthetic */ void r(kt ktVar, BluetoothDevice bluetoothDevice) {
        ktVar.z(bluetoothDevice);
    }

    public static /* bridge */ /* synthetic */ void s(kt ktVar) {
        ktVar.P();
    }

    public final void A(BluetoothDevice bluetoothDevice) {
        try {
            if (us.f != null || us.d) {
                bluetoothDevice.getName();
                return;
            }
            O();
            SystemClock.sleep(200L);
            us.k(bluetoothDevice.getAddress());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void B(String str) {
        if (str.equals(xg4.f().c().e())) {
            new Handler(Looper.getMainLooper()).post(new at());
        }
        String str2 = fy1.c;
        if (str2 == null || !str2.equals(str)) {
            return;
        }
        P();
    }

    public final /* synthetic */ void C(BluetoothDevice bluetoothDevice) {
        v(bluetoothDevice, 2);
    }

    public final /* synthetic */ void D() {
        this.u.set(false);
        if (this.v.isEmpty()) {
            return;
        }
        L();
    }

    public final /* synthetic */ void E(Request request) {
        if (ComonInfo.queryMTUSuccess) {
            return;
        }
        this.u.set(false);
        this.v.clear();
        S(request);
        this.k.postDelayed(new ys(this, request), 1000L);
    }

    public final /* synthetic */ void F(Request request) {
        if (ComonInfo.queryMTUSuccess) {
            return;
        }
        S(request);
        this.k.postDelayed(new jt(this, request), 1000L);
    }

    public final /* synthetic */ void G(Request request) {
        if (ComonInfo.queryMTUSuccess) {
            return;
        }
        S(request);
        this.k.postDelayed(new zs(), 1000L);
    }

    public final /* synthetic */ void H(byte[] bArr, Runnable runnable) {
        OutputStream outputStream = this.g;
        if (outputStream == null) {
            Log.e("AABB", "outputStream is null");
            return;
        }
        try {
            outputStream.write(bArr);
            outputStream.flush();
            tp3.a(bArr);
            if (runnable != null) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            Log.e("AABB", "发送蓝牙数据失败: " + e.getMessage());
            P();
        } catch (Exception e2) {
            e2.printStackTrace();
        } finally {
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final /* synthetic */ void I(BluetoothDevice bluetoothDevice) {
        A(bluetoothDevice);
    }

    public final /* synthetic */ void J(BluetoothDevice bluetoothDevice) {
        A(bluetoothDevice);
        this.k.postDelayed(new ht(this, bluetoothDevice), 2000L);
    }

    public final /* synthetic */ void K(BluetoothDevice bluetoothDevice) {
        A(bluetoothDevice);
        this.k.postDelayed(new ft(this, bluetoothDevice), 2000L);
    }

    public final void L() {
        byte[] bArr = (byte[]) this.v.pollFirst();
        tp3.c(bArr, false);
        if (bArr != null) {
            this.u.set(true);
            R(bArr, new bt(this));
        }
    }

    public final void M(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (TextUtils.isEmpty(fy1.d) || !str2.equals(fy1.d)) {
            fy1.d = str2;
            new Handler(Looper.getMainLooper()).postDelayed(new et(), 3000L);
            new m42().B(null, null, null, str, str2, new kt$d(this));
        }
    }

    public final void N() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        int i = Build$VERSION.SDK_INT;
        Context context = this.c;
        if (i >= 33) {
            context.registerReceiver(this.p, intentFilter, 4);
        } else {
            context.registerReceiver(this.p, intentFilter);
        }
    }

    public void O() {
        try {
            InputStream inputStream = this.f;
            if (inputStream != null) {
                inputStream.close();
                this.f = null;
            }
            OutputStream outputStream = this.g;
            if (outputStream != null) {
                outputStream.close();
                this.g = null;
            }
            BluetoothSocket bluetoothSocket = this.e;
            if (bluetoothSocket != null) {
                bluetoothSocket.isConnected();
                try {
                    this.e.close();
                    this.e.isConnected();
                    this.e = null;
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        } catch (Exception e2) {
            e2.getMessage();
            e2.getMessage();
        }
    }

    public final void P() {
        p91.e();
        this.a = null;
        fy1.e = null;
        this.u.set(false);
        this.v.clear();
        O();
        kt$f kt_f = this.l;
        if (kt_f != null) {
            kt_f.interrupt();
            this.l = null;
        }
    }

    public void Q() {
        ComonInfo.queryMTUSuccess = false;
        DeviceInfoRequest deviceInfoRequest = new DeviceInfoRequest((byte) -1);
        S(deviceInfoRequest);
        this.k.postDelayed(new gt(this, deviceInfoRequest), 1000L);
    }

    public void R(byte[] bArr, Runnable runnable) {
        if (this.g != null) {
            tc.b.a(new ct(this, bArr, runnable));
        } else {
            Log.e("AABB", "No connected device or output stream is null");
        }
    }

    public void S(Request request) {
        tp3.a(request.getPayload());
        this.v.addAll(this.i.c(request));
        if (this.u.get()) {
            return;
        }
        L();
    }

    public void T() {
        if (!this.h || this.f == null) {
            Log.e("AABB", "No connected device or input stream is null");
            return;
        }
        kt$e kt_e = this.t;
        if (kt_e != null) {
            kt_e.interrupt();
            try {
                this.t.join();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            this.t = null;
        }
        kt$e kt_e2 = new kt$e(this, this.j, this.f);
        this.t = kt_e2;
        kt_e2.start();
    }

    public final void U(BluetoothDevice bluetoothDevice) {
        us.c = false;
        us.e = bluetoothDevice.getAddress();
        this.k.postDelayed(new dt(this, bluetoothDevice), 2000L);
    }

    public void a(Request request) {
        S(request);
    }

    public void t(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null) {
            try {
                bluetoothDevice.getName();
                bluetoothDevice.getAddress();
                bluetoothDevice.getType();
                if (TextUtils.isEmpty(bluetoothDevice.getName()) || TextUtils.isEmpty(bluetoothDevice.getAddress())) {
                    return;
                }
                this.q = 0;
                new Handler(Looper.getMainLooper()).postDelayed(new xs(this, bluetoothDevice), 500L);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void u(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null) {
            try {
                this.s = null;
                us.f = null;
                bluetoothDevice.getName();
                B(bluetoothDevice.getAddress());
                BluetoothAdapter defaultAdapter = this.d;
                if (defaultAdapter == null) {
                    defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                    this.d = defaultAdapter;
                }
                defaultAdapter.getProfileProxy(this.c, this.r, 2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void v(BluetoothDevice bluetoothDevice, int i) {
        this.d.getProfileProxy(this.c, new kt$b(this, bluetoothDevice), i);
    }

    public final boolean w(BluetoothDevice bluetoothDevice, UUID uuid) {
        try {
            BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = bluetoothDevice.createRfcommSocketToServiceRecord(uuid);
            this.e = bluetoothSocketCreateRfcommSocketToServiceRecord;
            if (bluetoothSocketCreateRfcommSocketToServiceRecord == null) {
                Log.e("AABB", "创建蓝牙Socket失败, 再次创建");
                SystemClock.sleep(50L);
                this.e = bluetoothDevice.createRfcommSocketToServiceRecord(uuid);
            } else {
                this.d.isDiscovering();
            }
            this.e.connect();
            SystemClock.sleep(10L);
            return this.e.isConnected();
        } catch (Exception e) {
            Log.e("AABB", "创建蓝牙Socket连接异常: " + e.getMessage());
            return false;
        }
    }

    public void x(BluetoothDevice bluetoothDevice) {
        y(null, bluetoothDevice);
    }

    public void y(String str, BluetoothDevice bluetoothDevice) {
        us.d = false;
        if (bluetoothDevice == null) {
            return;
        }
        U(bluetoothDevice);
        us.k(bluetoothDevice.getAddress());
        fy1.e = bluetoothDevice;
        if (us.f != null) {
            return;
        }
        try {
            bluetoothDevice.getName();
            String str2 = (String) DeviceInfoRepository.getInstance().getDeviceName().e();
            if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(str) && !str2.equals(bluetoothDevice.getName())) {
                new nw3().v(bluetoothDevice.getName());
                DeviceInfoRepository.getInstance().updateModelUrl(null);
                DeviceInfoRepository.getInstance().updateDeviceName(bluetoothDevice.getName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        DeviceInfoRepository.getInstance().updateDevicePower(null);
        if (!this.d.isEnabled()) {
            Log.e("AABB", "Bluetooth is not enabled");
            return;
        }
        if (this.d == null) {
            this.d = BluetoothAdapter.getDefaultAdapter();
        }
        try {
            if (bluetoothDevice.getBondState() != 12) {
                bluetoothDevice.createBond();
                return;
            }
            bluetoothDevice.getName();
            bluetoothDevice.getAddress();
            try {
                if (this.l != null) {
                    this.a = null;
                    this.u.set(false);
                    this.v.clear();
                    O();
                    kt$f kt_f = this.l;
                    if (kt_f != null) {
                        kt_f.interrupt();
                        this.l = null;
                    }
                }
                kt$f kt_f2 = new kt$f(this, bluetoothDevice);
                this.l = kt_f2;
                kt_f2.start();
            } catch (Exception e2) {
                e2.printStackTrace();
                Log.e("AABB", "直接启动物理连接异常: " + e2.getMessage());
            }
        } catch (SecurityException e3) {
            Log.e("AABB", "Bluetooth CONNECT permission denied", e3);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public final void z(BluetoothDevice bluetoothDevice) {
        try {
            p91.c(bluetoothDevice.getName(), bluetoothDevice.getAddress());
            M(bluetoothDevice.getName(), bluetoothDevice.getAddress());
            fy1.s = false;
            this.a = bluetoothDevice;
            O();
            if (this.e != null || w(bluetoothDevice, w)) {
                if (this.f == null) {
                    this.f = this.e.getInputStream();
                }
                if (this.g == null) {
                    this.g = this.e.getOutputStream();
                }
                fy1.c = bluetoothDevice.getAddress();
                fy1.e = bluetoothDevice;
                this.h = true;
                fy1.s = true;
                T();
                Q();
            }
        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
        }
    }
}
