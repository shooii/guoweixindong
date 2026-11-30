package cn.jiguang.av;

import android.util.Base64;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class t {
    public static final String a = k.b(new byte[]{91, 85, 5});
    public static final String b = k.b(new byte[]{99, 104, 88, Command.COMMAND_WORK_MODE, Command.COMMAND_DEVICE_INFO});
    public static final String c = k.b(new byte[]{74, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 87, Command.COMMAND_RECORD_STATE, 2, Command.INFO_ALL_EQ_SETTINGS, Command.COMMAND_CLEAR_PAIR_RECORD});
    public static final String d = k.b(new byte[]{87, 84, 99});
    public static final String e = k.b(new byte[]{73, 83, 66, Command.INFO_BASS_ENGINE_VALUE, 99, 91, 75, 57, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 123, 99, 74, 61, 70, 112, 84, 68, 112, 102, 113});
    public static final String f = k.b(new byte[]{90, 69, 80, Command.INFO_BASS_ENGINE_VALUE, 101, 90, 74, 57, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 123, 99, 74, 57, 70, 112, 84, 68, 112, 102, 113});
    private static final ThreadLocal<Map<String, Cipher>> g = new t$1();
    private static final Map<String, RSAPublicKey> h = new ConcurrentHashMap();

    public static String a(long j) {
        long j2;
        long j3;
        switch ((int) (j % 10)) {
            case 1:
                j2 = 5 * j;
                j3 = 88;
                break;
            case 2:
                j2 = 23 * j;
                j3 = 15;
                break;
            case 3:
                j2 = 3 * j;
                j3 = 73;
                break;
            case 4:
                j2 = 13 * j;
                j3 = 96;
                break;
            case 5:
                j2 = 17 * j;
                j3 = 49;
                break;
            case 6:
                j2 = 7 * j;
                j3 = 68;
                break;
            case 7:
                j2 = 31 * j;
                j3 = 39;
                break;
            case 8:
                j2 = 29 * j;
                j3 = 41;
                break;
            case 9:
                j2 = 37 * j;
                j3 = 91;
                break;
            default:
                j2 = 8 * j;
                j3 = 74;
                break;
        }
        return v.d("JCKP" + (j2 + (j % j3)));
    }

    private static RSAPublicKey b(String str) {
        Map<String, RSAPublicKey> map = h;
        RSAPublicKey rSAPublicKey = map.get(str);
        if (rSAPublicKey != null) {
            return rSAPublicKey;
        }
        try {
            RSAPublicKey rSAPublicKey2 = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 2)));
            map.put(str, rSAPublicKey2);
            return rSAPublicKey2;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static byte[] c(String str, String str2) throws UnsupportedEncodingException {
        byte[] bArr = new byte[str.length()];
        byte[] bytes = str.substring(0, str.length() / 2).getBytes(str2);
        byte[] bytes2 = str.substring(str.length() / 2).getBytes(str2);
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
        return bArr;
    }

    public static String b(String str, String str2, String str3) {
        return new String(Base64.encode(a(str, b(str2), str3), 2), "UTF-8");
    }

    public static String b(String str, String str2) {
        try {
            return new String(a(str, str2, str2));
        } catch (Exception unused) {
            cn.jiguang.w.f.i("", "Unexpected - failed to AES decrypt.");
            return "";
        }
    }

    public static byte[] c(String str, String str2, String str3) {
        return a(str, b(str2), str3);
    }

    private static <T> T a(Class<T> cls, Object[] objArr, Class<?>[] clsArr) {
        return cls.getConstructor(clsArr).newInstance(objArr);
    }

    public static int a() {
        return Math.abs(new SecureRandom().nextInt()) & 16777215;
    }

    public static String a(String str, String str2) {
        try {
            return a(str.getBytes(), str2, str2);
        } catch (Exception unused) {
            cn.jiguang.w.f.i("", "Unexpected - failed to AES encrypt.");
            return "";
        }
    }

    public static String a(byte[] bArr, String str, String str2) {
        return Base64.encodeToString(a(bArr, str, str2, true), 2);
    }

    private static Cipher a(String str) {
        Map<String, Cipher> map = g.get();
        Cipher cipher = map != null ? map.get(str) : null;
        if (cipher == null) {
            try {
                cipher = Cipher.getInstance(str);
                map.put(str, cipher);
                return cipher;
            } catch (Exception e2) {
                cn.jiguang.w.f.i("Secure", "Failed to create Cipher: " + e2.getMessage());
            }
        }
        return cipher;
    }

    private static IvParameterSpec a(byte[] bArr) {
        try {
            return (IvParameterSpec) a(IvParameterSpec.class, new Object[]{bArr}, (Class<?>[]) new Class[]{byte[].class});
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] a(String str, String str2, String str3) {
        return a(Base64.decode(str, 2), str2, str3, false);
    }

    private static synchronized byte[] a(String str, RSAPublicKey rSAPublicKey, String str2) {
        Cipher cipherA;
        try {
            cipherA = a(str2);
            if (cipherA == null) {
                cipherA = Cipher.getInstance(str2);
            }
            cipherA.init(1, rSAPublicKey);
        } catch (Throwable th) {
            throw th;
        }
        return cipherA.doFinal(str.getBytes());
    }

    public static synchronized byte[] a(byte[] bArr, String str, String str2, boolean z) {
        if (str == null) {
            return null;
        }
        return a(bArr, c(str, "UTF-8"), str2, z);
    }

    public static synchronized byte[] a(byte[] bArr, byte[] bArr2, String str, boolean z) {
        Cipher cipherA;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, d);
            IvParameterSpec ivParameterSpecA = a(str.getBytes("UTF-8"));
            String str2 = e;
            cipherA = a(str2);
            if (cipherA == null) {
                cipherA = Cipher.getInstance(str2);
            }
            cipherA.init(z ? 1 : 2, secretKeySpec, ivParameterSpecA);
        } catch (Throwable th) {
            throw th;
        }
        return cipherA.doFinal(bArr);
    }
}
