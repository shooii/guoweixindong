package cn.jiguang.commons.L;

import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.commons.p000a.d$c;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ad {
    private static Class a;
    private static Method c;

    public static boolean a(Object obj) {
        boolean zIsEmpty;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Collection) {
            zIsEmpty = ((Collection) obj).isEmpty();
        } else if (obj instanceof Map) {
            zIsEmpty = ((Map) obj).isEmpty();
        } else {
            if (obj instanceof JSONObject) {
                return ((JSONObject) obj).length() > 0;
            }
            if (obj instanceof JSONArray) {
                return ((JSONArray) obj).length() > 0;
            }
            if (!(obj instanceof String)) {
                if (obj.getClass().isArray()) {
                    if (obj instanceof Object[]) {
                        return ((Object[]) obj).length > 0;
                    }
                    if (obj instanceof int[]) {
                        return ((int[]) obj).length > 0;
                    }
                    if (obj instanceof long[]) {
                        return ((long[]) obj).length > 0;
                    }
                    if (obj instanceof double[]) {
                        return ((double[]) obj).length > 0;
                    }
                    if (obj instanceof float[]) {
                        return ((float[]) obj).length > 0;
                    }
                    if (obj instanceof boolean[]) {
                        return ((boolean[]) obj).length > 0;
                    }
                    if (obj instanceof byte[]) {
                        return ((byte[]) obj).length > 0;
                    }
                    if (obj instanceof char[]) {
                        return ((char[]) obj).length > 0;
                    }
                    return !(obj instanceof short[]) || ((short[]) obj).length > 0;
                }
                return true;
            }
            zIsEmpty = TextUtils.isEmpty((String) obj);
        }
        return !zIsEmpty;
    }

    public static byte[] c(byte[] bArr) throws Throwable {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream2.write(bArr);
                gZIPOutputStream2.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                a((Closeable) byteArrayOutputStream);
                a((Closeable) gZIPOutputStream2);
                return byteArray;
            } catch (Throwable th) {
                th = th;
                gZIPOutputStream = gZIPOutputStream2;
                a((Closeable) byteArrayOutputStream);
                a((Closeable) gZIPOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String d(String str) {
        return z.a(str, d$c.d);
    }

    public static String e(String str) {
        return z.c(str, d$c.d);
    }

    public static String f(String str) {
        return a(str, "");
    }

    public static boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return Pattern.compile("([A-Fa-f0-9]{2}[-:]){5,}[A-Fa-f0-9]{2}").matcher(str).matches();
        } catch (Throwable unused) {
            return true;
        }
    }

    public static String c(String str, boolean z) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            if (z) {
                bytes = c(bytes);
            }
            String str2 = d$c.d;
            return Base64.encodeToString(z.a(bytes, str2, str2, true), 2);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String c(String str) {
        return TextUtils.isEmpty(str) ? "" : Pattern.compile("[^\\w#$@\\-一-龥]+").matcher(str).replaceAll("");
    }

    public static String a(String str, String str2) {
        try {
            Class<?> cls = a;
            if (cls == null) {
                cls = Class.forName("android.os.SystemProperties");
                a = cls;
            }
            Method method = c;
            if (method == null) {
                method = cls.getMethod("get", String.class, String.class);
                c = method;
            }
            return (String) method.invoke(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static String a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            if (z) {
                bArrDecode = a(bArrDecode);
            }
            String str2 = d$c.d;
            return new String(z.a(bArrDecode, str2, str2, false));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static ArrayList a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                        int length = jSONObjectOptJSONObject.toString().getBytes("UTF-8").length;
                        i += length;
                        if (i > 102400) {
                            if (jSONArray2.length() > 0) {
                                arrayList.add(jSONArray2);
                            }
                            jSONArray2 = new JSONArray();
                            jSONArray2.put(jSONObjectOptJSONObject);
                            i = length;
                        } else {
                            jSONArray2.put(jSONObjectOptJSONObject);
                        }
                    }
                }
                if (jSONArray2.length() > 0) {
                    arrayList.add(jSONArray2);
                }
                return arrayList;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static Map a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, (String) jSONObject.get(next));
            }
        } catch (JSONException unused) {
        }
        return map;
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ 24538);
        }
        return new String(charArray);
    }

    public static byte[] a(byte[] bArr) throws Throwable {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = null;
        try {
            GZIPInputStream gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream);
            try {
                byte[] bArr2 = new byte[256];
                while (true) {
                    int i = gZIPInputStream2.read(bArr2);
                    if (i < 0) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        a((Closeable) byteArrayOutputStream);
                        a((Closeable) byteArrayInputStream);
                        a((Closeable) gZIPInputStream2);
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i);
                }
            } catch (Throwable th) {
                th = th;
                gZIPInputStream = gZIPInputStream2;
                a((Closeable) byteArrayOutputStream);
                a((Closeable) byteArrayInputStream);
                a((Closeable) gZIPInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
