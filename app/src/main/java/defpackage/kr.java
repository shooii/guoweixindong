package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings$Builder;
import android.os.Build$VERSION;
import android.text.TextUtils;
import android.util.Log;
import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.devicemanager.cmd.request.DeviceInfoRequest;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.bitdynamic.bitdynamicapp.MyApplication;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kr {
    public BluetoothAdapter a;
    public BluetoothLeScanner b;
    public BluetoothManager c;
    public v54 d;
    public r74 e;
    public BluetoothGatt g;
    public BluetoothGattCharacteristic h;
    public BluetoothGattCharacteristic i;
    public BluetoothGattCharacteristic j;
    public BluetoothGattCharacteristic k;
    public FileOutputStream p;
    public final ScanCallback f = new kr$a(this);
    public List l = new ArrayList();
    public int m = 0;
    public long n = 0;
    public final BluetoothGattCallback o = new kr$b(this);
    public boolean q = false;

    public kr() {
        BluetoothManager bluetoothManager = (BluetoothManager) MyApplication.c.getSystemService("bluetooth");
        this.c = bluetoothManager;
        this.a = bluetoothManager.getAdapter();
        this.d = new v54();
        this.e = new r74(new jr(this), this.d);
    }

    public static /* synthetic */ void a(kr krVar, Request request) {
        krVar.q(request);
    }

    public static /* bridge */ /* synthetic */ BluetoothGatt b(kr krVar) {
        return krVar.g;
    }

    public static /* bridge */ /* synthetic */ boolean c(kr krVar) {
        return krVar.q;
    }

    public static /* bridge */ /* synthetic */ BluetoothGattCharacteristic d(kr krVar) {
        return krVar.j;
    }

    public static /* bridge */ /* synthetic */ BluetoothGattCharacteristic e(kr krVar) {
        return krVar.k;
    }

    public static /* bridge */ /* synthetic */ r74 f(kr krVar) {
        return krVar.e;
    }

    public static /* bridge */ /* synthetic */ void g(kr krVar, BluetoothGatt bluetoothGatt) {
        krVar.g = bluetoothGatt;
    }

    public static /* bridge */ /* synthetic */ void h(kr krVar, BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        krVar.m(bluetoothGatt, bluetoothGattCharacteristic);
    }

    public static /* bridge */ /* synthetic */ void i(kr krVar, BluetoothGatt bluetoothGatt) {
        krVar.n(bluetoothGatt);
    }

    public static /* bridge */ /* synthetic */ void j(kr krVar) {
        krVar.u();
    }

    public static /* bridge */ /* synthetic */ void k(kr krVar, byte[] bArr) {
        krVar.w(bArr);
    }

    public void l(BluetoothDevice bluetoothDevice) {
        this.h = null;
        this.j = null;
        o();
        this.q = false;
        if (bluetoothDevice == null) {
            return;
        }
        BluetoothGatt bluetoothGattConnectGatt = bluetoothDevice.connectGatt(MyApplication.c, false, this.o, 2);
        this.g = bluetoothGattConnectGatt;
        if (bluetoothGattConnectGatt == null) {
            this.g = bluetoothDevice.connectGatt(MyApplication.c, false, this.o, 2);
            Log.e("AABB", "connectGatt returned null!");
        }
    }

    public final void m(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (this.g != null) {
            try {
                bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true);
                for (BluetoothGattDescriptor bluetoothGattDescriptor : bluetoothGattCharacteristic.getDescriptors()) {
                    bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                    bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
                }
                Objects.toString(bluetoothGattCharacteristic.getUuid());
            } catch (Exception e) {
                e.getMessage();
                e.printStackTrace();
            }
        }
    }

    public final void n(BluetoothGatt bluetoothGatt) {
        List<BluetoothGattService> services = bluetoothGatt.getServices();
        this.l.clear();
        for (BluetoothGattService bluetoothGattService : services) {
            String string = bluetoothGattService.getUuid().toString();
            if ("00000001-0000-1000-8000-00806a88f999".equals(string) || "0000fdb3-0000-1000-8000-00805f9b34fb".equals(string)) {
                if (!p(services)) {
                    this.q = true;
                    for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
                        Objects.toString(bluetoothGattCharacteristic.getUuid());
                        bluetoothGattCharacteristic.getProperties();
                        int properties = bluetoothGattCharacteristic.getProperties();
                        if (properties == 8 || properties == 12 || properties == 4) {
                            this.h = bluetoothGattCharacteristic;
                            Objects.toString(bluetoothGattCharacteristic.getUuid());
                            bluetoothGattCharacteristic.getProperties();
                        } else if (properties == 16 || properties == 18) {
                            this.j = bluetoothGattCharacteristic;
                            this.l.add(bluetoothGattCharacteristic);
                        }
                    }
                }
            } else if ("0000abc0-0000-1111-2222-123456789abc".equals(string)) {
                this.q = true;
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic2 : bluetoothGattService.getCharacteristics()) {
                    int properties2 = bluetoothGattCharacteristic2.getProperties();
                    if (properties2 == 8 || properties2 == 4) {
                        this.h = bluetoothGattCharacteristic2;
                        Objects.toString(bluetoothGattCharacteristic2.getUuid());
                        bluetoothGattCharacteristic2.getProperties();
                    } else if (properties2 == 16) {
                        this.j = bluetoothGattCharacteristic2;
                        this.l.add(bluetoothGattCharacteristic2);
                    }
                }
            } else if ("0000abc0-0001-1111-2222-123456789abc".equals(string)) {
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic3 : bluetoothGattService.getCharacteristics()) {
                    if (bluetoothGattCharacteristic3.getProperties() == 8 || bluetoothGattCharacteristic3.getProperties() == 4) {
                        this.i = bluetoothGattCharacteristic3;
                    } else if (bluetoothGattCharacteristic3.getProperties() == 16) {
                        this.k = bluetoothGattCharacteristic3;
                        this.l.add(bluetoothGattCharacteristic3);
                    }
                }
            }
        }
        if (this.l.isEmpty()) {
            return;
        }
        bluetoothGatt.requestMtu(247);
    }

    public void o() {
        BluetoothGatt bluetoothGatt = this.g;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
            this.g.close();
            this.g = null;
        }
    }

    public final boolean p(List list) {
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if ("0000abc0-0000-1111-2222-123456789abc".equals(((BluetoothGattService) it.next()).getUuid().toString())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final /* synthetic */ void q(Request request) {
        try {
            s(request);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void r(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        BluetoothAdapter defaultAdapter = this.a;
        if (defaultAdapter == null) {
            defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            this.a = defaultAdapter;
        }
        try {
            this.b = defaultAdapter.getBluetoothLeScanner();
            this.b.startScan((List<ScanFilter>) null, new ScanSettings$Builder().setScanMode(2).build(), this.f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void s(Request request) {
        try {
            t((byte[]) this.d.c(request).pollFirst());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void t(byte[] bArr) {
        try {
            tp3.a(bArr);
            BluetoothGattCharacteristic bluetoothGattCharacteristic = this.h;
            if (bluetoothGattCharacteristic == null) {
                return;
            }
            int properties = bluetoothGattCharacteristic.getProperties();
            if (properties != 4 && properties != 8 && properties != 12) {
                Log.e("AABB", "特征值不支持写操作");
                return;
            }
            Objects.toString(this.h.getUuid());
            int properties2 = this.h.getProperties();
            BluetoothGattCharacteristic bluetoothGattCharacteristic2 = this.h;
            if (properties2 == 4) {
                bluetoothGattCharacteristic2.setWriteType(1);
            } else {
                bluetoothGattCharacteristic2.setWriteType(2);
            }
            this.h.setValue(bArr);
            this.g.writeCharacteristic(this.h);
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public final void u() {
        s(new DeviceInfoRequest((byte) -1));
    }

    public void v() {
        try {
            BluetoothLeScanner bluetoothLeScanner = this.b;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(this.f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void w(byte[] bArr) {
        FileOutputStream fileOutputStream = this.p;
        if (fileOutputStream == null) {
            return;
        }
        try {
            fileOutputStream.write(bArr, 0, bArr.length);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void x(byte[] bArr) {
        try {
            BluetoothGattCharacteristic bluetoothGattCharacteristic = this.i;
            if (bluetoothGattCharacteristic == null) {
                Log.e("AABB", "opus特征值不存在");
                return;
            }
            if (bluetoothGattCharacteristic.getProperties() != 4 && this.i.getProperties() != 8) {
                Log.e("AABB", "特征值不支持写操作");
                return;
            }
            this.i.setWriteType(1);
            if (Build$VERSION.SDK_INT >= 33) {
                this.g.writeCharacteristic(this.i, bArr, 1);
            } else {
                this.i.setValue(bArr);
                this.g.writeCharacteristic(this.i);
            }
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }
}
