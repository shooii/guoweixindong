package cn.jiguang.commons.G;

import android.bluetooth.le.ScanResult;
import cn.jiguang.commons.bean.IBeaconData;
import cn.jiguang.commons.bean.Peripheral;
import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class g {
    public static boolean a(ScanResult scanResult, Peripheral peripheral) {
        String str;
        byte[] manufacturerSpecificData = null;
        try {
            if (scanResult.getScanRecord() == null || (manufacturerSpecificData = scanResult.getScanRecord().getManufacturerSpecificData(76)) == null || manufacturerSpecificData.length < 23 || (((manufacturerSpecificData[2] & Command.INFO_MAX_PACKET_SIZE) << 8) | (manufacturerSpecificData[3] & Command.INFO_MAX_PACKET_SIZE)) != 533) {
                return false;
            }
            IBeaconData iBeaconData = new IBeaconData();
            String strA = a(manufacturerSpecificData);
            if (!strA.replace("-", "").matches("^0+$")) {
                iBeaconData.a(strA);
                int i = ((manufacturerSpecificData[20] & Command.INFO_MAX_PACKET_SIZE) << 8) | (manufacturerSpecificData[21] & Command.INFO_MAX_PACKET_SIZE);
                iBeaconData.a(i);
                int i2 = ((manufacturerSpecificData[22] & Command.INFO_MAX_PACKET_SIZE) << 8) | (manufacturerSpecificData[23] & Command.INFO_MAX_PACKET_SIZE);
                iBeaconData.d(i2);
                byte b = manufacturerSpecificData.length > 23 ? manufacturerSpecificData[24] : (byte) 0;
                iBeaconData.c(b);
                peripheral.a(iBeaconData);
                cn.jiguang.commons.w.a.a("IBeaconParser", String.format("iBeacon data parsed: UUID=%s, major=%d, minor=%d, power=%d", strA, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(b)));
                return true;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            str = String.format("parse ibeacon data failed: length=%d; error=%s", Integer.valueOf(manufacturerSpecificData != null ? manufacturerSpecificData.length : 0), e.getMessage());
            cn.jiguang.commons.w.a.f("IBeaconParser", str);
        } catch (Exception e2) {
            str = "parse ibeacon data failed: " + e2.getMessage();
            cn.jiguang.commons.w.a.f("IBeaconParser", str);
        }
        return false;
    }

    private static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 4; i < 20; i++) {
            sb.append(String.format("%02x", Byte.valueOf(bArr[i])));
            if (i == 7 || i == 9 || i == 11 || i == 13) {
                sb.append("-");
            }
        }
        return sb.toString().toUpperCase();
    }
}
