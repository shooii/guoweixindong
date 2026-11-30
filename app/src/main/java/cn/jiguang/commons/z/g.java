package cn.jiguang.commons.z;

import android.text.TextUtils;
import cn.jiguang.commons.L.n;
import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class g {
    public static final String a = n.c(new byte[]{96, 89, 98, 99, 101, 89, 76, 106, Command.COMMAND_IN_EAR_DETECT, 96, 116, 66, 83, 112, 103, 120, Command.COMMAND_GESTURE_DISABLED, 67, 84, 120, 122, 98, 81, 112});
    public static final String c = n.c(new byte[]{81, 112, 74, 108, 124, 127, 125, 67, 14, 111, 109, 100, 98, 89, 79, 119, Command.COMMAND_IN_EAR_DETECT, 115, 127, 84, 96, 89});

    private static String a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int iA;
        int length;
        int length2;
        try {
            int iA2 = a(bArr, bArr2);
            if (iA2 == -1 || (iA = a(bArr, bArr3, bArr2.length + iA2)) == -1 || (length2 = iA - (length = iA2 + bArr2.length)) < 0) {
                return null;
            }
            if (length2 == 0) {
                return "";
            }
            if (length + length2 > bArr.length) {
                return null;
            }
            byte[] bArr4 = new byte[length2];
            System.arraycopy(bArr, length, bArr4, 0, length2);
            String str = new String(bArr4, "UTF-8");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return str.trim();
        } catch (Throwable unused) {
            return null;
        }
    }

    private static int a(byte[] bArr, byte[] bArr2, int i) {
        if (bArr != null && bArr2 != null) {
            try {
                if (bArr2.length == 0) {
                    return i;
                }
                if (i < 0 || bArr.length < bArr2.length) {
                    return -1;
                }
                while (i <= bArr.length - bArr2.length) {
                    for (int i2 = 0; i2 < bArr2.length; i2++) {
                        if (bArr[i + i2] != bArr2[i2]) {
                            i++;
                        }
                    }
                    return i;
                }
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    public static String a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                return a(bArr, a.getBytes("UTF-8"), c.getBytes("UTF-8"));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private static int a(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, 0);
    }
}
