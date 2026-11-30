package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothProfile$ServiceListener;
import android.os.Build$VERSION;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class t32$b implements BluetoothProfile$ServiceListener {
    public final /* synthetic */ t32 a;

    public t32$b(t32 t32Var) {
        this.a = t32Var;
    }

    public static /* synthetic */ void a(t32$b t32_b, BluetoothProfile bluetoothProfile) {
        t32_b.d(bluetoothProfile);
    }

    public static /* synthetic */ void b(t32$b t32_b, BluetoothDevice bluetoothDevice) {
        t32_b.c(bluetoothDevice);
    }

    public final /* synthetic */ void c(BluetoothDevice bluetoothDevice) {
        t32.p3(this.a);
        DeviceInfoRepository.getInstance().updateDeviceName(bluetoothDevice.getName());
        t32.h3(this.a).q();
        t32.q3(this.a);
        us.f(bluetoothDevice.getAddress());
        t32.n3(this.a, bluetoothDevice.getName(), bluetoothDevice.getAddress());
    }

    public final /* synthetic */ void d(BluetoothProfile bluetoothProfile) {
        try {
            List<BluetoothDevice> connectedDevices = bluetoothProfile.getConnectedDevices();
            if (connectedDevices.isEmpty()) {
                return;
            }
            BluetoothDevice bluetoothDevice = connectedDevices.get(0);
            if (Build$VERSION.SDK_INT >= 30) {
                bluetoothDevice.toString();
            }
            fy1.e = bluetoothDevice;
            fy1.a = true;
            DeviceInfoRepository.getInstance().updateLinkState(Boolean.TRUE);
            fy1.c = bluetoothDevice.getAddress();
            if (!t32.h3(this.a).d().equalsIgnoreCase(bluetoothDevice.getName())) {
                t32.h3(this.a).v(bluetoothDevice.getName());
                t32.h3(this.a).u("");
                t32.m3(this.a);
            }
            new Handler(Looper.getMainLooper()).post(new v32(this, bluetoothDevice));
        } catch (Exception e) {
            Log.w("AABB", "HomeFragment获取正在连接的蓝牙设备异常: " + e.getMessage());
        }
    }

    @Override // android.bluetooth.BluetoothProfile$ServiceListener
    public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        try {
            if (i == 2) {
                new Thread(new u32(this, bluetoothProfile)).start();
            } else if (i == 1) {
                t32.j3(this.a, (BluetoothHeadset) bluetoothProfile);
                bluetoothProfile.getConnectedDevices().size();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.bluetooth.BluetoothProfile$ServiceListener
    public void onServiceDisconnected(int i) {
    }
}
