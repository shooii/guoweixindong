package com.amap.api.mapcore2d;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Proxy$Type;
import java.net.ProxySelector;
import java.net.URI;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cy {
    private static Proxy a(Context context, URI uri) {
        Proxy proxy;
        if (c(context)) {
            try {
                List<Proxy> listSelect = ProxySelector.getDefault().select(uri);
                if (listSelect == null || listSelect.isEmpty() || (proxy = listSelect.get(0)) == null || proxy.type() == Proxy$Type.DIRECT) {
                    return null;
                }
                return proxy;
            } catch (Throwable th) {
                do.c(th, "pu", "gpsc");
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0157 A[Catch: all -> 0x0163, TRY_LEAVE, TryCatch #0 {all -> 0x0163, blocks: (B:103:0x0151, B:105:0x0157), top: B:117:0x0151 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x00c6 A[EXC_TOP_SPLITTER, PHI: r9 r10 r16
  0x00c6: PHI (r9v5 android.database.Cursor) = (r9v4 android.database.Cursor), (r9v6 android.database.Cursor) binds: [B:101:0x014d, B:58:0x00c4] A[DONT_GENERATE, DONT_INLINE]
  0x00c6: PHI (r10v14 java.lang.Object) = (r10v5 java.lang.Object), (r10v37 java.lang.Object) binds: [B:101:0x014d, B:58:0x00c4] A[DONT_GENERATE, DONT_INLINE]
  0x00c6: PHI (r16v4 int) = (r16v2 int), (r16v7 int) binds: [B:101:0x014d, B:58:0x00c4] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00bd A[PHI: r10 r11
  0x00bd: PHI (r10v27 java.lang.Object) = (r10v23 java.lang.Object), (r10v32 java.lang.Object) binds: [B:54:0x00ba, B:39:0x008d] A[DONT_GENERATE, DONT_INLINE]
  0x00bd: PHI (r11v15 int) = (r11v14 int), (r11v16 int) binds: [B:54:0x00ba, B:39:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:78:0x0100 A[Catch: all -> 0x00ec, TryCatch #5 {all -> 0x00ec, blocks: (B:66:0x00d7, B:76:0x00f5, B:78:0x0100, B:80:0x0114, B:82:0x011a, B:86:0x0125, B:90:0x012f, B:92:0x0135, B:94:0x013b, B:98:0x0146), top: B:123:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0114 A[Catch: all -> 0x00ec, TryCatch #5 {all -> 0x00ec, blocks: (B:66:0x00d7, B:76:0x00f5, B:78:0x0100, B:80:0x0114, B:82:0x011a, B:86:0x0125, B:90:0x012f, B:92:0x0135, B:94:0x013b, B:98:0x0146), top: B:123:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:82:0x011a A[Catch: all -> 0x00ec, TryCatch #5 {all -> 0x00ec, blocks: (B:66:0x00d7, B:76:0x00f5, B:78:0x0100, B:80:0x0114, B:82:0x011a, B:86:0x0125, B:90:0x012f, B:92:0x0135, B:94:0x013b, B:98:0x0146), top: B:123:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0120  */
    /* JADX WARN: Code duplicated, block: B:86:0x0125 A[Catch: all -> 0x00ec, TryCatch #5 {all -> 0x00ec, blocks: (B:66:0x00d7, B:76:0x00f5, B:78:0x0100, B:80:0x0114, B:82:0x011a, B:86:0x0125, B:90:0x012f, B:92:0x0135, B:94:0x013b, B:98:0x0146), top: B:123:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:88:0x012b  */
    /* JADX WARN: Code duplicated, block: B:89:0x012c A[PHI: r10
  0x012c: PHI (r10v9 java.lang.Object) = (r10v4 java.lang.Object), (r10v11 java.lang.Object) binds: [B:91:0x0133, B:87:0x0129] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x012f A[Catch: all -> 0x00ec, TryCatch #5 {all -> 0x00ec, blocks: (B:66:0x00d7, B:76:0x00f5, B:78:0x0100, B:80:0x0114, B:82:0x011a, B:86:0x0125, B:90:0x012f, B:92:0x0135, B:94:0x013b, B:98:0x0146), top: B:123:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0135 A[Catch: all -> 0x00ec, TryCatch #5 {all -> 0x00ec, blocks: (B:66:0x00d7, B:76:0x00f5, B:78:0x0100, B:80:0x0114, B:82:0x011a, B:86:0x0125, B:90:0x012f, B:92:0x0135, B:94:0x013b, B:98:0x0146), top: B:123:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:94:0x013b A[Catch: all -> 0x00ec, TryCatch #5 {all -> 0x00ec, blocks: (B:66:0x00d7, B:76:0x00f5, B:78:0x0100, B:80:0x0114, B:82:0x011a, B:86:0x0125, B:90:0x012f, B:92:0x0135, B:94:0x013b, B:98:0x0146), top: B:123:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0141  */
    /* JADX WARN: Code duplicated, block: B:98:0x0146 A[Catch: all -> 0x00ec, TRY_LEAVE, TryCatch #5 {all -> 0x00ec, blocks: (B:66:0x00d7, B:76:0x00f5, B:78:0x0100, B:80:0x0114, B:82:0x011a, B:86:0x0125, B:90:0x012f, B:92:0x0135, B:94:0x013b, B:98:0x0146), top: B:123:0x002f }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.ContentResolver, android.database.Cursor] */
    private static Proxy b(Context context) {
        Cursor cursorQuery;
        Object objA;
        String strT;
        String lowerCase;
        String strA;
        int iB;
        String str;
        int iB2;
        boolean z;
        boolean z2;
        if (!c(context)) {
            return null;
        }
        Uri uri = Uri.parse("content://telephony/carriers/preferapn");
        ?? contentResolver = context.getContentResolver();
        boolean z3 = false;
        int i = 80;
        int i2 = 0;
        try {
            try {
                cursorQuery = contentResolver.query(uri, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("apn"));
                            String lowerCase2 = string;
                            objA = uri;
                            if (string != null) {
                                Locale locale = Locale.US;
                                lowerCase2 = string.toLowerCase(locale);
                                objA = locale;
                            }
                            try {
                                try {
                                    if (lowerCase2 != null && lowerCase2.contains("ctwap")) {
                                        String strA2 = a();
                                        iB2 = b();
                                        if (TextUtils.isEmpty(strA2) || strA2.equals("null")) {
                                            z2 = false;
                                            objA = null;
                                        } else {
                                            objA = strA2;
                                            z2 = true;
                                        }
                                        if (!z2) {
                                            objA = a("QMTAuMC4wLjIwMA==");
                                        }
                                        if (iB2 != -1) {
                                            i = iB2;
                                        }
                                    } else if (lowerCase2 == null || !lowerCase2.contains("wap")) {
                                        i = -1;
                                        objA = null;
                                    } else {
                                        String strA3 = a();
                                        iB2 = b();
                                        if (TextUtils.isEmpty(strA3) || strA3.equals("null")) {
                                            z = false;
                                            objA = null;
                                        } else {
                                            objA = strA3;
                                            z = true;
                                        }
                                        if (!z) {
                                            objA = a("QMTAuMC4wLjE3Mg==");
                                        }
                                        if (iB2 != -1) {
                                            i = iB2;
                                        }
                                    }
                                } catch (SecurityException e) {
                                    e = e;
                                    do.c(e, "pu", "ghp");
                                    strT = cu.t(context);
                                    if (strT != null) {
                                        lowerCase = strT.toLowerCase(Locale.US);
                                        strA = a();
                                        iB = b();
                                        if (lowerCase.indexOf("ctwap") != -1) {
                                            objA = objA;
                                            if (!TextUtils.isEmpty(strA)) {
                                                objA = objA;
                                                if (!strA.equals("null")) {
                                                    objA = strA;
                                                    z3 = true;
                                                }
                                            }
                                            if (!z3) {
                                                objA = a("QMTAuMC4wLjIwMA==");
                                            }
                                            if (iB == -1) {
                                                i = iB;
                                            }
                                        } else if (lowerCase.indexOf("wap") != -1) {
                                            objA = objA;
                                            if (!TextUtils.isEmpty(strA)) {
                                                objA = objA;
                                                if (!strA.equals("null")) {
                                                    objA = strA;
                                                    z3 = true;
                                                }
                                            }
                                            if (!z3) {
                                                objA = a("QMTAuMC4wLjE3Mg==");
                                            }
                                        } else {
                                            i = iB;
                                        }
                                    } else {
                                        i = i2;
                                    }
                                    if (cursorQuery != null) {
                                        try {
                                            cursorQuery.close();
                                        } catch (Throwable th) {
                                            do.c(th, "pu", "gPx2");
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    do.c(th, "pu", "gPx1");
                                    th.printStackTrace();
                                    str = objA;
                                    if (cursorQuery != null) {
                                        try {
                                            cursorQuery.close();
                                            str = objA;
                                        } catch (Throwable th3) {
                                            do.c(th3, "pu", "gPx2");
                                            str = objA;
                                        }
                                    }
                                    if (a(str, i2)) {
                                        return new Proxy(Proxy$Type.HTTP, InetSocketAddress.createUnresolved(str, i2));
                                    }
                                    return null;
                                }
                            } catch (SecurityException e2) {
                                e = e2;
                                objA = null;
                                do.c(e, "pu", "ghp");
                                strT = cu.t(context);
                                if (strT != null) {
                                    lowerCase = strT.toLowerCase(Locale.US);
                                    strA = a();
                                    iB = b();
                                    if (lowerCase.indexOf("ctwap") != -1) {
                                        objA = objA;
                                        if (!TextUtils.isEmpty(strA)) {
                                            objA = objA;
                                            if (!strA.equals("null")) {
                                                objA = strA;
                                                z3 = true;
                                            }
                                        }
                                        if (!z3) {
                                            objA = a("QMTAuMC4wLjIwMA==");
                                        }
                                        if (iB == -1) {
                                            i = iB;
                                        }
                                    } else if (lowerCase.indexOf("wap") != -1) {
                                        objA = objA;
                                        if (!TextUtils.isEmpty(strA)) {
                                            objA = objA;
                                            if (!strA.equals("null")) {
                                                objA = strA;
                                                z3 = true;
                                            }
                                        }
                                        if (!z3) {
                                            objA = a("QMTAuMC4wLjE3Mg==");
                                        }
                                    } else {
                                        i = iB;
                                    }
                                } else {
                                    i = i2;
                                }
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                objA = null;
                                do.c(th, "pu", "gPx1");
                                th.printStackTrace();
                                str = objA;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                    str = objA;
                                }
                                if (a(str, i2)) {
                                    return new Proxy(Proxy$Type.HTTP, InetSocketAddress.createUnresolved(str, i2));
                                }
                                return null;
                            }
                        } else {
                            i = -1;
                            objA = null;
                        }
                    } catch (SecurityException e3) {
                        e = e3;
                        i2 = -1;
                    } catch (Throwable th5) {
                        th = th5;
                        i2 = -1;
                    }
                } else {
                    i = -1;
                    objA = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th6) {
                if (contentResolver == 0) {
                    throw th6;
                }
                try {
                    contentResolver.close();
                    throw th6;
                } catch (Throwable th7) {
                    do.c(th7, "pu", "gPx2");
                    throw th6;
                }
            }
        } catch (SecurityException e4) {
            e = e4;
            i2 = -1;
            cursorQuery = null;
            objA = null;
        } catch (Throwable th8) {
            th = th8;
            i2 = -1;
            cursorQuery = null;
            objA = null;
        }
        i2 = i;
        str = objA;
        try {
            if (a(str, i2)) {
                return new Proxy(Proxy$Type.HTTP, InetSocketAddress.createUnresolved(str, i2));
            }
            return null;
        } catch (Throwable th9) {
            dl.a(th9, "pu", "gp2");
            th9.printStackTrace();
            return null;
        }
    }

    private static boolean c(Context context) {
        return cu.r(context) == 0;
    }

    public static String a(String str) {
        return db.c(str);
    }

    private static boolean a(String str, int i) {
        return (str == null || str.length() <= 0 || i == -1) ? false : true;
    }

    private static String a() {
        String defaultHost;
        try {
            defaultHost = android.net.Proxy.getDefaultHost();
        } catch (Throwable th) {
            do.c(th, "pu", "gdh");
            defaultHost = null;
        }
        return defaultHost == null ? "null" : defaultHost;
    }

    public static Proxy a(Context context) {
        try {
            return a(context, new URI("http://restapi.amap.com"));
        } catch (Throwable th) {
            do.c(th, "pu", "gp");
            return null;
        }
    }

    private static int b() {
        try {
            return android.net.Proxy.getDefaultPort();
        } catch (Throwable th) {
            do.c(th, "pu", "gdp");
            return -1;
        }
    }
}
