package cn.jpush.android.y;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build$VERSION;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.ad.n;
import cn.jpush.android.ad.p;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final Map<String, String> e = new ConcurrentHashMap();
    private String a;
    private Resources b;
    private ClassLoader c;

    private static String a(Context context, String str, boolean z) {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream = null;
        try {
            if (Build$VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
                if (!z && JConstants.SDK_VERSION_INT >= 440) {
                    p.a((Closeable) null);
                    p.a((Closeable) null);
                    return str;
                }
                String strC = c(str);
                Map<String, String> map = e;
                if (map.containsKey(strC)) {
                    Logger.d("LoadedResource", "use d f cache");
                    String str2 = map.get(strC);
                    p.a((Closeable) null);
                    p.a((Closeable) null);
                    return str2;
                }
                String strC2 = c(cn.jpush.android.ad.b.d(context));
                if (TextUtils.isEmpty(strC2)) {
                    Logger.w("LoadedResource", "process name to hash failed");
                    p.a((Closeable) null);
                    p.a((Closeable) null);
                    return str;
                }
                String strC3 = c(strC2 + new File(str).getName());
                if (TextUtils.isEmpty(strC3)) {
                    Logger.w("LoadedResource", "process + fileName to hash failed");
                    p.a((Closeable) null);
                    p.a((Closeable) null);
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(context.getCacheDir());
                String str3 = File.separator;
                sb.append(str3);
                sb.append(".p");
                File file = new File(sb.toString(), strC2 + str3 + strC3 + ".d");
                if (file.exists()) {
                    file.delete();
                }
                file.getParentFile().mkdirs();
                file.createNewFile();
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i = fileInputStream2.read(bArr);
                            if (i == -1) {
                                file.setReadOnly();
                                e.put(strC, file.getAbsolutePath());
                                Logger.d("LoadedResource", "fix d success, name: " + file.getName());
                                String absolutePath = file.getAbsolutePath();
                                p.a(fileOutputStream2);
                                p.a((Closeable) fileInputStream2);
                                return absolutePath;
                            }
                            fileOutputStream2.write(bArr, 0, i);
                        }
                    } catch (Throwable th) {
                        fileInputStream = fileInputStream2;
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        try {
                            Logger.w("LoadedResource", "fix d file failed, " + th.getMessage());
                            return str;
                        } finally {
                            p.a(fileOutputStream);
                            p.a((Closeable) fileInputStream);
                        }
                    }
                } catch (Throwable th2) {
                    fileInputStream = fileInputStream2;
                    th = th2;
                }
            }
            p.a((Closeable) null);
            p.a((Closeable) null);
            return str;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    private static String c(String str) {
        if (str != null && !"".equals(str)) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(n.a);
                messageDigest.update(str.getBytes());
                return a(messageDigest.digest());
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public Class b(String str) {
        try {
            return this.c.loadClass(str);
        } catch (ClassNotFoundException e2) {
            Logger.ww("LoadedResource", "[getClass] failed:" + e2.getMessage());
            return null;
        }
    }

    private static PackageInfo a(Context context, String str) {
        return context.getPackageManager().getPackageArchiveInfo(str, 1);
    }

    public static a a(Context context) {
        try {
            Object dyInfo = JCoreHelper.getDyInfo(context, 2);
            Logger.d("LoadedResource", "load resouce:" + dyInfo);
            if (dyInfo != null && (dyInfo instanceof Map)) {
                Map map = (Map) dyInfo;
                String str = (String) map.get("p");
                Logger.d("LoadedResource", "jpush dex path:" + str);
                if (!TextUtils.isEmpty(str)) {
                    return a(context, str, (String) map.get("o"), (String) map.get("l"), false);
                }
            }
        } catch (Throwable th) {
            Logger.ww("LoadedResource", "l r failed:" + th.getMessage());
        }
        Logger.d("LoadedResource", "load resource failed");
        return null;
    }

    private static a a(Context context, String str, String str2, String str3, boolean z) throws IllegalAccessException, InvocationTargetException {
        String strA = a(context, str, z);
        PackageInfo packageInfoA = a(context, strA);
        if (packageInfoA == null) {
            Logger.d("LoadedResource", "info is null");
            return null;
        }
        Logger.d("LoadedResource", "pkg name:" + packageInfoA.packageName);
        AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
        AssetManager.class.getMethod("addAssetPath", String.class).invoke(assetManager, strA);
        Resources resources = new Resources(assetManager, context.getResources().getDisplayMetrics(), context.getResources().getConfiguration());
        a aVar = new a();
        aVar.a(resources);
        aVar.a(packageInfoA.packageName);
        aVar.a(new b(strA, str2, str3, context.getClassLoader()));
        a(context, str, strA, z);
        Logger.d("LoadedResource", "build resource:" + strA + ", o: " + str);
        return aVar;
    }

    public int a(String str, String str2) {
        String str3 = this.a + ".R$" + str;
        Logger.d("LoadedResource", "resource class:" + str3 + ",fieldName:" + str2);
        try {
            return ((Integer) this.c.loadClass(str3).getField(str2).get(null)).intValue();
        } catch (Throwable th) {
            Logger.ww("LoadedResource", "[getResourceID] failed:" + th.getMessage());
            return 0;
        }
    }

    private static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = d;
            sb.append(cArr[(bArr[i] & 240) >>> 4]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }

    private static void a(Context context, String str, String str2, boolean z) {
        if (Build$VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (z || JConstants.SDK_VERSION_INT < 440) {
            try {
                String strC = c(str);
                Map<String, String> map = e;
                if (!map.containsKey(strC) || TextUtils.equals(str, str2)) {
                    return;
                }
                map.remove(strC);
                File file = new File(str2);
                if (file.exists()) {
                    file.delete();
                    Logger.d("LoadedResource", "d d file success:" + file.getAbsolutePath());
                }
            } catch (Throwable th) {
                Logger.w("LoadedResource", "d dex f failed, " + th.getMessage());
            }
        }
    }

    public void a(Resources resources) {
        this.b = resources;
    }

    public void a(ClassLoader classLoader) {
        this.c = classLoader;
    }

    public void a(String str) {
        this.a = str;
    }
}
