package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.text.TextUtils;
import com.bluetrum.utils.BluetoothUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kr$a extends ScanCallback {
    public final /* synthetic */ kr a;

    public kr$a(kr krVar) {
        this.a = krVar;
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanResult(int i, ScanResult scanResult) {
        ScanRecord scanRecord;
        byte[] manufacturerSpecificData;
        try {
            BluetoothDevice device = scanResult.getDevice();
            device.getName();
            if (device.getAddress().equalsIgnoreCase(us.e)) {
                us.c = true;
                this.a.v();
                this.a.l(device);
                return;
            }
            if (us.c || (scanRecord = scanResult.getScanRecord()) == null || (manufacturerSpecificData = scanRecord.getManufacturerSpecificData(8888)) == null) {
                return;
            }
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(manufacturerSpecificData).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.get(new byte[4]);
            byte[] bArr = new byte[6];
            byteBufferOrder.get(bArr);
            g85.d(bArr);
            String addressStringFromByte = BluetoothUtils.getAddressStringFromByte(bArr);
            if (TextUtils.isEmpty(addressStringFromByte) || !addressStringFromByte.equalsIgnoreCase(us.e)) {
                return;
            }
            us.c = true;
            this.a.v();
            this.a.l(device);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
