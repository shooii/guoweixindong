package com.tencent.liteav.base.system;

import android.os.SystemClock;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.storage.PersistStorage;
import com.umeng.analytics.pro.ek;
import java.security.MessageDigest;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class t {
    private static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX WARN: Code duplicated, block: B:17:0x003a A[LOOP:0: B:15:0x0034->B:17:0x003a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[LOOP:1: B:19:0x0055->B:20:0x0057, LOOP_END] */
    public static String a(String str) {
        long jCurrentTimeMillis;
        long jUptimeMillis;
        int i;
        int i2;
        String string;
        String strConcat = "";
        if (ContextUtils.getApplicationContext() == null) {
            return "";
        }
        PersistStorage persistStorage = new PersistStorage("com.tencent.liteav.dev_uuid");
        String string2 = persistStorage.getString("com.tencent.liteav.key_dev_uuid");
        String str2 = (string2 == null || string2.length() != 52) ? null : string2;
        if (str2 != null) {
            int length = str2.length();
            string = str2;
            if (length == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
                jUptimeMillis = SystemClock.uptimeMillis();
                for (i = 5; i >= 0; i--) {
                    strConcat = strConcat.concat(String.format("%02x", Byte.valueOf((byte) (255 & (jCurrentTimeMillis >> (i * 8))))));
                }
                for (i2 = 3; i2 >= 0; i2--) {
                    strConcat = strConcat.concat(String.format("%02x", Byte.valueOf((byte) ((jUptimeMillis >> (i2 * 8)) & 255))));
                }
                StringBuilder sb = new StringBuilder(strConcat);
                sb.append(b(str + UUID.randomUUID().toString()));
                string = sb.toString();
            }
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
            jUptimeMillis = SystemClock.uptimeMillis();
            while (i >= 0) {
                strConcat = strConcat.concat(String.format("%02x", Byte.valueOf((byte) (255 & (jCurrentTimeMillis >> (i * 8))))));
            }
            while (i2 >= 0) {
                strConcat = strConcat.concat(String.format("%02x", Byte.valueOf((byte) ((jUptimeMillis >> (i2 * 8)) & 255))));
            }
            StringBuilder sb2 = new StringBuilder(strConcat);
            sb2.append(b(str + UUID.randomUUID().toString()));
            string = sb2.toString();
        }
        if (string2 != null && string2.equals(string)) {
            return string;
        }
        persistStorage.put("com.tencent.liteav.key_dev_uuid", string);
        persistStorage.commit();
        return string;
    }

    private static String b(String str) {
        if (str == null) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            char[] cArr = new char[bArrDigest.length << 1];
            int i = 0;
            for (byte b : bArrDigest) {
                int i2 = i + 1;
                char[] cArr2 = a;
                cArr[i] = cArr2[(b & 240) >>> 4];
                i += 2;
                cArr[i2] = cArr2[b & ek.m];
            }
            return new String(cArr);
        } catch (Exception e) {
            Log.e("UUID", "stringToMd5 failed.", e);
            return "";
        }
    }
}
