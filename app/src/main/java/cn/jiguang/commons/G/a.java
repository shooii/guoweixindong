package cn.jiguang.commons.G;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanResult;
import android.os.Build$VERSION;
import android.os.ParcelUuid;
import android.text.TextUtils;
import cn.jiguang.commons.bean.BleInfo;
import cn.jiguang.commons.bean.EddystoneData;
import cn.jiguang.commons.bean.Peripheral;
import com.bluetrum.devicemanager.cmd.Command;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map$Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private final ConcurrentHashMap a = new ConcurrentHashMap();
    private final ConcurrentHashMap c = new ConcurrentHashMap();
    private final AtomicBoolean d = new AtomicBoolean(false);
    private final c e;

    public a(c cVar) {
        this.e = cVar;
    }

    private Peripheral a(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        try {
            Peripheral peripheral = new Peripheral();
            peripheral.c(bluetoothDevice.getAddress());
            peripheral.d(bluetoothDevice.getName() != null ? bluetoothDevice.getName() : "");
            peripheral.a(bluetoothDevice.getBondState());
            BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
            if (bluetoothClass != null) {
                peripheral.c(bluetoothClass.getDeviceClass());
                f.a(peripheral, bluetoothDevice, bluetoothClass);
            }
            ParcelUuid[] uuids = bluetoothDevice.getUuids();
            if (uuids != null) {
                for (ParcelUuid parcelUuid : uuids) {
                    if (parcelUuid != null) {
                        peripheral.a(parcelUuid.toString());
                    }
                }
            }
            EddystoneData eddystoneData = new EddystoneData();
            int iA = this.e.a(bluetoothDevice);
            if (iA == 2) {
                eddystoneData.c(1);
                if (peripheral.i() == 0) {
                    peripheral.e(8);
                }
            }
            int iC = this.e.c(bluetoothDevice);
            if (iC == 2) {
                eddystoneData.c(1);
                if (peripheral.i() == 0) {
                    peripheral.e(1);
                }
            }
            if (Build$VERSION.SDK_INT >= 30) {
                eddystoneData.a(bluetoothDevice.getAlias() != null ? 1 : 0);
            }
            ArrayList arrayList = new ArrayList();
            if (bluetoothClass != null) {
                if (bluetoothClass.hasService(2097152)) {
                    arrayList.add(1);
                }
                if (bluetoothClass.hasService(4194304)) {
                    arrayList.add(2);
                }
                if (bluetoothClass.hasService(131072)) {
                    arrayList.add(3);
                }
                if (bluetoothClass.hasService(1048576)) {
                    arrayList.add(4);
                }
                if (bluetoothClass.hasService(524288)) {
                    arrayList.add(5);
                }
                if (bluetoothClass.hasService(DataUtil.SIZE_64K)) {
                    arrayList.add(6);
                }
                if (bluetoothClass.hasService(8192)) {
                    arrayList.add(7);
                }
                if (bluetoothClass.hasService(262144)) {
                    arrayList.add(8);
                }
                if (bluetoothClass.hasService(8388608)) {
                    arrayList.add(9);
                }
            }
            if (iA == 2) {
                arrayList.add(11);
            }
            if (iC == 2) {
                arrayList.add(12);
            }
            eddystoneData.a(arrayList);
            peripheral.a(eddystoneData);
            return peripheral;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("BluetoothDeviceManager", "create peripheral failed: " + e.getMessage());
            return null;
        }
    }

    public void c(BluetoothAdapter bluetoothAdapter) {
        Set<BluetoothDevice> bondedDevices;
        if (!this.d.compareAndSet(false, true) || bluetoothAdapter == null || (bondedDevices = bluetoothAdapter.getBondedDevices()) == null) {
            return;
        }
        cn.jiguang.commons.w.a.a("BluetoothDeviceManager", "processing " + bondedDevices.size() + " bonded devices");
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            if (bluetoothDevice != null) {
                try {
                    Peripheral peripheralA = a(bluetoothDevice);
                    if (peripheralA != null) {
                        this.a.put(bluetoothDevice.getAddress(), peripheralA);
                        cn.jiguang.commons.w.a.a("BluetoothDeviceManager", "added bonded device: " + bluetoothDevice.getName() + ", type: " + peripheralA.i());
                    }
                } catch (Exception e) {
                    cn.jiguang.commons.w.a.f("BluetoothDeviceManager", "process bonded device failed: " + e.getMessage());
                }
            }
        }
    }

    public void c() {
        this.a.clear();
        this.c.clear();
        this.d.set(false);
    }

    public BleInfo a(BluetoothAdapter bluetoothAdapter) {
        BleInfo bleInfo = new BleInfo();
        if (bluetoothAdapter != null) {
            bleInfo.c(bluetoothAdapter.getName() != null ? bluetoothAdapter.getName() : "");
            bleInfo.a(bluetoothAdapter.getAddress() != null ? bluetoothAdapter.getAddress() : "");
            bleInfo.a(bluetoothAdapter.getScanMode());
            bleInfo.c(bluetoothAdapter.getState());
        }
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            bleInfo.a((Peripheral) it.next());
        }
        return bleInfo;
    }

    private Peripheral a(ScanResult scanResult) {
        if (scanResult != null && scanResult.getDevice() != null) {
            try {
                Peripheral peripheralA = a(scanResult.getDevice());
                if (peripheralA != null) {
                    peripheralA.d(scanResult.getRssi());
                    if (scanResult.getScanRecord() != null) {
                        EddystoneData eddystoneDataE = peripheralA.e();
                        if (eddystoneDataE == null) {
                            eddystoneDataE = new EddystoneData();
                            peripheralA.a(eddystoneDataE);
                        }
                        eddystoneDataE.a(scanResult.getScanRecord().getAdvertiseFlags());
                        eddystoneDataE.a(scanResult.getScanRecord().getDeviceName() != null ? scanResult.getScanRecord().getDeviceName() : "");
                        eddystoneDataE.g(scanResult.getScanRecord().getTxPowerLevel());
                        eddystoneDataE.d(scanResult.getPrimaryPhy());
                        eddystoneDataE.e(scanResult.getSecondaryPhy());
                        if (scanResult.getTxPower() != 127) {
                            eddystoneDataE.f(scanResult.getTxPower());
                        }
                        g.a(scanResult, peripheralA);
                    }
                }
                return peripheralA;
            } catch (Exception e) {
                cn.jiguang.commons.w.a.f("BluetoothDeviceManager", "create peripheral from scan result failed: " + e.getMessage());
            }
        }
        return null;
    }

    private Peripheral a(i iVar) {
        BluetoothDevice bluetoothDevice;
        int i;
        if (iVar != null && (bluetoothDevice = iVar.a) != null) {
            try {
                Peripheral peripheralA = a(bluetoothDevice);
                if (peripheralA != null) {
                    peripheralA.d(iVar.c);
                    byte[] bArr = iVar.d;
                    if (bArr != null && bArr.length > 2) {
                        int i2 = 0;
                        while (true) {
                            byte[] bArr2 = iVar.d;
                            if (i2 >= bArr2.length - 2 || (i = bArr2[i2]) == 0) {
                                break;
                                break;
                            }
                            int i3 = bArr2[i2 + 1] & Command.INFO_MAX_PACKET_SIZE;
                            if ((i3 == 9 || i3 == 8) && i > 1 && i2 + i + 1 <= bArr2.length) {
                                int i4 = i - 1;
                                byte[] bArr3 = new byte[i4];
                                System.arraycopy(bArr2, i2 + 2, bArr3, 0, i4);
                                String str = new String(bArr3);
                                if (!TextUtils.isEmpty(str)) {
                                    peripheralA.d(str);
                                    return peripheralA;
                                }
                            }
                            i2 += i + 1;
                        }
                    }
                }
                return peripheralA;
            } catch (Exception e) {
                cn.jiguang.commons.w.a.f("BluetoothDeviceManager", "create peripheral from legacy result failed: " + e.getMessage());
            }
        }
        return null;
    }

    public String a() {
        double size;
        StringBuilder sb = new StringBuilder("\nDevice Statistics:\n");
        sb.append(String.format("Total unique devices: %d\n", Integer.valueOf(this.a.size())));
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            int i = ((Peripheral) it.next()).i();
            Integer num = (Integer) concurrentHashMap.get(Integer.valueOf(i));
            Integer numValueOf = Integer.valueOf(i);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            concurrentHashMap.put(numValueOf, Integer.valueOf(iIntValue));
        }
        sb.append("\nDevice types:\n");
        for (Map$Entry map$Entry : concurrentHashMap.entrySet()) {
            sb.append(String.format("  Type %d: %d devices\n", map$Entry.getKey(), map$Entry.getValue()));
        }
        sb.append("\nDiscovery counts:\n");
        for (Map$Entry map$Entry2 : this.c.entrySet()) {
            sb.append(String.format("  %s: found %d times\n", map$Entry2.getKey(), map$Entry2.getValue()));
        }
        if (this.c.isEmpty()) {
            size = 0.0d;
        } else {
            Iterator it2 = this.c.values().iterator();
            int iIntValue2 = 0;
            while (it2.hasNext()) {
                iIntValue2 += ((Integer) it2.next()).intValue();
            }
            size = ((double) iIntValue2) / ((double) this.c.size());
        }
        sb.append(String.format("\nAverage discoveries per device: %.2f\n", Double.valueOf(size)));
        return sb.toString();
    }

    public void a(Object obj) {
        Peripheral peripheralA;
        String str;
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof ScanResult) {
                peripheralA = a((ScanResult) obj);
            } else {
                if (!(obj instanceof i)) {
                    cn.jiguang.commons.w.a.f("BluetoothDeviceManager", "unknown result type: ".concat(obj.getClass().getName()));
                    return;
                }
                peripheralA = a((i) obj);
            }
            if (peripheralA == null || peripheralA.a() == null) {
                return;
            }
            String strA = peripheralA.a();
            Integer num = (Integer) this.c.get(strA);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            this.c.put(strA, Integer.valueOf(iIntValue));
            Peripheral peripheral = (Peripheral) this.a.get(strA);
            if (peripheral != null) {
                j.a(peripheral, peripheralA);
                str = String.format("merged device info: %s, type=%d, discoveries=%d", strA, Integer.valueOf(peripheral.i()), Integer.valueOf(iIntValue));
            } else {
                this.a.put(strA, peripheralA);
                str = String.format("added new device: %s, type=%d", strA, Integer.valueOf(peripheralA.i()));
            }
            cn.jiguang.commons.w.a.a("BluetoothDeviceManager", str);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("BluetoothDeviceManager", "process result failed: " + e.getMessage());
        }
    }
}
