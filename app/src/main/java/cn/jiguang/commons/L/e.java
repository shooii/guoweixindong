package cn.jiguang.commons.L;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import cn.jiguang.commons.bean.BleInfo;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    private final BluetoothManager a;
    private final cn.jiguang.commons.G.e c;
    private final cn.jiguang.commons.G.c d;
    private final cn.jiguang.commons.G.a e;
    private volatile boolean f;

    private e() {
        this.f = false;
        Context contextA = h.a();
        this.a = contextA != null ? (BluetoothManager) contextA.getSystemService("bluetooth") : null;
        cn.jiguang.commons.G.c cVar = new cn.jiguang.commons.G.c();
        this.d = cVar;
        this.e = new cn.jiguang.commons.G.a(cVar);
        this.c = new cn.jiguang.commons.G.e();
    }

    private boolean c() {
        String str;
        if (a()) {
            BluetoothAdapter bluetoothAdapterE = e();
            if (bluetoothAdapterE == null) {
                str = "bluetooth adapter is null";
            } else if (!bluetoothAdapterE.isEnabled()) {
                str = "bluetooth is not enabled";
            } else {
                if (u.e()) {
                    return true;
                }
                str = "bluetooth permissions not granted";
            }
        } else {
            str = "device does not support BLE";
        }
        cn.jiguang.commons.w.a.f("BluetoothUtils", str);
        return false;
    }

    private void d() {
        try {
            BluetoothAdapter bluetoothAdapterE = e();
            if (bluetoothAdapterE != null) {
                this.c.c(bluetoothAdapterE);
                this.d.a(bluetoothAdapterE);
            }
            cn.jiguang.commons.w.a.a("BluetoothUtils", "all resources cleaned up");
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("BluetoothUtils", "cleanup failed: " + e.getMessage());
        }
    }

    private BluetoothAdapter e() {
        BluetoothManager bluetoothManager = this.a;
        if (bluetoothManager != null) {
            return bluetoothManager.getAdapter();
        }
        return null;
    }

    public static e f() {
        return e$b.a();
    }

    public void a(cn.jiguang.commons.G.d dVar) {
        cn.jiguang.commons.w.a.a("BluetoothUtils", "============= START BLUETOOTH SCAN =============");
        try {
            if (!c()) {
                cn.jiguang.commons.w.a.a("BluetoothUtils", "prerequisites check failed");
                if (dVar != null) {
                    dVar.a("prerequisites check failed");
                    return;
                }
                return;
            }
            try {
                BluetoothAdapter bluetoothAdapterE = e();
                if (bluetoothAdapterE == null) {
                    cn.jiguang.commons.w.a.f("BluetoothUtils", "bluetooth adapter is null");
                    if (dVar != null) {
                        dVar.a("bluetooth adapter is null");
                    }
                    return;
                }
                a(bluetoothAdapterE);
                this.e.c();
                this.e.c(bluetoothAdapterE);
                if (!this.c.a(bluetoothAdapterE, 30000L)) {
                    cn.jiguang.commons.w.a.f("BluetoothUtils", "start scan failed");
                    if (dVar != null) {
                        dVar.a("start scan failed");
                    }
                    return;
                }
                if (!this.c.a(30000L)) {
                    cn.jiguang.commons.w.a.f("BluetoothUtils", "scan timeout");
                }
                Iterator it = this.c.a().iterator();
                while (it.hasNext()) {
                    this.e.a(it.next());
                }
                BleInfo bleInfoA = this.e.a(bluetoothAdapterE);
                cn.jiguang.commons.w.a.a("BluetoothUtils", this.e.a());
                if (dVar != null) {
                    dVar.a(bleInfoA);
                }
            } catch (Exception e) {
                cn.jiguang.commons.w.a.f("BluetoothUtils", "scan task failed: " + e.getMessage());
                if (dVar != null) {
                    dVar.a(e.getMessage());
                }
            }
        } finally {
            d();
        }
    }

    public /* synthetic */ e(e$a e_a) {
        this();
    }

    private void a(BluetoothAdapter bluetoothAdapter) {
        StringBuilder sb;
        if (this.f) {
            return;
        }
        try {
            Context contextA = h.a();
            if (bluetoothAdapter == null || contextA == null) {
                return;
            }
            this.d.a(contextA, bluetoothAdapter);
            this.f = true;
            cn.jiguang.commons.w.a.a("BluetoothUtils", "profile manager initialized");
        } catch (SecurityException e) {
            e = e;
            sb = new StringBuilder("init profile failed:perm:");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.f("BluetoothUtils", sb.toString());
        } catch (Exception e2) {
            e = e2;
            sb = new StringBuilder("init profile failed:");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.f("BluetoothUtils", sb.toString());
        }
    }

    private boolean a() {
        Context contextA = h.a();
        if (contextA == null) {
            return false;
        }
        return contextA.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }
}
