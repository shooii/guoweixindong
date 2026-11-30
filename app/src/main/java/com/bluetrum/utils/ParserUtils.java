package com.bluetrum.utils;

import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ParserUtils {
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US);
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String bytesToHex(byte[] bArr, int i, int i2, boolean z) {
        if (bArr == null || bArr.length <= i || i2 <= 0) {
            return "";
        }
        int iMin = Math.min(i2, bArr.length - i);
        char[] cArr = new char[iMin * 2];
        for (int i3 = 0; i3 < iMin; i3++) {
            byte b2 = bArr[i + i3];
            int i4 = i3 * 2;
            char[] cArr2 = b;
            cArr[i4] = cArr2[(b2 & 255) >>> 4];
            cArr[i4 + 1] = cArr2[b2 & 15];
        }
        return !z ? new String(cArr) : "0x".concat(new String(cArr));
    }

    public static int bytesToInt(byte[] bArr) {
        int length = bArr.length;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        return length == 4 ? byteBufferWrap.order(ByteOrder.BIG_ENDIAN).getInt() : byteBufferWrap.order(ByteOrder.BIG_ENDIAN).getShort();
    }

    public static String formatTimeStamp(long j) {
        return a.format(new Date(j));
    }

    public static String formatUuid(String str) {
        if (isUuidPattern(str)) {
            return new StringBuffer(str).insert(8, "-").insert(13, "-").insert(18, "-").insert(23, "-").toString();
        }
        return null;
    }

    public static int getBitValue(int i, int i2) {
        return (i >> i2) & 1;
    }

    public static UUID getUuid(String str) {
        if (str.matches("[0-9a-fA-F]{32}")) {
            return UUID.fromString(new StringBuffer(str).insert(8, "-").insert(4, "-").insert(4, "-").insert(4, "-").toString());
        }
        return null;
    }

    public static int getValue(byte[] bArr) {
        if (bArr == null || bArr.length != 2) {
            return 0;
        }
        int iUnsignedBytesToInt = unsignedBytesToInt(bArr[0], bArr[1]);
        return (iUnsignedBytesToInt & 32768) != 0 ? (32768 - (iUnsignedBytesToInt & 32767)) * (-1) : iUnsignedBytesToInt;
    }

    public static int hexToInt(String str) {
        return bytesToInt(toByteArray(str));
    }

    public static byte[] intToBytes(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i);
        return byteBufferAllocate.array();
    }

    public static boolean isUuidPattern(String str) {
        return str.matches("[0-9a-fA-F]{32}");
    }

    public static Long parseTimeStamp(String str) throws ParseException {
        return Long.valueOf(a.parse(str).getTime());
    }

    public static byte[] toByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) (Character.digit(str.charAt(i + 1), 16) + (Character.digit(str.charAt(i), 16) << 4));
        }
        return bArr;
    }

    public static int unsignedByteToInt(byte b2) {
        return b2 & 255;
    }

    public static int unsignedBytesToInt(byte b2, byte b3) {
        return unsignedByteToInt(b2) + (unsignedByteToInt(b3) << 8);
    }

    public static byte[] uuidToBytes(UUID uuid) {
        return toByteArray(uuid.toString().replace("-", ""));
    }

    public static String uuidToHex(UUID uuid) {
        return uuid.toString().replace("-", "").toUpperCase(Locale.US);
    }

    public static boolean validateKeyInput(String str) throws IllegalArgumentException {
        if (TextUtils.isEmpty(str)) {
            xm5.a("Key cannot be empty!");
            return false;
        }
        if (str.matches("[0-9a-fA-F]{32}")) {
            return true;
        }
        xm5.a("key must be a 32-character hexadecimal string!");
        return false;
    }

    public static String uuidToHex(String str) {
        return str.replace("-", "").toUpperCase(Locale.US);
    }

    public static String bytesToHex(byte[] bArr, boolean z) {
        if (bArr == null) {
            return "";
        }
        return bytesToHex(bArr, 0, bArr.length, z);
    }
}
