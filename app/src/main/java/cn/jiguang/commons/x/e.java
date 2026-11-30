package cn.jiguang.commons.x;

import android.net.Network;
import android.text.TextUtils;
import cn.jiguang.commons.L.g;
import cn.jiguang.commons.p005g.p;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class e {
    private static final ThreadLocal a = new e$a();

    private static boolean a(d dVar, int i) {
        if (i >= 3) {
            return false;
        }
        if (dVar == null) {
            return true;
        }
        int iD = dVar.d();
        if (iD >= 200 && iD < 300) {
            return false;
        }
        if (iD >= 300 && iD < 400) {
            return false;
        }
        if (iD >= 400 && iD < 500) {
            return false;
        }
        if (iD >= 500 && iD < 600) {
            return iD != 504 && i < 2;
        }
        if (iD >= 0) {
            return false;
        }
        String strA = dVar.a();
        if (strA != null) {
            String lowerCase = strA.toLowerCase();
            if (lowerCase.contains("malformed url") || lowerCase.contains("invalid method") || lowerCase.contains("unable to resolve host") || lowerCase.contains("unknown host") || (lowerCase.contains("failed to create connection") && i > 1)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x016f A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x018d A[Catch: all -> 0x0191, TRY_LEAVE, TryCatch #0 {all -> 0x0191, blocks: (B:88:0x0175, B:90:0x017b, B:92:0x017e, B:93:0x018d), top: B:106:0x0175, outer: #4 }] */
    private static d c(c cVar) {
        int iA;
        String strJ = cVar.j();
        String strD = cVar.d() != null ? cVar.d() : "GET";
        byte[] bArrG = cVar.g();
        Map mapH = cVar.h();
        HttpURLConnection httpURLConnection = null;
        try {
            Object objE = cVar.e();
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) (objE != null ? ((Network) objE).openConnection(new URL(strJ)) : new URL(strJ).openConnection());
            try {
                httpURLConnection2.setRequestMethod(strD);
                httpURLConnection2.setConnectTimeout(cVar.a() >= 0 ? cVar.a() : 30000);
                httpURLConnection2.setReadTimeout(cVar.f() >= 0 ? cVar.f() : 30000);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setInstanceFollowRedirects(cVar.k());
                if (mapH != null && !mapH.isEmpty()) {
                    for (Map$Entry map$Entry : mapH.entrySet()) {
                        String str = (String) map$Entry.getKey();
                        String str2 = (String) map$Entry.getValue();
                        if (str != null && str2 != null) {
                            httpURLConnection2.setRequestProperty(str, str2);
                        }
                    }
                }
                if (httpURLConnection2 instanceof HttpsURLConnection) {
                    a((HttpsURLConnection) httpURLConnection2, cVar.i(), cVar.c());
                }
                if (bArrG != null && bArrG.length > 0) {
                    httpURLConnection2.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection2.getOutputStream();
                    try {
                        outputStream.write(bArrG);
                        outputStream.flush();
                        outputStream.close();
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                int responseCode = httpURLConnection2.getResponseCode();
                try {
                    d dVar = new d(strJ);
                    dVar.a(responseCode);
                    Map<String, List<String>> headerFields = httpURLConnection2.getHeaderFields();
                    if (headerFields != null) {
                        for (Map$Entry<String, List<String>> map$Entry2 : headerFields.entrySet()) {
                            if (map$Entry2.getKey() != null) {
                                dVar.a(map$Entry2.getKey(), a(map$Entry2.getValue()));
                            }
                        }
                    }
                    byte[] bArrA = a(httpURLConnection2, responseCode, 10485760L);
                    dVar.a(bArrA != null ? bArrA : new byte[0]);
                    dVar.a((bArrA == null || bArrA.length <= 0) ? "" : new String(bArrA, "UTF-8"));
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Throwable unused) {
                    }
                    return dVar;
                } catch (Throwable th3) {
                    iA = responseCode;
                    th = th3;
                    httpURLConnection = httpURLConnection2;
                    try {
                        cn.jiguang.commons.w.a.f("JHttpUtils", "execute request error: " + th.getMessage());
                        d dVar2 = new d(strJ);
                        if (iA == -1) {
                            iA = a(httpURLConnection);
                        }
                        if (th instanceof f) {
                            a(dVar2, th);
                        } else if (httpURLConnection != null) {
                            try {
                                byte[] bArrA2 = a(httpURLConnection, iA, 10485760L);
                                if (bArrA2 == null || bArrA2.length <= 0) {
                                    a(dVar2, th);
                                } else {
                                    dVar2.a(iA);
                                    dVar2.a(bArrA2);
                                    dVar2.a(new String(bArrA2, "UTF-8"));
                                }
                            } catch (Throwable unused2) {
                                a(dVar2, th);
                                return dVar2;
                            }
                        } else {
                            a(dVar2, th);
                        }
                        return dVar2;
                    } finally {
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable unused3) {
                            }
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                iA = -1;
            }
        } catch (Throwable th5) {
            th = th5;
            iA = -1;
        }
    }

    private static d d(c cVar) {
        String strJ = cVar.j();
        String strD = cVar.d() != null ? cVar.d() : "POST";
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (int i = 1; i <= 3; i++) {
            try {
                a("POST".equalsIgnoreCase(strD), i, strJ);
                d dVarC = c(cVar);
                if (a(dVarC)) {
                    a(i, jCurrentTimeMillis);
                    cVar.a((Object) null);
                    return dVarC;
                }
                if (!a(dVarC, i)) {
                    a(i, dVarC.d(), dVarC.a());
                    cVar.a((Object) null);
                    return dVarC;
                }
                if (i < 3) {
                    long jA = a(i);
                    a(i, jA, dVarC.a());
                    c(jA);
                }
            } catch (Throwable th) {
                cVar.a((Object) null);
                throw th;
            }
        }
        a(jCurrentTimeMillis);
        d dVar = new d(strJ);
        dVar.a(-1);
        dVar.a("all retry attempts failed");
        cVar.a((Object) null);
        return dVar;
    }

    public static d e(c cVar) {
        if (cVar == null) {
            return null;
        }
        cVar.c("POST");
        return a(cVar);
    }

    private static long a(int i) {
        long jMin = Math.min((long) (Math.pow(2.0d, i - 1) * 1000.0d), 30000L);
        return Math.max(jMin + ((long) (jMin * 0.1d * (Math.random() - 0.5d))), 100L);
    }

    public static d a(c cVar) {
        d dVar;
        String str;
        if (cVar == null) {
            dVar = new d("");
            dVar.a(-1);
            str = "request is null";
        } else {
            String strJ = cVar.j();
            if (TextUtils.isEmpty(strJ)) {
                dVar = new d("");
                dVar.a(-1);
                str = "url is null or empty";
            } else if (!p.e().m()) {
                dVar = new d(strJ);
                dVar.a(-1);
                str = "no auth";
            } else {
                if (g.d()) {
                    return d(cVar);
                }
                dVar = new d(strJ);
                dVar.a(-1);
                str = "no network connection";
            }
        }
        dVar.a(str);
        return dVar;
    }

    private static String a(Throwable th) {
        if (th == null) {
            return "CLIENT_EXCEPTION|Unknown|null exception";
        }
        String name = th.getClass().getName();
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        return "CLIENT_EXCEPTION|" + name + "|" + message.replace("|", "||");
    }

    private static String a(List list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        if (list.size() == 1) {
            return (String) list.get(0);
        }
        StringBuilder sb = new StringBuilder(list.size() * 25);
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append((String) list.get(i));
        }
        return sb.toString();
    }

    private static SecureRandom a() {
        ThreadLocal threadLocal = a;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        SecureRandom secureRandom = weakReference != null ? (SecureRandom) weakReference.get() : null;
        if (secureRandom != null) {
            return secureRandom;
        }
        SecureRandom secureRandom2 = new SecureRandom();
        threadLocal.set(new WeakReference(secureRandom2));
        return secureRandom2;
    }

    private static void a(int i, int i2, String str) {
        String[] strArrC;
        if (a(str) && (strArrC = c(str)) != null && strArrC.length >= 2) {
            str = strArrC[1];
        }
        cn.jiguang.commons.w.a.f("JHttpUtils", String.format("not retrying on attempt %d, response code:%d, error:%s", Integer.valueOf(i), Integer.valueOf(i2), str));
    }

    private static void a(int i, long j) {
        cn.jiguang.commons.w.a.a("JHttpUtils", String.format("http request successful on attempt %d, total time:%dms", Integer.valueOf(i), Long.valueOf(System.currentTimeMillis() - j)));
    }

    private static void a(int i, long j, String str) {
        cn.jiguang.commons.w.a.a("JHttpUtils", String.format("request failed, retrying in %dms%s", Long.valueOf(j), str != null ? ", error:".concat(str) : ""));
    }

    private static void a(long j) {
        cn.jiguang.commons.w.a.f("JHttpUtils", String.format("all retry attempts failed after %dms total time", Long.valueOf(System.currentTimeMillis() - j)));
    }

    private static void a(d dVar, Throwable th) {
        dVar.a(-1);
        try {
            String strA = a(th);
            dVar.a(strA.getBytes("UTF-8"));
            dVar.a(strA);
        } catch (Throwable unused) {
            dVar.a(new byte[0]);
            dVar.a("");
        }
    }

    private static void a(HttpsURLConnection httpsURLConnection, X509TrustManager x509TrustManager, HostnameVerifier hostnameVerifier) {
        if (x509TrustManager != null) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, new TrustManager[]{x509TrustManager}, a());
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
            } catch (Throwable th) {
                cn.jiguang.commons.w.a.f("JHttpUtils", "set ssl config error:" + th.getMessage());
                return;
            }
        }
        if (hostnameVerifier != null) {
            httpsURLConnection.setHostnameVerifier(hostnameVerifier);
        } else {
            httpsURLConnection.setHostnameVerifier(new a(httpsURLConnection.getURL().getHost()));
        }
    }

    private static void a(boolean z, int i, String str) {
        cn.jiguang.commons.w.a.a("JHttpUtils", String.format("http request attempt %d/%d, method:%s, url:%s", Integer.valueOf(i), 3, z ? "POST" : "other", str));
    }

    private static boolean a(d dVar) {
        return dVar != null && dVar.d() == 200;
    }

    private static int a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return -1;
        }
        try {
            return httpURLConnection.getResponseCode();
        } catch (Exception unused) {
            return -1;
        }
    }

    public static boolean a(String str) {
        return str != null && str.startsWith("CLIENT_EXCEPTION|");
    }

    private static byte[] a(InputStream inputStream, long j) throws IOException {
        if (inputStream == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(1048576, 32768));
        byte[] bArr = new byte[4096];
        long j2 = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            j2 += (long) i;
            if (j2 > j) {
                throw new f(j2, j);
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    private static byte[] a(HttpURLConnection httpURLConnection, int i, long j) throws IOException {
        InputStream inputStream;
        if (httpURLConnection == null) {
            return new byte[0];
        }
        InputStream errorStream = null;
        try {
            if (i == -1 || i >= 400) {
                try {
                    errorStream = httpURLConnection.getErrorStream();
                } catch (Throwable unused) {
                }
                if (errorStream == null) {
                    inputStream = httpURLConnection.getInputStream();
                    errorStream = inputStream;
                }
            } else {
                try {
                    errorStream = httpURLConnection.getInputStream();
                } catch (Throwable unused2) {
                }
                if (errorStream == null) {
                    inputStream = httpURLConnection.getErrorStream();
                    errorStream = inputStream;
                }
            }
        } catch (Throwable unused3) {
        }
        if (errorStream == null) {
            return new byte[0];
        }
        try {
            byte[] bArrA = a(errorStream, j);
            errorStream.close();
            return bArrA;
        } catch (Throwable th) {
            try {
                errorStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void c(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public static String[] c(String str) {
        if (!a(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\|", 3);
        if (strArrSplit.length < 3) {
            return null;
        }
        return new String[]{strArrSplit[1], strArrSplit[2].replace("||", "|")};
    }
}
