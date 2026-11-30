package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class zh {
    public static void a(String str, String str2, Map map) {
        String[] strArr = (String[]) map.get("q");
        if (strArr == null) {
            strArr = (String[]) map.get("img");
        }
        StringBuilder sb = new StringBuilder();
        for (String str3 : strArr) {
            sb.append(str3);
        }
        String string = UUID.randomUUID().toString();
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        String strB = b(str, str2, sb.toString(), string, strValueOf);
        map.put("appKey", new String[]{str});
        map.put("salt", new String[]{string});
        map.put("curtime", new String[]{strValueOf});
        map.put("signType", new String[]{"v3"});
        map.put("sign", new String[]{strB});
    }

    public static String b(String str, String str2, String str3, String str4, String str5) {
        return c(str + d(str3) + str4 + str5 + str2);
    }

    public static String c(String str) throws NoSuchAlgorithmException {
        byte[] bytes = str.getBytes();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bytes);
        byte[] bArrDigest = messageDigest.digest();
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDigest) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append("0");
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static String d(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length <= 20) {
            return str;
        }
        return str.substring(0, 10) + length + str.substring(length - 10, length);
    }
}
