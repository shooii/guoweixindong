package cn.jiguang.av;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class s {
    private byte[] a = {-42, -112, -23, -2, -52, -31, 61, -73, 22, -74, Command.INFO_TRANSPARENCY_GAIN_NUM, -62, Command.COMMAND_NOTIFY, -5, Command.COMMAND_ANC_MODE, 5, Command.COMMAND_AUTO_ANSWER, 103, -102, 118, Command.COMMAND_FIND_DEVICE, -66, 4, -61, -86, 68, Command.INFO_ANC_GAIN_NUM, Command.COMMAND_IN_EAR_DETECT, 73, -122, 6, -103, -100, 66, 80, -12, -111, -17, -104, 122, Command.COMMAND_MULTIPOINT, 84, Command.INFO_AUTO_ANSWER, 67, -19, -49, -84, 98, -28, -77, 28, -87, -55, 8, -24, -107, -128, -33, -108, -6, 117, -113, Command.COMMAND_GESTURE_DISABLED, -90, 71, 7, -89, -4, -13, 115, Command.INFO_PRODUCT_COLOR, -70, -125, 89, Command.COMMAND_RECORD_STATE, 25, -26, -123, 79, -88, 104, 107, -127, -78, 113, 100, -38, -117, -8, -21, 15, 75, 112, 86, -99, Command.COMMAND_ANC, 30, Command.COMMAND_FACTORY_RESET, 14, 94, 99, 88, -47, -94, Command.COMMAND_WORK_MODE, 34, 124, Command.COMMAND_OPUS_STATE, 1, 33, 120, -121, -44, 0, 70, 87, -97, -45, Command.COMMAND_DEVICE_INFO, 82, 76, Command.COMMAND_BASS_ENGINE, 2, -25, -96, -60, -56, -98, -22, -65, -118, -46, Command.COMMAND_GESTURE_SPECIFIC_SCENE, -57, Command.COMMAND_LE_AUDIO_BIS_SELECT, -75, -93, -9, -14, -50, -7, 97, Command.INFO_ALL_EQ_SETTINGS, -95, -32, -82, 93, -92, -101, Command.COMMAND_VOICE_RECOGNITION, 26, 85, -83, -109, 50, Command.COMMAND_ANC_GAIN, -11, -116, -79, -29, Command.INFO_ANC_FADE_STATUS, -10, -30, Command.COMMAND_LED_MODE, -126, 102, -54, 96, -64, Command.COMMAND_LANGUAGE, Command.COMMAND_AUTO_SHUTDOWN, -85, Command.INFO_IS_TWS, 83, 78, 111, -43, -37, Command.COMMAND_LE_AUDIO_BIS_STATUS, 69, -34, -3, -114, Command.COMMAND_CLEAR_PAIR_RECORD, 3, -1, 106, 114, 109, 108, 91, 81, -115, Command.NOTIFICATION_MULTIPOINT_EVENT, -81, -110, -69, -35, -68, 127, 17, -39, 92, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, Command.INFO_BASS_ENGINE_VALUE, Command.INFO_FW_CHECKSUM, 90, -40, 10, -63, Command.COMMAND_TRANSPARENCY_GAIN, -120, -91, -51, 123, -67, Command.COMMAND_BLUETOOTH_NAME, 116, -48, 18, -72, -27, -76, -80, -119, 105, -105, 74, 12, -106, 119, 126, 101, -71, -15, 9, -59, 110, -58, -124, 24, -16, 125, -20, 58, -36, 77, 32, 121, -18, 95, 62, -41, -53, 57, 72};
    private int[] b = {462357, 472066609, 943670861, 1415275113, 1886879365, -1936483679, -1464879427, -993275175, -521670923, -66909679, 404694573, 876298825, 1347903077, 1819507329, -2003855715, -1532251463, -1060647211, -589042959, -117504499, 337322537, 808926789, 1280531041, 1752135293, -2071227751, -1599623499, -1128019247, -656414995, -184876535, 269950501, 741554753, 1213159005, 1684763257};

    private int c(int i) {
        return a(i, 23) ^ (a(i, 13) ^ i);
    }

    public int[] a(byte[] bArr, boolean z) {
        int[] iArrA = a(bArr);
        iArrA[0] = iArrA[0] ^ (-1548633402);
        iArrA[1] = iArrA[1] ^ 1453994832;
        iArrA[2] = iArrA[2] ^ 1736282519;
        iArrA[3] = iArrA[3] ^ (-1301273892);
        int[] iArr = new int[32];
        for (int i = 0; i < 32; i += 4) {
            int iC = iArrA[0] ^ c(a(((iArrA[1] ^ iArrA[2]) ^ iArrA[3]) ^ this.b[i]));
            iArrA[0] = iC;
            iArr[i] = iC;
            int i2 = i + 1;
            int iC2 = iArrA[1] ^ c(a(((iArrA[2] ^ iArrA[3]) ^ iArrA[0]) ^ this.b[i2]));
            iArrA[1] = iC2;
            iArr[i2] = iC2;
            int i3 = i + 2;
            int iC3 = iArrA[2] ^ c(a(((iArrA[3] ^ iArrA[0]) ^ iArrA[1]) ^ this.b[i3]));
            iArrA[2] = iC3;
            iArr[i3] = iC3;
            int i4 = i + 3;
            int iC4 = iArrA[3] ^ c(a(((iArrA[0] ^ iArrA[1]) ^ iArrA[2]) ^ this.b[i4]));
            iArrA[3] = iC4;
            iArr[i4] = iC4;
        }
        if (z) {
            for (int i5 = 0; i5 < 16; i5++) {
                int i6 = iArr[i5];
                int i7 = 31 - i5;
                iArr[i5] = iArr[i7];
                iArr[i7] = i6;
            }
        }
        return iArr;
    }

    public byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        if (bArr2 == null || bArr2.length != 16) {
            xm5.a("key's length should be 16");
            return null;
        }
        if (bArr3 != null && bArr3.length != 16) {
            bArr3 = null;
        }
        int[] iArrA = a(bArr2, true);
        byte[] bArr4 = new byte[16];
        byte[] bArr5 = new byte[16];
        byte[] bArr6 = new byte[bArr.length];
        int i = 0;
        while (true) {
            int i2 = i + 16;
            if (i2 > bArr.length) {
                return c(bArr6);
            }
            System.arraycopy(bArr, i, bArr4, 0, 16);
            a(bArr4, bArr5, iArrA);
            if (bArr3 != null) {
                a(bArr5, bArr3);
            } else {
                bArr3 = new byte[16];
            }
            System.arraycopy(bArr, i, bArr3, 0, 16);
            System.arraycopy(bArr5, 0, bArr6, i, 16);
            i = i2;
        }
    }

    private static byte[] c(byte[] bArr) {
        int length = bArr.length - bArr[bArr.length - 1];
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private static byte[] b(byte[] bArr) {
        int length = 16 - (bArr.length % 16);
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + length);
        for (int i = 0; i < length; i++) {
            bArrCopyOf[bArr.length + i] = (byte) length;
        }
        return bArrCopyOf;
    }

    public byte[] b(byte[] bArr, String str) {
        return b(bArr, a(str), str.substring(0, 16).getBytes(DataUtil.UTF8));
    }

    private int b(int i) {
        return a(i, 24) ^ (((a(i, 2) ^ i) ^ a(i, 10)) ^ a(i, 18));
    }

    private int a(int i) {
        byte[] bArr = this.a;
        return (bArr[i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA] & Command.INFO_MAX_PACKET_SIZE) | ((bArr[(i >>> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA] & Command.INFO_MAX_PACKET_SIZE) << 24) | ((bArr[(i >>> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA] & Command.INFO_MAX_PACKET_SIZE) << 16) | ((bArr[(i >>> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA] & Command.INFO_MAX_PACKET_SIZE) << 8);
    }

    private int a(int i, int i2) {
        return (i << i2) | (i >>> (32 - i2));
    }

    private static void a(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) (bArr[i] ^ bArr2[i]);
        }
    }

    public void a(byte[] bArr, byte[] bArr2, int[] iArr) {
        int[] iArrA = a(bArr);
        for (int i = 0; i < 32; i += 4) {
            int iB = iArrA[0] ^ b(a(((iArrA[1] ^ iArrA[2]) ^ iArrA[3]) ^ iArr[i]));
            iArrA[0] = iB;
            int iB2 = b(a((iB ^ (iArrA[2] ^ iArrA[3])) ^ iArr[i + 1])) ^ iArrA[1];
            iArrA[1] = iB2;
            int iB3 = b(a((iB2 ^ (iArrA[3] ^ iArrA[0])) ^ iArr[i + 2])) ^ iArrA[2];
            iArrA[2] = iB3;
            iArrA[3] = b(a((iB3 ^ (iArrA[1] ^ iArrA[0])) ^ iArr[i + 3])) ^ iArrA[3];
        }
        for (int i2 = 0; i2 < 16; i2 += 4) {
            int i3 = iArrA[3 - (i2 / 4)];
            bArr2[i2] = (byte) ((i3 >>> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArr2[i2 + 1] = (byte) ((i3 >>> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArr2[i2 + 2] = (byte) ((i3 >>> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArr2[i2 + 3] = (byte) (i3 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        }
    }

    public static byte[] a(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        char[] charArray = str.toLowerCase().toCharArray();
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (a(charArray[i2 + 1]) | (a(charArray[i2]) << 4));
        }
        return bArr;
    }

    public byte[] a(byte[] bArr, String str) {
        byte[] bArrA = a(str);
        String strSubstring = str.substring(0, 16);
        cn.jiguang.w.f.c("SM4", "seed=".concat(str));
        return a(bArr, bArrA, strSubstring.getBytes(DataUtil.UTF8));
    }

    public byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        if (bArr2 == null || bArr2.length != 16) {
            xm5.a("key's length should be 16");
            return null;
        }
        if (bArr3 != null && bArr3.length != 16) {
            bArr3 = null;
        }
        byte[] bArrB = b(bArr);
        int[] iArrA = a(bArr2, false);
        byte[] bArr4 = new byte[16];
        byte[] bArr5 = new byte[bArrB.length];
        int i = 0;
        while (true) {
            int i2 = i + 16;
            if (i2 > bArrB.length) {
                return bArr5;
            }
            System.arraycopy(bArrB, i, bArr4, 0, 16);
            if (bArr3 != null) {
                a(bArr4, bArr3);
            } else {
                bArr3 = new byte[16];
            }
            a(bArr4, bArr3, iArrA);
            System.arraycopy(bArr3, 0, bArr5, i, bArr3.length);
            i = i2;
        }
    }

    private int[] a(byte[] bArr) {
        int[] iArr = new int[4];
        for (int i = 0; i < 4; i++) {
            int i2 = i * 4;
            iArr[i] = (bArr[i2 + 3] & Command.INFO_MAX_PACKET_SIZE) | ((bArr[i2] & Command.INFO_MAX_PACKET_SIZE) << 24) | ((bArr[i2 + 1] & Command.INFO_MAX_PACKET_SIZE) << 16) | ((bArr[i2 + 2] & Command.INFO_MAX_PACKET_SIZE) << 8);
        }
        return iArr;
    }

    private static int a(char c) {
        return (byte) "0123456789abcdef".indexOf(c);
    }
}
