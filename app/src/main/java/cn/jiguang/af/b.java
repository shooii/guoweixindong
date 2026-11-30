package cn.jiguang.af;

import android.content.Context;
import cn.jiguang.av.k;
import cn.jiguang.av.s;
import cn.jiguang.av.t;
import cn.jiguang.av.t$a;
import cn.jiguang.internal.JConstants;
import cn.jiguang.w.f;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.nio.ByteBuffer;
import java.security.SecureRandom;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static Integer a;
    private static String b;
    private static byte[] c;
    private static final String d = k.b(new byte[]{92, 118, 75, 110, 77, 97, 72, 120, 107, 118, 82, 95, 107, 90, Command.INFO_FW_CHECKSUM, 90, 73, 71, 72, 121, 107, 118, 82, 95, 107, 90, Command.INFO_FW_CHECKSUM, 93, 73, 71, 114, 116, 113, 126, 73, 83, Command.COMMAND_NOTIFY, 88, 83, Command.COMMAND_BLUETOOTH_NAME, 125, 127, 75, 93, Command.INFO_AUTO_ANSWER, Command.COMMAND_FIND_DEVICE, 57, 83, 122, 121, 114, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 121, 110, 66, 68, 103, 117, 66, 33, 98, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 102, 107, 94, 82, 72, 7, 110, 99, 71, 98, 120, 123, 118, Command.COMMAND_CLEAR_PAIR_RECORD, 57, 95, Command.COMMAND_AUTO_SHUTDOWN, 68, 75, 123, 106, 81, 90, 4, 83, 125, 106, 97, 90, 5, Command.INFO_PRODUCT_COLOR, 122, 92, 114, 125, 122, 111, 109, 66, 96, 93, 101, 118, 111, 99, 71, 103, 120, 87, 122, 114, 98, 92, 92, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 32, 109, 97, Command.COMMAND_NOTIFY, 87, Command.INFO_ANC_FADE_STATUS, Command.COMMAND_FACTORY_RESET});
    private static final String e = k.b(new byte[]{109, 80, 79, 112, 92, 113, Command.INFO_FW_CHECKSUM, 94, 75, 69, 96, 119, 115, 80, 106, Command.COMMAND_WORK_MODE, 85, 97, 101, 91, 73, 71, 68, 113, 97, Command.COMMAND_BLUETOOTH_NAME, 79, 88, 80, 116, 99, 91, 97, 71, 90, 114, 71, 72, 75, 61, 102, 9, 110, 96, 82, Command.COMMAND_IN_EAR_DETECT, 85, 90, 85, 75, 110, 87, 89, 120, 71, 99, 67, 66, 90, 8, 76, 91, 123, 94, Command.COMMAND_NOTIFY, 92, 69, 86, 74, 103, Command.COMMAND_NOTIFY, 87, 106, 86, Command.COMMAND_ANC_GAIN, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 114, 70, 117, 97, 120, 85, 125, 3, 18, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 113, 90, 101, 5, 70, 118, 78, 76, 82, 113, 98, 85, 76, 92, 97, 104, 110, 78, Command.COMMAND_TRANSPARENCY_GAIN, 89, 96, 116, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 83, 99, Command.COMMAND_FACTORY_RESET, Command.COMMAND_GESTURE_SPECIFIC_SCENE, Command.INFO_BASS_ENGINE_VALUE, 108, 94, Command.COMMAND_TRANSPARENCY_GAIN, 93, Command.COMMAND_WORK_MODE, 73, Command.INFO_FW_CHECKSUM, 76, 74, 99, 121, 122, 86, 97, 121, 89, 86, 82, 22, 67, Command.COMMAND_LE_AUDIO_BIS_SELECT, 119, 105, 99, 105, 106, 110, 101, 72, 1, Command.INFO_PRODUCT_COLOR, 73, 68, 84, 101, 2, 76, 78, Command.COMMAND_AUTO_SHUTDOWN, 83, 105, 74, 102, 92, 113, 68, 124, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 76, 94, 125, 33, 66, 79, 73, 62, Command.COMMAND_AUTO_SHUTDOWN, 120, Command.INFO_BASS_ENGINE_VALUE, 17, 119, 109, 82, 71, 69, 66, 80, 106, Command.COMMAND_LED_MODE, 95, 99, 117, 96, 93, 69, 107, 73, 103, 124, 106, 83, 84, 127, 106, 93, Command.COMMAND_GESTURE_SPECIFIC_SCENE, Command.COMMAND_CLEAR_PAIR_RECORD, 62, 113, 107, 122, 122, 82, Command.COMMAND_IN_EAR_DETECT, 97, 105, 93, 73, 71, 80, 114});

    public static byte[] a(Context context, byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        int length = bArr.length - 24;
        byte[] bArr3 = new byte[24];
        byte[] bArr4 = new byte[length];
        System.arraycopy(bArr, 0, bArr3, 0, 24);
        System.arraycopy(bArr, 24, bArr4, 0, length);
        String strA = a(context);
        try {
            byte b2 = JConstants.tcpAlgorithm;
            byte[] bArrA = b2 == 2 ? new s().a(bArr4, strA) : t.a(bArr4, strA, strA.substring(0, 16), true);
            int length2 = bArr2 != null ? bArr2.length : 0;
            int i = length2 + 24;
            int length3 = bArrA.length + i;
            byte[] bArr5 = new byte[length3];
            System.arraycopy(bArr3, 0, bArr5, 0, 24);
            if (length2 > 0) {
                System.arraycopy(bArr2, 0, bArr5, 24, length2);
            }
            System.arraycopy(bArrA, 0, bArr5, i, bArrA.length);
            byte b3 = (byte) ((length3 >>> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArr5[0] = b3;
            bArr5[1] = (byte) (length3 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArr5[0] = (byte) (b3 | 128);
            bArr5[4] = b2;
            return bArr5;
        } catch (Exception e2) {
            f.i("CorePackage", "e:" + e2);
            f.j("CorePackage", "encrpt data failed");
            return null;
        }
    }

    public static byte[] b(Context context) {
        boolean z;
        byte[] bArr = c;
        if (bArr != null) {
            return a(bArr);
        }
        long jF = cn.jiguang.d.a.f(context);
        String strJ = cn.jiguang.d.a.j(context);
        if (jF <= 0) {
            jF = a();
            z = false;
        } else {
            z = true;
        }
        boolean z2 = z;
        t$a t_aA = t$a.a(context, jF + "", strJ, d, e, cn.jiguang.ab.c.e(context));
        b = new String(t_aA.b());
        cn.jiguang.ai.b bVar = new cn.jiguang.ai.b();
        int iD = t_aA.d();
        byte[] bArrA = t_aA.a();
        if (3 == iD) {
            iD = 4;
        }
        bVar.a(iD);
        bVar.b(bArrA);
        byte[] bArrB = bVar.b();
        if (z2) {
            c = bArrB;
        }
        return a(bArrB);
    }

    public static String a(Context context) {
        return b;
    }

    public static String a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.getShort()];
        byteBuffer.get(bArr);
        try {
            return new String(bArr, "UTF-8");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] a(long j, int i, long j2, short s, int i2, int i3, int i4) {
        cn.jiguang.ai.b bVar = new cn.jiguang.ai.b(20480);
        bVar.b(0);
        bVar.a(8);
        bVar.a(2);
        bVar.b(j);
        bVar.a(i);
        bVar.b(j2);
        bVar.a(s);
        bVar.a(i2);
        bVar.b(i3);
        bVar.a(i4);
        bVar.b(bVar.a(), 0);
        return bVar.b();
    }

    public static byte[] a(long j, long j2, String str, String str2, String str3, long j3, byte b2, int i, String str4, String str5, String str6, String str7, int i2, int i3, String str8) {
        cn.jiguang.ai.b bVar = new cn.jiguang.ai.b(20480);
        bVar.b(0);
        bVar.a(28);
        bVar.a(1);
        bVar.b(j);
        bVar.a(0L);
        bVar.b(j2);
        bVar.a(97);
        bVar.a(0);
        bVar.b(0);
        bVar.a(str);
        bVar.a(str3);
        bVar.a(str2);
        bVar.a(0);
        bVar.a(j3);
        bVar.a((int) b2);
        bVar.a(i);
        bVar.a(str4);
        bVar.a(str5);
        bVar.a(str6);
        bVar.a(str7);
        bVar.a(i2);
        bVar.a(i3);
        bVar.a(str8);
        bVar.b(bVar.a(), 0);
        return bVar.b();
    }

    public static byte[] a(long j, String str, String str2, String str3, String str4, long j2, String str5) {
        int iA = a();
        cn.jiguang.ai.b bVar = new cn.jiguang.ai.b(20480);
        bVar.b(0);
        bVar.a(32);
        bVar.a(0);
        bVar.b(j);
        bVar.a(iA);
        bVar.b(0L);
        bVar.a(str);
        bVar.a(str2);
        bVar.a(str3);
        bVar.a(0);
        bVar.a(str4);
        bVar.a(j2);
        bVar.a(str5);
        bVar.b(bVar.a(), 0);
        return bVar.b();
    }

    public static byte[] a(Context context, int i, int i2, long j, byte[] bArr, long j2) {
        cn.jiguang.ai.b bVar = new cn.jiguang.ai.b(20480);
        bVar.b(0);
        bVar.a(i2);
        bVar.a(i);
        bVar.b(j);
        bVar.a(JConstants.tcpSessionId);
        if (j2 == 0) {
            j2 = cn.jiguang.d.a.f(context);
        }
        bVar.b(j2);
        bVar.a(bArr);
        bVar.b(bVar.a(), 0);
        return a(context, bVar.b());
    }

    public static byte[] a(Context context, byte[] bArr) {
        return a(context, bArr, new byte[0]);
    }

    public static int a() {
        Integer num = a;
        if (num != null) {
            return num.intValue();
        }
        Integer numValueOf = Integer.valueOf(Math.abs(new SecureRandom().nextInt()));
        a = numValueOf;
        return numValueOf.intValue();
    }

    public static byte[] a(short s, short s2, String str) {
        cn.jiguang.ai.b bVar = new cn.jiguang.ai.b(20480);
        bVar.a((int) s);
        bVar.a((int) s2);
        bVar.a(str);
        return bVar.b();
    }

    private static byte[] a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }
}
