package cn.jiguang.commons.G;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothAdapter$LeScanCallback;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings$Builder;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import cn.jiguang.commons.L.w;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    private CountDownLatch g;
    private final AtomicBoolean a = new AtomicBoolean(false);
    private final AtomicInteger c = new AtomicInteger(0);
    private final ConcurrentLinkedQueue d = new ConcurrentLinkedQueue();
    private final AtomicReference e = new AtomicReference();
    private final AtomicReference f = new AtomicReference();
    private final Handler h = new Handler(Looper.getMainLooper());
    private final ScanCallback i = new e$a(this);
    private final BluetoothAdapter$LeScanCallback j = new e$b(this);

    public static /* synthetic */ ConcurrentLinkedQueue d(e eVar) {
        return eVar.d;
    }

    public static /* synthetic */ AtomicReference e(e eVar) {
        return eVar.f;
    }

    public boolean a(BluetoothAdapter bluetoothAdapter, long j) {
        if (!this.a.compareAndSet(false, true)) {
            cn.jiguang.commons.w.a.f("BluetoothScanner", "scan already in progress");
            return false;
        }
        try {
            this.f.set(bluetoothAdapter);
            this.c.set(0);
            this.d.clear();
            this.g = new CountDownLatch(1);
            a(bluetoothAdapter);
            BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.startScan((List<ScanFilter>) null, new ScanSettings$Builder().setScanMode(2).setReportDelay(1000L).build(), this.i);
                cn.jiguang.commons.w.a.a("BluetoothScanner", "BLE scan started (new API)");
            }
            if (bluetoothAdapter.isDiscovering()) {
                bluetoothAdapter.cancelDiscovery();
            }
            bluetoothAdapter.startDiscovery();
            cn.jiguang.commons.w.a.a("BluetoothScanner", "classic scan started");
            this.h.postDelayed(new e$c(this, j, bluetoothAdapter), j);
            return true;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("BluetoothScanner", "start scan failed: " + e.getMessage());
            c(bluetoothAdapter);
            return false;
        }
    }

    public void c(BluetoothAdapter bluetoothAdapter) {
        CountDownLatch countDownLatch;
        try {
            if (this.a.compareAndSet(true, false)) {
                try {
                    BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
                    if (bluetoothLeScanner != null) {
                        bluetoothLeScanner.stopScan(this.i);
                        bluetoothLeScanner.flushPendingScanResults(this.i);
                    }
                    if (bluetoothAdapter.isDiscovering()) {
                        bluetoothAdapter.cancelDiscovery();
                    }
                    c();
                    cn.jiguang.commons.w.a.a("BluetoothScanner", "all scans stopped");
                    countDownLatch = this.g;
                    if (countDownLatch == null) {
                        return;
                    }
                } catch (Exception e) {
                    cn.jiguang.commons.w.a.f("BluetoothScanner", "stop scan failed: " + e.getMessage());
                    countDownLatch = this.g;
                    if (countDownLatch == null) {
                        return;
                    }
                }
                countDownLatch.countDown();
            }
        } catch (Throwable th) {
            CountDownLatch countDownLatch2 = this.g;
            if (countDownLatch2 != null) {
                countDownLatch2.countDown();
            }
            throw th;
        }
    }

    private void c() {
        BroadcastReceiver broadcastReceiver;
        Context contextA = cn.jiguang.commons.L.h.a();
        if (contextA == null || (broadcastReceiver = (BroadcastReceiver) this.e.getAndSet(null)) == null) {
            return;
        }
        contextA.unregisterReceiver(broadcastReceiver);
        cn.jiguang.commons.w.a.a("BluetoothScanner", "broadcast receiver unregistered");
    }

    public static /* synthetic */ AtomicInteger c(e eVar) {
        return eVar.c;
    }

    public static /* synthetic */ AtomicBoolean a(e eVar) {
        return eVar.a;
    }

    private void a(int i) {
        if ((this.c.get() & i) != 0) {
            return;
        }
        int i2 = this.c.get() | i;
        this.c.set(i2);
        cn.jiguang.commons.w.a.a("BluetoothScanner", String.format("data collected: type=0x%02X, total=0x%02X", Integer.valueOf(i), Integer.valueOf(i2)));
        if (i2 == 7) {
            cn.jiguang.commons.w.a.a("BluetoothScanner", "all data types collected");
            CountDownLatch countDownLatch = this.g;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    private void a(BluetoothAdapter bluetoothAdapter) {
        Context contextA = cn.jiguang.commons.L.h.a();
        if (contextA == null) {
            return;
        }
        if (this.e.get() != null) {
            cn.jiguang.commons.w.a.a("BluetoothScanner", "broadcast receiver already registered");
            return;
        }
        e$d e_d = new e$d(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.FOUND");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        try {
            w.a(contextA, e_d, intentFilter, false);
            this.e.set(e_d);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("BluetoothScanner", "register receiver failed: " + e.getMessage());
        }
    }

    public static /* synthetic */ void a(e eVar, int i) {
        eVar.a(i);
    }

    public boolean a(long j) {
        try {
            CountDownLatch countDownLatch = this.g;
            return countDownLatch != null && countDownLatch.await(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public ConcurrentLinkedQueue a() {
        return this.d;
    }
}
