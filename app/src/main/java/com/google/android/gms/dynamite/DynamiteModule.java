package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri$Builder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.huawei.hms.framework.common.ExceptionCode;
import dalvik.system.DelegateLastClassLoader;
import defpackage.b57;
import defpackage.bi3;
import defpackage.d16;
import defpackage.ew3;
import defpackage.gl0;
import defpackage.i52;
import defpackage.l67;
import defpackage.ly1;
import defpackage.od3;
import defpackage.t76;
import defpackage.z07;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class DynamiteModule {
    public static Boolean h = null;
    public static String i = null;
    public static boolean j = false;
    public static int k = -1;
    public static Boolean l;
    public static b57 q;
    public static l67 r;
    public final Context a;
    public static final ThreadLocal m = new ThreadLocal();
    public static final ThreadLocal n = new t76();
    public static final DynamiteModule$b$a o = new a();
    public static final DynamiteModule$b b = new b();
    public static final DynamiteModule$b c = new c();
    public static final DynamiteModule$b d = new d();
    public static final DynamiteModule$b e = new e();
    public static final DynamiteModule$b f = new f();
    public static final DynamiteModule$b g = new g();
    public static final DynamiteModule$b p = new h();

    public DynamiteModule(Context context) {
        ew3.k(context);
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (bi3.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    public static int b(Context context, String str) {
        return e(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:114:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f8 A[Catch: all -> 0x005f, TryCatch #8 {all -> 0x005f, blocks: (B:7:0x0033, B:17:0x0059, B:122:0x01f8, B:123:0x020a, B:99:0x018a, B:100:0x0195, B:106:0x01a2, B:108:0x01c0, B:110:0x01cf, B:120:0x01ef, B:121:0x01f7, B:103:0x0198, B:104:0x0199, B:105:0x01a1, B:124:0x020b, B:125:0x0236, B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189), top: B:147:0x0033, inners: #3, #8 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0059 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #8 {all -> 0x005f, blocks: (B:7:0x0033, B:17:0x0059, B:122:0x01f8, B:123:0x020a, B:99:0x018a, B:100:0x0195, B:106:0x01a2, B:108:0x01c0, B:110:0x01cf, B:120:0x01ef, B:121:0x01f7, B:103:0x0198, B:104:0x0199, B:105:0x01a1, B:124:0x020b, B:125:0x0236, B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189), top: B:147:0x0033, inners: #3, #8 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006d A[Catch: all -> 0x017d, TryCatch #7 {, blocks: (B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:146:0x0067, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0072 A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TRY_ENTER, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0079 A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TRY_LEAVE, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x007f A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TRY_ENTER, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f9 A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0105 A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x010b A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0112 A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x011a A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0129 A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0134 A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0144 A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0159 A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0162 A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x016b A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0174 A[Catch: all -> 0x00b7, DynamiteModule$a -> 0x00ba, RemoteException -> 0x00bd, TryCatch #8 {RemoteException -> 0x00bd, DynamiteModule$a -> 0x00ba, all -> 0x00b7, blocks: (B:23:0x0066, B:29:0x0072, B:31:0x0079, B:35:0x007f, B:37:0x0089, B:39:0x008d, B:40:0x0096, B:48:0x00a3, B:56:0x00d3, B:58:0x00db, B:60:0x00e3, B:61:0x00ec, B:55:0x00c0, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:67:0x00f9, B:68:0x0101, B:71:0x0104, B:72:0x0105, B:74:0x010b, B:76:0x0112, B:78:0x011a, B:84:0x0153, B:86:0x0159, B:87:0x0162, B:88:0x016a, B:79:0x0129, B:80:0x0131, B:82:0x0134, B:83:0x0144, B:89:0x016b, B:90:0x0173, B:91:0x0174, B:92:0x017c, B:98:0x0189, B:32:0x007a, B:33:0x007c, B:42:0x0099, B:46:0x00a0, B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:148:0x0066, outer: #8, inners: #0, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x017f A[Catch: all -> 0x017d, TRY_ENTER, TryCatch #7 {, blocks: (B:24:0x0067, B:26:0x006d, B:27:0x006f, B:95:0x017f, B:96:0x0187), top: B:146:0x0067, outer: #8 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x01f8, please report this as an issue */
    public static DynamiteModule d(Context context, DynamiteModule$b dynamiteModule$b, String str) throws Throwable {
        long j2;
        DynamiteModule dynamiteModuleG;
        Boolean bool;
        b57 b57VarK;
        int iZ;
        i52 i52VarC;
        Object objY;
        DynamiteModule dynamiteModule;
        z07 z07Var;
        l67 l67Var;
        z07 z07Var2;
        boolean z;
        i52 i52VarZ;
        Cursor cursor;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new DynamiteModule$a("null application Context", null);
        }
        ThreadLocal threadLocal = m;
        z07 z07Var3 = (z07) threadLocal.get();
        z07 z07Var4 = new z07(null);
        threadLocal.set(z07Var4);
        ThreadLocal threadLocal2 = n;
        Long l2 = (Long) threadLocal2.get();
        long jLongValue = l2.longValue();
        try {
            j2 = 0;
            try {
                threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
                DynamiteModule$b$b dynamiteModule$b$bA = dynamiteModule$b.a(context, str, o);
                int i2 = dynamiteModule$b$bA.a;
                int i3 = dynamiteModule$b$bA.b;
                int i4 = dynamiteModule$b$bA.c;
                if (i4 != 0) {
                    if (i4 != -1) {
                        if (i4 == 1 || i3 != 0) {
                            if (i4 == -1) {
                                dynamiteModuleG = g(applicationContext, str);
                            } else {
                                try {
                                    if (i4 == 1) {
                                        throw new DynamiteModule$a("VersionPolicy returned invalid code:" + i4, null);
                                    }
                                    try {
                                        synchronized (DynamiteModule.class) {
                                            if (j(context)) {
                                                throw new DynamiteModule$a("Remote loading disabled", null);
                                            }
                                            bool = h;
                                        }
                                        if (bool != null) {
                                            throw new DynamiteModule$a("Failed to determine which loading route to use.", null);
                                        }
                                        if (bool.booleanValue()) {
                                            synchronized (DynamiteModule.class) {
                                                l67Var = r;
                                            }
                                            if (l67Var != null) {
                                                throw new DynamiteModule$a("DynamiteLoaderV2 was not cached.", null);
                                            }
                                            z07Var2 = (z07) threadLocal.get();
                                            if (z07Var2 != null || z07Var2.a == null) {
                                                throw new DynamiteModule$a("No result cursor", null);
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor2 = z07Var2.a;
                                            od3.z(null);
                                            synchronized (DynamiteModule.class) {
                                                z = k >= 2;
                                            }
                                            if (z) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                i52VarZ = l67Var.A(od3.z(applicationContext2), str, i3, od3.z(cursor2));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                i52VarZ = l67Var.z(od3.z(applicationContext2), str, i3, od3.z(cursor2));
                                            }
                                            Context context2 = (Context) od3.y(i52VarZ);
                                            if (context2 == null) {
                                                throw new DynamiteModule$a("Failed to get module context", null);
                                            }
                                            dynamiteModule = new DynamiteModule(context2);
                                        } else {
                                            b57VarK = k(context);
                                            if (b57VarK != null) {
                                                throw new DynamiteModule$a("Failed to create IDynamiteLoader.", null);
                                            }
                                            iZ = b57VarK.z();
                                            if (iZ >= 3) {
                                                z07Var = (z07) threadLocal.get();
                                                if (z07Var != null) {
                                                    throw new DynamiteModule$a("No cached result cursor holder", null);
                                                }
                                                i52VarC = b57VarK.D(od3.z(context), str, i3, od3.z(z07Var.a));
                                            } else if (iZ == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                i52VarC = b57VarK.E(od3.z(context), str, i3);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                i52VarC = b57VarK.C(od3.z(context), str, i3);
                                            }
                                            objY = od3.y(i52VarC);
                                            if (objY != null) {
                                                throw new DynamiteModule$a("Failed to load remote module.", null);
                                            }
                                            dynamiteModule = new DynamiteModule((Context) objY);
                                        }
                                        dynamiteModuleG = dynamiteModule;
                                    } catch (RemoteException e2) {
                                        throw new DynamiteModule$a("Failed to load remote module.", e2, null);
                                    } catch (DynamiteModule$a e3) {
                                        throw e3;
                                    } catch (Throwable th) {
                                        gl0.a(context, th);
                                        throw new DynamiteModule$a("Failed to load remote module.", th, null);
                                    }
                                } catch (DynamiteModule$a e4) {
                                    Log.w("DynamiteModule", "Failed to load remote module: " + e4.getMessage());
                                    int i5 = dynamiteModule$b$bA.a;
                                    if (i5 == 0 || dynamiteModule$b.a(context, str, new i(i5, 0)).c != -1) {
                                        throw new DynamiteModule$a("Remote load failed. No local fallback found.", e4, null);
                                    }
                                    dynamiteModuleG = g(applicationContext, str);
                                }
                            }
                            if (jLongValue == 0) {
                                n.remove();
                            } else {
                                n.set(l2);
                            }
                            cursor = z07Var4.a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            m.set(z07Var3);
                            return dynamiteModuleG;
                        }
                    } else if (i2 != 0) {
                        i4 = -1;
                        if (i4 == 1) {
                        }
                        if (i4 == -1) {
                            dynamiteModuleG = g(applicationContext, str);
                        } else {
                            if (i4 == 1) {
                                throw new DynamiteModule$a("VersionPolicy returned invalid code:" + i4, null);
                            }
                            synchronized (DynamiteModule.class) {
                                if (j(context)) {
                                    throw new DynamiteModule$a("Remote loading disabled", null);
                                }
                                bool = h;
                                if (bool != null) {
                                    throw new DynamiteModule$a("Failed to determine which loading route to use.", null);
                                }
                                if (bool.booleanValue()) {
                                    synchronized (DynamiteModule.class) {
                                        l67Var = r;
                                        if (l67Var != null) {
                                            throw new DynamiteModule$a("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        z07Var2 = (z07) threadLocal.get();
                                        if (z07Var2 != null) {
                                        }
                                        throw new DynamiteModule$a("No result cursor", null);
                                    }
                                }
                                b57VarK = k(context);
                                if (b57VarK != null) {
                                    throw new DynamiteModule$a("Failed to create IDynamiteLoader.", null);
                                }
                                iZ = b57VarK.z();
                                if (iZ >= 3) {
                                    z07Var = (z07) threadLocal.get();
                                    if (z07Var != null) {
                                        throw new DynamiteModule$a("No cached result cursor holder", null);
                                    }
                                    i52VarC = b57VarK.D(od3.z(context), str, i3, od3.z(z07Var.a));
                                } else if (iZ == 2) {
                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                    i52VarC = b57VarK.E(od3.z(context), str, i3);
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                    i52VarC = b57VarK.C(od3.z(context), str, i3);
                                }
                                objY = od3.y(i52VarC);
                                if (objY != null) {
                                    throw new DynamiteModule$a("Failed to load remote module.", null);
                                }
                                dynamiteModule = new DynamiteModule((Context) objY);
                                dynamiteModuleG = dynamiteModule;
                            }
                        }
                        if (jLongValue == 0) {
                            n.remove();
                        } else {
                            n.set(l2);
                        }
                        cursor = z07Var4.a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        m.set(z07Var3);
                        return dynamiteModuleG;
                    }
                }
                throw new DynamiteModule$a("No acceptable module " + str + " found. Local version is " + dynamiteModule$b$bA.a + " and remote version is " + dynamiteModule$b$bA.b + ".", null);
            } catch (Throwable th2) {
                th = th2;
                if (jLongValue == j2) {
                    n.remove();
                } else {
                    n.set(l2);
                }
                Cursor cursor3 = z07Var4.a;
                if (cursor3 != null) {
                    cursor3.close();
                }
                m.set(z07Var3);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            j2 = 0;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:132:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:48:0x0098 A[Catch: all -> 0x0036, TryCatch #3 {all -> 0x0036, blocks: (B:9:0x0026, B:11:0x0032, B:49:0x00a1, B:16:0x003b, B:18:0x0041, B:20:0x0047, B:25:0x004e, B:27:0x0052, B:31:0x005c, B:33:0x0064, B:36:0x006b, B:40:0x0080, B:41:0x0088, B:39:0x0072, B:44:0x008b, B:47:0x008e, B:48:0x0098, B:17:0x003e), top: B:128:0x0026, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0161 A[Catch: all -> 0x00d0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:3:0x0002, B:57:0x00c5, B:59:0x00cb, B:67:0x00f1, B:95:0x0153, B:99:0x0161, B:117:0x01b6, B:118:0x01b9, B:112:0x01ad, B:65:0x00d6, B:120:0x01bb, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:55:0x00c2, B:21:0x0048, B:42:0x0089, B:45:0x008c, B:52:0x00a4, B:56:0x00c4, B:54:0x00a6), top: B:124:0x0002, inners: #4, #6 }] */
    public static int e(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = h;
                Cursor cursor2 = null;
                int iA = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else {
                                    if (classLoader == null) {
                                        if (!j(context)) {
                                            return 0;
                                        }
                                        if (j) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            Boolean bool2 = Boolean.TRUE;
                                            if (bool2.equals(null)) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            } else {
                                                try {
                                                    int iF = f(context, str, z, true);
                                                    String str2 = i;
                                                    if (str2 != null && !str2.isEmpty()) {
                                                        ClassLoader classLoaderA = d16.a();
                                                        if (classLoaderA == null) {
                                                            String str3 = i;
                                                            ew3.k(str3);
                                                            classLoaderA = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                        }
                                                        h(classLoaderA);
                                                        declaredField.set(null, classLoaderA);
                                                        h = bool2;
                                                        return iF;
                                                    }
                                                    return iF;
                                                } catch (DynamiteModule$a unused) {
                                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        }
                                        gl0.a(context, th);
                                        throw th;
                                    }
                                    try {
                                        h(classLoader);
                                    } catch (DynamiteModule$a unused2) {
                                    }
                                    bool = Boolean.TRUE;
                                }
                                h = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e2.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z, false);
                    } catch (DynamiteModule$a e3) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e3.getMessage());
                        return 0;
                    }
                }
                b57 b57VarK = k(context);
                try {
                    if (b57VarK != null) {
                        try {
                            int iZ = b57VarK.z();
                            if (iZ >= 3) {
                                z07 z07Var = (z07) m.get();
                                if (z07Var == null || (cursor = z07Var.a) == null) {
                                    Cursor cursor3 = (Cursor) od3.y(b57VarK.F(od3.z(context), str, z, ((Long) n.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i2 = cursor3.getInt(0);
                                                cursor2 = (i2 <= 0 || !i(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iA = i2;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e4) {
                                            remoteException = e4;
                                            cursor2 = cursor3;
                                            Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor2 = cursor3;
                                            if (cursor2 == null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iA = cursor.getInt(0);
                                }
                            } else if (iZ == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iA = b57VarK.B(od3.z(context), str, z);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iA = b57VarK.A(od3.z(context), str, z);
                            }
                        } catch (RemoteException e5) {
                            remoteException = e5;
                        }
                    }
                    return iA;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            gl0.a(context, th5);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:65:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public static int f(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception exc;
        ?? r1 = 0;
        try {
            try {
                boolean z3 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri$Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) n.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z4 = false;
                            int i2 = cursorQuery.getInt(0);
                            if (i2 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        i = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            k = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (cursorQuery.getInt(columnIndex2) == 0) {
                                                z3 = false;
                                            }
                                            j = z3;
                                            z4 = z3;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                if (i(cursorQuery)) {
                                    cursorQuery = null;
                                }
                            }
                            if (z2 && z4) {
                                throw new DynamiteModule$a("forcing fallback to container DynamiteLoader impl", null);
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return i2;
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        if (exc instanceof DynamiteModule$a) {
                            throw exc;
                        }
                        throw new DynamiteModule$a("V2 version check failed: " + exc.getMessage(), exc, null);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new DynamiteModule$a("Failed to connect to dynamite module ContentResolver.", null);
            } catch (Throwable th3) {
                th = th3;
                r1 = context;
                if (r1 != 0) {
                    throw th;
                }
                r1.close();
                throw th;
            }
        } catch (Exception e3) {
            exc = e3;
        } catch (Throwable th4) {
            th = th4;
            if (r1 != 0) {
                throw th;
            }
            r1.close();
            throw th;
        }
    }

    public static DynamiteModule g(Context context, String str) {
        "Selected local version of ".concat(String.valueOf(str));
        return new DynamiteModule(context);
    }

    public static void h(ClassLoader classLoader) throws DynamiteModule$a {
        l67 l67Var;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                l67Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                l67Var = iInterfaceQueryLocalInterface instanceof l67 ? (l67) iInterfaceQueryLocalInterface : new l67(iBinder);
            }
            r = l67Var;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new DynamiteModule$a("Failed to instantiate dynamite loader", e2, null);
        }
    }

    public static boolean i(Cursor cursor) {
        z07 z07Var = (z07) m.get();
        if (z07Var == null || z07Var.a != null) {
            return false;
        }
        z07Var.a = cursor;
        return true;
    }

    public static boolean j(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(l)) {
            return true;
        }
        boolean z = false;
        if (l == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (ly1.f().h(context, ExceptionCode.CRASH_EXCEPTION) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            l = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                j = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    public static b57 k(Context context) {
        b57 b57Var;
        synchronized (DynamiteModule.class) {
            b57 b57Var2 = q;
            if (b57Var2 != null) {
                return b57Var2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    b57Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    b57Var = iInterfaceQueryLocalInterface instanceof b57 ? (b57) iInterfaceQueryLocalInterface : new b57(iBinder);
                }
                if (b57Var != null) {
                    q = b57Var;
                    return b57Var;
                }
            } catch (Exception e2) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e2.getMessage());
            }
            return null;
        }
    }

    public IBinder c(String str) throws DynamiteModule$a {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new DynamiteModule$a("Failed to instantiate module class: ".concat(String.valueOf(str)), e2, null);
        }
    }
}
