package defpackage;

import android.bluetooth.BluetoothAdapter$LeScanCallback;
import android.bluetooth.BluetoothDevice;
import net.bitdynamic.bitdynamicapp.view.MainActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class aq2 implements BluetoothAdapter$LeScanCallback {
    public final /* synthetic */ MainActivity a;

    public /* synthetic */ aq2(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // android.bluetooth.BluetoothAdapter$LeScanCallback
    public final void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        MainActivity.J0(this.a, bluetoothDevice, i, bArr);
    }
}
