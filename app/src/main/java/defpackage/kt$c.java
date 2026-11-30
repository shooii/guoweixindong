package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothProfile$ServiceListener;
import android.util.Log;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kt$c implements BluetoothProfile$ServiceListener {
    public final /* synthetic */ kt a;

    public kt$c(kt ktVar) {
        this.a = ktVar;
    }

    public static /* synthetic */ void a(kt$c kt_c, BluetoothProfile bluetoothProfile) {
        kt_c.b(bluetoothProfile);
    }

    public final /* synthetic */ void b(BluetoothProfile bluetoothProfile) {
        try {
            List<BluetoothDevice> connectedDevices = bluetoothProfile.getConnectedDevices();
            if (connectedDevices.isEmpty()) {
                if (kt.o(this.a) != null) {
                    kt.s(this.a);
                    xg4.f().B(null);
                    return;
                }
                return;
            }
            BluetoothDevice bluetoothDevice = connectedDevices.get(0);
            DeviceInfoRepository.getInstance().updateDeviceName(bluetoothDevice.getName());
            if (kt.o(this.a) == null) {
                bluetoothDevice.getName();
                kt.q(this.a, bluetoothDevice);
                xg4.f().B(null);
                this.a.x(bluetoothDevice);
                return;
            }
            if (kt.o(this.a).getAddress().equals(bluetoothDevice.getAddress())) {
                return;
            }
            kt.o(this.a).getName();
            bluetoothDevice.getName();
            kt.q(this.a, bluetoothDevice);
            kt.s(this.a);
            xg4.f().B(null);
            this.a.x(bluetoothDevice);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.bluetooth.BluetoothProfile$ServiceListener
    public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        if (i == 2) {
            try {
                new Thread(new mt(this, bluetoothProfile)).start();
            } catch (Exception e) {
                Log.w("AABB", "BluetoothService获取正在连接的蓝牙设备异常: " + e.getMessage());
            }
        }
    }

    @Override // android.bluetooth.BluetoothProfile$ServiceListener
    public void onServiceDisconnected(int i) {
    }
}
