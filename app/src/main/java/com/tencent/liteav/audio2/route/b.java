package com.tencent.liteav.audio2.route;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothProfile$ServiceListener;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Process;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b implements BluetoothProfile$ServiceListener {
    final BluetoothAdapter a;
    BluetoothProfile b = null;
    final Object c = new Object();
    private final Context d;
    private AudioManager e;

    public b(Context context) {
        this.d = context;
        BluetoothAdapter bluetoothAdapterC = c();
        this.a = bluetoothAdapterC;
        if (bluetoothAdapterC != null) {
            try {
                bluetoothAdapterC.getProfileProxy(context, this, 1);
            } catch (Throwable th) {
                Log.w("BluetoothHeadsetListener", "Get profile proxy exception " + th.getMessage(), new Object[0]);
            }
        } else {
            Log.i("BluetoothHeadsetListener", "Bluetooth adapter is null", new Object[0]);
        }
        this.e = (AudioManager) this.d.getSystemService("audio");
    }

    private static BluetoothAdapter c() {
        try {
            return BluetoothAdapter.getDefaultAdapter();
        } catch (Throwable th) {
            Log.w("BluetoothHeadsetListener", "Get default adapter exception " + th.getMessage(), new Object[0]);
            return null;
        }
    }

    private List<BluetoothDevice> d() {
        try {
            return this.b.getConnectedDevices();
        } catch (Throwable th) {
            Log.w("BluetoothHeadsetListener", "Get connected devices exception " + th.getMessage(), new Object[0]);
            return null;
        }
    }

    private boolean e() {
        try {
            return this.a.isEnabled();
        } catch (Throwable th) {
            Log.w("BluetoothHeadsetListener", "Get bluetooth adapter status exception " + th.getMessage(), new Object[0]);
            return false;
        }
    }

    private boolean f() {
        try {
            return ((Integer) BluetoothAdapter.class.getMethod("isLeAudioSupported", null).invoke(this.a, null)).intValue() == 10;
        } catch (Throwable th) {
            Log.w("BluetoothHeadsetListener", "get le audio supported failed. ".concat(String.valueOf(th)), new Object[0]);
            return false;
        }
    }

    public final boolean a() {
        boolean z;
        List<BluetoothDevice> listD;
        if (this.a == null || !e()) {
            return false;
        }
        synchronized (this.c) {
            try {
                if (this.b == null) {
                    try {
                        Log.i("BluetoothHeadsetListener", "mBluetoothHeadsetProfile is null ,wait for 1000ms", new Object[0]);
                        this.c.wait(1000L);
                    } catch (Throwable th) {
                        Log.w("BluetoothHeadsetListener", "Wait exception " + th.getMessage(), new Object[0]);
                    }
                    if (this.b == null) {
                        Log.i("BluetoothHeadsetListener", "mBluetoothHeadsetProfile is still null", new Object[0]);
                    } else {
                        Log.i("BluetoothHeadsetListener", "mBluetoothHeadsetProfile service is connected now", new Object[0]);
                    }
                }
                try {
                    z = true;
                    if (LiteavSystemInfo.getSystemOSVersionInt() < 23) {
                        if (!a(this.d) || (listD = d()) == null || listD.size() <= 0) {
                            z = false;
                            break;
                        }
                    } else {
                        AudioDeviceInfo[] devices = this.e.getDevices(2);
                        int length = devices.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                z = false;
                                break;
                            }
                            AudioDeviceInfo audioDeviceInfo = devices[i];
                            if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 26) {
                                break;
                                break;
                                break;
                            }
                            i++;
                        }
                    }
                } catch (Throwable th2) {
                    Log.e("BluetoothHeadsetListener", "get connected bluetooth devices failed." + th2.getMessage(), new Object[0]);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        Log.i("BluetoothHeadsetListener", "find bluetooth device " + z + ", le audio supported is " + f(), new Object[0]);
        return z;
    }

    public final void b() {
        try {
            this.a.closeProfileProxy(1, this.b);
        } catch (Throwable th) {
            Log.w("BluetoothHeadsetListener", "Close profile proxy exception " + th.getMessage(), new Object[0]);
        }
    }

    @Override // android.bluetooth.BluetoothProfile$ServiceListener
    public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        BluetoothProfile bluetoothProfile2;
        if (i != 1) {
            return;
        }
        synchronized (this.c) {
            try {
                if (this.a != null && (bluetoothProfile2 = this.b) != null) {
                    Log.i("BluetoothHeadsetListener", "Bluetooth Headset proxy changed from %s to %s", bluetoothProfile2, bluetoothProfile);
                    b();
                }
                this.b = bluetoothProfile;
                this.c.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.bluetooth.BluetoothProfile$ServiceListener
    public final void onServiceDisconnected(int i) {
        if (i != 1) {
            return;
        }
        synchronized (this.c) {
            try {
                if (this.a != null && this.b != null) {
                    b();
                    this.b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean a(Context context) {
        if (context != null && LiteavSystemInfo.getSystemOSVersionInt() >= 31) {
            try {
                return context.checkPermission("android.permission.BLUETOOTH_CONNECT", Process.myPid(), Process.myUid()) == 0;
            } catch (Throwable th) {
                Log.w("BluetoothHeadsetListener", "checkPermission exception " + th.getMessage(), new Object[0]);
            }
        }
        return true;
    }
}
