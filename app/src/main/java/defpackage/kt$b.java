package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothProfile$ServiceListener;
import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kt$b implements BluetoothProfile$ServiceListener {
    public final /* synthetic */ BluetoothDevice a;
    public final /* synthetic */ kt b;

    public kt$b(kt ktVar, BluetoothDevice bluetoothDevice) {
        this.b = ktVar;
        this.a = bluetoothDevice;
    }

    public static /* synthetic */ void a(kt$b kt_b, BluetoothDevice bluetoothDevice) {
        kt_b.b(bluetoothDevice);
    }

    public final /* synthetic */ void b(BluetoothDevice bluetoothDevice) {
        this.b.v(bluetoothDevice, 2);
    }

    @Override // android.bluetooth.BluetoothProfile$ServiceListener
    public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        if (i == 2) {
            kt ktVar = this.b;
            kt.p(ktVar, kt.n(ktVar) + 1);
            List<BluetoothDevice> connectedDevices = bluetoothProfile.getConnectedDevices();
            if (connectedDevices == null || connectedDevices.isEmpty()) {
                this.b.v(this.a, 1);
                return;
            }
            Iterator<BluetoothDevice> it = connectedDevices.iterator();
            while (it.hasNext()) {
                if (it.next().getAddress().equals(this.a.getAddress())) {
                    kt ktVar2 = this.b;
                    ktVar2.n = 0;
                    ktVar2.x(this.a);
                }
            }
            return;
        }
        if (i == 1) {
            List<BluetoothDevice> connectedDevices2 = bluetoothProfile.getConnectedDevices();
            if (connectedDevices2 == null || connectedDevices2.isEmpty()) {
                if (kt.n(this.b) < 8) {
                    new Handler(Looper.getMainLooper()).postDelayed(new lt(this, this.a), 500L);
                }
            } else {
                Iterator<BluetoothDevice> it2 = connectedDevices2.iterator();
                while (it2.hasNext()) {
                    if (it2.next().getAddress().equals(this.a.getAddress())) {
                        kt ktVar3 = this.b;
                        ktVar3.n = 0;
                        ktVar3.x(this.a);
                    }
                }
            }
        }
    }

    @Override // android.bluetooth.BluetoothProfile$ServiceListener
    public void onServiceDisconnected(int i) {
    }
}
