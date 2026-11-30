package cn.jiguang.av;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bluetrum.devicemanager.cmd.Command;
import com.iflytek.sparkchain.utils.DataUtil;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class v {
    private static final ThreadLocal<MessageDigest> a = new v$1();
    private static final ThreadLocal<MessageDigest> b = new v$2();
    private static final ThreadLocal<MessageDigest> c = new v$3();
    private static Pattern d = Pattern.compile("((2[0-4]\\d|25[0-5]|[01]?\\d{1,2})\\.){3}(2[0-4]\\d|25[0-5]|[01]?\\d{1,2})");
    private static SimpleDateFormat e = new SimpleDateFormat("HHH:mm:ss:SSS", Locale.ENGLISH);
    private static Class<?> f;
    private static Method g;

    public static JSONObject a(Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objA = bundle.get(str);
                try {
                    if (!(objA instanceof String) && !(objA instanceof Integer) && !(objA instanceof Boolean) && !(objA instanceof Double) && !(objA instanceof Float) && !(objA instanceof Long)) {
                        objA = objA instanceof Bundle ? a((Bundle) objA) : String.valueOf(objA);
                    }
                    jSONObject.put(str, objA);
                } catch (Exception unused) {
                }
            }
        }
        return jSONObject;
    }

    public static HashMap<String, Object> b(Bundle bundle) {
        HashMap<String, Object> map = new HashMap<>();
        if (bundle != null) {
            try {
                for (String str : bundle.keySet()) {
                    map.put(str, bundle.get(str));
                }
            } catch (Throwable unused) {
            }
        }
        return map;
    }

    public static String c(byte[] bArr) {
        try {
            MessageDigest messageDigest = b.get();
            if (messageDigest == null) {
                messageDigest = MessageDigest.getInstance(t.b);
            }
            messageDigest.reset();
            byte[] bArrDigest = messageDigest.digest(bArr);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                int i = b2 & Command.INFO_MAX_PACKET_SIZE;
                if (i < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i));
            }
            return stringBuffer.toString();
        } catch (Throwable unused) {
            cn.jiguang.w.f.c("StringUtils", "Get SHash error");
            return "";
        }
    }

    public static String d(String str) {
        try {
            MessageDigest messageDigest = a.get();
            if (messageDigest == null) {
                messageDigest = MessageDigest.getInstance(t.a);
            }
            messageDigest.reset();
            char[] charArray = str.toCharArray();
            byte[] bArr = new byte[charArray.length];
            for (int i = 0; i < charArray.length; i++) {
                bArr[i] = (byte) charArray[i];
            }
            byte[] bArrDigest = messageDigest.digest(bArr);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                int i2 = b2 & Command.INFO_MAX_PACKET_SIZE;
                if (i2 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i2));
            }
            return stringBuffer.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static byte[] e(String str) {
        try {
            return a(str.getBytes());
        } catch (Exception unused) {
            return null;
        }
    }

    public static String f(String str) {
        try {
            MessageDigest messageDigest = a.get();
            if (messageDigest == null) {
                messageDigest = MessageDigest.getInstance(t.a);
            }
            messageDigest.reset();
            byte[] bArrDigest = messageDigest.digest(str.getBytes(DataUtil.UTF8));
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                int i = b2 & Command.INFO_MAX_PACKET_SIZE;
                if (i < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i));
            }
            return stringBuffer.toString();
        } catch (Throwable unused) {
            cn.jiguang.w.f.c("StringUtils", "Get hash error");
            return "";
        }
    }

    public static boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int iIndexOf = str.indexOf(":");
        if (iIndexOf >= 0) {
            if (iIndexOf != str.lastIndexOf(":")) {
                return false;
            }
            str = str.substring(0, iIndexOf);
        }
        return d.matcher(str).matches();
    }

    public static boolean h(String str) {
        int iIndexOf;
        return (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf(":")) == -1 || str.lastIndexOf(":") == iIndexOf) ? false : true;
    }

    public static boolean i(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return Pattern.compile("[\\x20-\\x7E]+").matcher(str).matches();
        } catch (Throwable unused) {
            return true;
        }
    }

    public static byte[] j(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (Throwable th) {
            cn.jiguang.w.f.m("StringUtils", "stringToUtf8Bytes error:" + th.getMessage());
            return str.getBytes();
        }
    }

    public static String k(String str) {
        if (str != null && !"".equals(str)) {
            try {
                MessageDigest messageDigest = a.get();
                if (messageDigest == null) {
                    messageDigest = MessageDigest.getInstance(t.a);
                }
                messageDigest.reset();
                messageDigest.update(str.getBytes());
                return b(messageDigest.digest());
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static String l(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return c(str.getBytes(DataUtil.UTF8));
        } catch (Throwable unused) {
            return str;
        }
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b2 : bArr) {
            a(stringBuffer, b2);
        }
        return stringBuffer.toString();
    }

    public static String b(String str) {
        return a(str) ? "" : Pattern.compile("[^\\w#$@\\-一-龥]+").matcher(str).replaceAll("");
    }

    public static byte[] c(String str) {
        try {
            char[] charArray = str.toCharArray();
            byte[] bArr = new byte[charArray.length];
            for (int i = 0; i < charArray.length; i++) {
                bArr[i] = (byte) charArray[i];
            }
            MessageDigest messageDigest = a.get();
            if (messageDigest == null) {
                messageDigest = MessageDigest.getInstance(t.a);
            }
            messageDigest.reset();
            return messageDigest.digest(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(String str, String str2) {
        try {
            Class<?> cls = f;
            if (cls == null) {
                cls = Class.forName("android.os.SystemProperties");
                f = cls;
            }
            Method method = g;
            if (method == null) {
                method = cls.getMethod("get", String.class, String.class);
                g = method;
            }
            return (String) method.invoke(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static void a(Context context, List<String> list) {
        if (!b.e(context) || list == null || list.size() < 2 || list.get(0).contains("ipv6")) {
            return;
        }
        Collections.swap(list, 0, 1);
    }

    public static String d(byte[] bArr) {
        try {
            MessageDigest messageDigest = a.get();
            if (messageDigest == null) {
                messageDigest = MessageDigest.getInstance(t.a);
            }
            messageDigest.reset();
            byte[] bArrDigest = messageDigest.digest(bArr);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                int i = b2 & Command.INFO_MAX_PACKET_SIZE;
                if (i < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i));
            }
            return stringBuffer.toString();
        } catch (Throwable unused) {
            cn.jiguang.w.f.c("StringUtils", "Get Hash error");
            return "";
        }
    }

    private static void a(StringBuffer stringBuffer, byte b2) {
        stringBuffer.append("0123456789ABCDEF".charAt((b2 >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b2 & 15));
    }

    public static boolean a(String str) {
        return str == null || str.length() == 0 || str.trim().length() == 0;
    }

    public static byte[] a(byte[] bArr) {
        try {
            MessageDigest messageDigest = c.get();
            if (messageDigest == null) {
                messageDigest = MessageDigest.getInstance(t.c);
            }
            messageDigest.reset();
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception unused) {
            return null;
        }
    }
}
