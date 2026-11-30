package cn.jiguang.commons.G;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile$ServiceListener;
import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private final AtomicReference a = new AtomicReference();
    private final AtomicReference c = new AtomicReference();
    private final BluetoothProfile$ServiceListener d = new c$a(this);

    public void a(BluetoothAdapter bluetoothAdapter) {
        if (bluetoothAdapter != null) {
            BluetoothA2dp bluetoothA2dp = (BluetoothA2dp) this.a.getAndSet(null);
            if (bluetoothA2dp != null) {
                try {
                    bluetoothAdapter.closeProfileProxy(2, bluetoothA2dp);
                } catch (Exception e) {
                    cn.jiguang.commons.w.a.f("BluetoothProfileManager", "close A2DP proxy failed: " + e.getMessage());
                }
            }
            BluetoothHeadset bluetoothHeadset = (BluetoothHeadset) this.c.getAndSet(null);
            if (bluetoothHeadset != null) {
                try {
                    bluetoothAdapter.closeProfileProxy(1, bluetoothHeadset);
                } catch (Exception e2) {
                    cn.jiguang.commons.w.a.f("BluetoothProfileManager", "close headset proxy failed: " + e2.getMessage());
                }
            }
            cn.jiguang.commons.w.a.a("BluetoothProfileManager", "profile proxies closed");
        }
    }

    public int c(BluetoothDevice bluetoothDevice) {
        BluetoothHeadset bluetoothHeadset = (BluetoothHeadset) this.c.get();
        if (bluetoothHeadset == null || bluetoothDevice == null) {
            return 0;
        }
        try {
            return bluetoothHeadset.getConnectionState(bluetoothDevice);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("BluetoothProfileManager", "get headset state failed: " + e.getMessage());
            return 0;
        }
    }

    public static /* synthetic */ AtomicReference c(c cVar) {
        return cVar.c;
    }

    public static /* synthetic */ AtomicReference a(c cVar) {
        return cVar.a;
    }

    public int a(BluetoothDevice bluetoothDevice) {
        BluetoothA2dp bluetoothA2dp = (BluetoothA2dp) this.a.get();
        if (bluetoothA2dp == null || bluetoothDevice == null) {
            return 0;
        }
        try {
            return bluetoothA2dp.getConnectionState(bluetoothDevice);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("BluetoothProfileManager", "get A2DP state failed: " + e.getMessage());
            return 0;
        }
    }

    public void a(Context context, BluetoothAdapter bluetoothAdapter) {
        if (bluetoothAdapter == null || context == null) {
            return;
        }
        bluetoothAdapter.getProfileProxy(context, this.d, 2);
        bluetoothAdapter.getProfileProxy(context, this.d, 1);
        cn.jiguang.commons.w.a.a("BluetoothProfileManager", "profile proxies requested");
    }
}
