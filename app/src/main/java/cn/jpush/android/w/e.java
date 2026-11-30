package cn.jpush.android.w;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.ad.p;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import com.bluetrum.devicemanager.cmd.Command;
import defpackage.wt3;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    public static final String a = cn.jpush.android.ad.e.b(new byte[]{32, 0, 14, Command.COMMAND_LANGUAGE, Command.COMMAND_IN_EAR_DETECT, Command.COMMAND_IN_EAR_DETECT, Command.COMMAND_GESTURE_DISABLED, 1, Command.INFO_PRODUCT_COLOR, Command.COMMAND_AUTO_ANSWER});
    public static final String b = cn.jpush.android.ad.e.b(new byte[]{66, 93, 99});

    /* JADX WARN: Code duplicated, block: B:107:0x021d A[Catch: all -> 0x0228, TryCatch #2 {all -> 0x0228, blocks: (B:105:0x0211, B:107:0x021d, B:108:0x0224, B:117:0x0244, B:111:0x022c, B:113:0x0230, B:114:0x0238, B:116:0x023c), top: B:134:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x022c A[Catch: all -> 0x0228, TryCatch #2 {all -> 0x0228, blocks: (B:105:0x0211, B:107:0x021d, B:108:0x0224, B:117:0x0244, B:111:0x022c, B:113:0x0230, B:114:0x0238, B:116:0x023c), top: B:134:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0230 A[Catch: all -> 0x0228, TryCatch #2 {all -> 0x0228, blocks: (B:105:0x0211, B:107:0x021d, B:108:0x0224, B:117:0x0244, B:111:0x022c, B:113:0x0230, B:114:0x0238, B:116:0x023c), top: B:134:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0238 A[Catch: all -> 0x0228, TryCatch #2 {all -> 0x0228, blocks: (B:105:0x0211, B:107:0x021d, B:108:0x0224, B:117:0x0244, B:111:0x022c, B:113:0x0230, B:114:0x0238, B:116:0x023c), top: B:134:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x023c A[Catch: all -> 0x0228, TryCatch #2 {all -> 0x0228, blocks: (B:105:0x0211, B:107:0x021d, B:108:0x0224, B:117:0x0244, B:111:0x022c, B:113:0x0230, B:114:0x0238, B:116:0x023c), top: B:134:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0244 A[Catch: all -> 0x0228, TRY_LEAVE, TryCatch #2 {all -> 0x0228, blocks: (B:105:0x0211, B:107:0x021d, B:108:0x0224, B:117:0x0244, B:111:0x022c, B:113:0x0230, B:114:0x0238, B:116:0x023c), top: B:134:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0262  */
    /* JADX WARN: Code duplicated, block: B:57:0x0137  */
    /* JADX WARN: Code duplicated, block: B:73:0x0175  */
    /* JADX WARN: Code duplicated, block: B:87:0x019a A[Catch: all -> 0x018b, IOException -> 0x018f, MalformedURLException -> 0x0193, TryCatch #14 {MalformedURLException -> 0x0193, IOException -> 0x018f, all -> 0x018b, blocks: (B:64:0x015c, B:77:0x017c, B:79:0x0182, B:87:0x019a, B:89:0x01aa), top: B:149:0x015c }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c4 A[PHI: r1 r8 r10 r11
  0x01c4: PHI (r1v10 ??) = (r1v25 ??), (r1v26 ??), (r1v27 ??) binds: [B:100:0x0209, B:123:0x028c, B:90:0x01bb] A[DONT_GENERATE, DONT_INLINE]
  0x01c4: PHI (r8v8 java.io.InputStream) = (r8v3 java.io.InputStream), (r8v6 java.io.InputStream), (r8v15 java.io.InputStream) binds: [B:100:0x0209, B:123:0x028c, B:90:0x01bb] A[DONT_GENERATE, DONT_INLINE]
  0x01c4: PHI (r10v11 java.net.HttpURLConnection) = (r10v14 java.net.HttpURLConnection), (r10v15 java.net.HttpURLConnection), (r10v16 java.net.HttpURLConnection) binds: [B:100:0x0209, B:123:0x028c, B:90:0x01bb] A[DONT_GENERATE, DONT_INLINE]
  0x01c4: PHI (r11v10 java.io.OutputStream) = (r11v24 java.io.OutputStream), (r11v25 java.io.OutputStream), (r11v26 java.io.OutputStream) binds: [B:100:0x0209, B:123:0x028c, B:90:0x01bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x0244, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v0, types: [cn.jpush.android.w.c] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static d a(Context context, c cVar, boolean z, boolean z2) throws Throwable {
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        HttpURLConnection httpURLConnection2;
        OutputStream outputStream2;
        String str;
        OutputStream outputStream3;
        HttpURLConnection httpURLConnection3;
        ?? r1;
        InputStream inputStream4;
        OutputStream outputStream4;
        int i;
        HttpsURLConnection httpsURLConnection;
        HostnameVerifier aVar;
        int length;
        OutputStream outputStream5;
        byte[] bArrA;
        int i2;
        ?? r2;
        String str2;
        ?? r3 = cVar;
        InputStream errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        errorStream = null;
        HttpURLConnection httpURLConnection4 = null;
        errorStream = null;
        if (r3 == 0) {
            return null;
        }
        d dVar = new d(r3.a());
        ?? r11 = 3006;
        if (JCoreHelper.isAuth(context)) {
            ?? IsContinueBusiness = JCoreHelper.isContinueBusiness(context);
            Logger.w("HttpUtils", " https sdk continueBusiness=" + IsContinueBusiness);
            try {
                if (IsContinueBusiness != 0) {
                    try {
                        HttpURLConnection httpURLConnectionA = a(context, r3.a());
                        try {
                            URL url = httpURLConnectionA.getURL();
                            Logger.v("HttpUtils", "host:" + url.getHost() + ",port:" + url.getPort());
                            a((c) r3, httpURLConnectionA);
                            if (httpURLConnectionA instanceof HttpsURLConnection) {
                                try {
                                    if (r3.f() != null) {
                                        SSLContext sSLContext = SSLContext.getInstance(b);
                                        i = 0;
                                        try {
                                            sSLContext.init(null, new TrustManager[]{r3.f()}, new SecureRandom());
                                            ((HttpsURLConnection) httpURLConnectionA).setSSLSocketFactory(sSLContext.getSocketFactory());
                                        } catch (Throwable th) {
                                            th = th;
                                            Logger.ww("HttpUtils", "set ssl config error:" + th.getMessage());
                                        }
                                    } else {
                                        i = 0;
                                    }
                                    if (r3.g() != null) {
                                        httpsURLConnection = (HttpsURLConnection) httpURLConnectionA;
                                        aVar = r3.g();
                                    } else {
                                        httpsURLConnection = (HttpsURLConnection) httpURLConnectionA;
                                        aVar = new a(httpURLConnectionA.getURL().getHost());
                                    }
                                    httpsURLConnection.setHostnameVerifier(aVar);
                                } catch (Throwable th2) {
                                    th = th2;
                                    i = 0;
                                }
                            } else {
                                i = 0;
                            }
                            if (z || z2) {
                                httpURLConnectionA.setRequestMethod(z2 ? "PUT" : "POST");
                                httpURLConnectionA.setDoOutput(true);
                                httpURLConnectionA.setDoInput(true);
                                httpURLConnectionA.setUseCaches(r3.d());
                                byte[] bArrH = r3.h();
                                if (bArrH != null) {
                                    length = bArrH.length;
                                    outputStream5 = httpURLConnectionA.getOutputStream();
                                    try {
                                        outputStream5.write(bArrH);
                                        outputStream5 = outputStream5;
                                    } catch (MalformedURLException e) {
                                        e = e;
                                        inputStream3 = null;
                                        httpURLConnection2 = httpURLConnectionA;
                                        outputStream2 = outputStream5;
                                        Logger.w("HttpUtils", "http post  error:" + e.getMessage());
                                        dVar.a(wt3.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED);
                                        dVar.a("MalformedURLException");
                                        p.a((Closeable) errorStream);
                                        p.a((Closeable) inputStream3);
                                        p.a(outputStream2);
                                        r1 = inputStream3;
                                        httpURLConnection3 = httpURLConnection2;
                                        outputStream3 = outputStream2;
                                        r3 = inputStream3;
                                        IsContinueBusiness = httpURLConnection2;
                                        r11 = outputStream2;
                                        if (httpURLConnection2 != null) {
                                            httpURLConnection3.disconnect();
                                            r3 = r1;
                                            IsContinueBusiness = httpURLConnection3;
                                            r11 = outputStream3;
                                        }
                                        return dVar;
                                    } catch (IOException e2) {
                                        e = e2;
                                        inputStream4 = null;
                                        inputStream2 = null;
                                        outputStream4 = outputStream5;
                                        httpURLConnection4 = httpURLConnectionA;
                                        r3 = inputStream4;
                                        r11 = outputStream4;
                                        try {
                                            dVar.a(2998);
                                            dVar.a("网络错误");
                                            if (e instanceof SocketTimeoutException) {
                                                dVar.a(3001);
                                                str = "请求超时";
                                            } else {
                                                if (e instanceof UnknownHostException) {
                                                    if (e instanceof SSLHandshakeException) {
                                                        dVar.a(3005);
                                                        str = "SSL失败";
                                                    } else {
                                                        Logger.w("HttpUtils", "http post IOException error:" + e.getMessage());
                                                        p.a((Closeable) inputStream2);
                                                        p.a((Closeable) r3);
                                                        p.a((Closeable) r11);
                                                        if (httpURLConnection4 != null) {
                                                            httpURLConnection4.disconnect();
                                                        }
                                                    }
                                                    return dVar;
                                                }
                                                dVar.a(3003);
                                                str = "域名无效";
                                            }
                                            dVar.a(str);
                                            Logger.w("HttpUtils", "http post IOException error:" + e.getMessage());
                                            p.a((Closeable) inputStream2);
                                            p.a((Closeable) r3);
                                            p.a((Closeable) r11);
                                            if (httpURLConnection4 != null) {
                                                httpURLConnection4.disconnect();
                                            }
                                            return dVar;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            IsContinueBusiness = httpURLConnection4;
                                            errorStream = inputStream2;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        inputStream = null;
                                        httpURLConnection = httpURLConnectionA;
                                        outputStream = outputStream5;
                                        Logger.w("HttpUtils", "http post Exception error:" + th);
                                        dVar.a(3006);
                                        dVar.a("UNKnow execption" + th.getMessage());
                                        p.a((Closeable) errorStream);
                                        p.a((Closeable) inputStream);
                                        p.a(outputStream);
                                        r1 = inputStream;
                                        httpURLConnection3 = httpURLConnection;
                                        outputStream3 = outputStream;
                                        r3 = inputStream;
                                        IsContinueBusiness = httpURLConnection;
                                        r11 = outputStream;
                                        if (httpURLConnection != null) {
                                            httpURLConnection3.disconnect();
                                            r3 = r1;
                                            IsContinueBusiness = httpURLConnection3;
                                            r11 = outputStream3;
                                        }
                                        return dVar;
                                    }
                                } else {
                                    outputStream5 = null;
                                    length = i;
                                }
                                int responseCode = httpURLConnectionA.getResponseCode();
                                dVar.a(responseCode);
                                try {
                                    inputStream2 = httpURLConnectionA.getInputStream();
                                } catch (Throwable th5) {
                                    Logger.d("HttpUtils", "get input stream error:" + th5.getMessage());
                                    inputStream2 = null;
                                }
                                try {
                                    if (r3.j() || inputStream2 == null) {
                                        bArrA = null;
                                    } else {
                                        try {
                                            bArrA = a(inputStream2);
                                            if (bArrA != null) {
                                                try {
                                                    if (r3.k()) {
                                                        bArrA = p.a(bArrA);
                                                    }
                                                } catch (Throwable unused) {
                                                }
                                            }
                                        } catch (Throwable unused2) {
                                            bArrA = null;
                                        }
                                    }
                                    if (bArrA == null && responseCode != 200 && r3.e()) {
                                        errorStream = httpURLConnectionA.getErrorStream();
                                        bArrA = a(errorStream);
                                    }
                                    if (bArrA != null) {
                                        int length2 = bArrA.length;
                                        dVar.a(new String(bArrA, "UTF-8"));
                                        i2 = length2;
                                        r2 = "UTF-8";
                                    } else {
                                        i2 = i;
                                        r2 = r3;
                                    }
                                    JCoreHelper.netMonitor(context, cVar.a(), cVar.l(), length, i2);
                                    a(httpURLConnectionA, dVar);
                                    p.a((Closeable) inputStream2);
                                    p.a((Closeable) errorStream);
                                    p.a(outputStream5);
                                    r1 = r2;
                                    httpURLConnection3 = httpURLConnectionA;
                                    outputStream3 = outputStream5;
                                } catch (MalformedURLException e3) {
                                    e = e3;
                                    inputStream3 = errorStream;
                                    errorStream = inputStream2;
                                    httpURLConnection2 = httpURLConnectionA;
                                    outputStream2 = outputStream5;
                                    Logger.w("HttpUtils", "http post  error:" + e.getMessage());
                                    dVar.a(wt3.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED);
                                    dVar.a("MalformedURLException");
                                    p.a((Closeable) errorStream);
                                    p.a((Closeable) inputStream3);
                                    p.a(outputStream2);
                                    r1 = inputStream3;
                                    httpURLConnection3 = httpURLConnection2;
                                    outputStream3 = outputStream2;
                                    r3 = inputStream3;
                                    IsContinueBusiness = httpURLConnection2;
                                    r11 = outputStream2;
                                    if (httpURLConnection2 != null) {
                                    }
                                    return dVar;
                                } catch (IOException e4) {
                                    e = e4;
                                    inputStream4 = errorStream;
                                    outputStream4 = outputStream5;
                                    httpURLConnection4 = httpURLConnectionA;
                                    r3 = inputStream4;
                                    r11 = outputStream4;
                                    dVar.a(2998);
                                    dVar.a("网络错误");
                                    if (e instanceof SocketTimeoutException) {
                                        dVar.a(3001);
                                        str = "请求超时";
                                    } else {
                                        if (e instanceof UnknownHostException) {
                                            if (e instanceof SSLHandshakeException) {
                                                dVar.a(3005);
                                                str = "SSL失败";
                                            } else {
                                                Logger.w("HttpUtils", "http post IOException error:" + e.getMessage());
                                                p.a((Closeable) inputStream2);
                                                p.a((Closeable) r3);
                                                p.a((Closeable) r11);
                                                if (httpURLConnection4 != null) {
                                                    httpURLConnection4.disconnect();
                                                }
                                            }
                                            return dVar;
                                        }
                                        dVar.a(3003);
                                        str = "域名无效";
                                    }
                                    dVar.a(str);
                                    Logger.w("HttpUtils", "http post IOException error:" + e.getMessage());
                                    p.a((Closeable) inputStream2);
                                    p.a((Closeable) r3);
                                    p.a((Closeable) r11);
                                    if (httpURLConnection4 != null) {
                                        httpURLConnection4.disconnect();
                                    }
                                    return dVar;
                                } catch (Throwable th6) {
                                    th = th6;
                                    inputStream = errorStream;
                                    errorStream = inputStream2;
                                    httpURLConnection = httpURLConnectionA;
                                    outputStream = outputStream5;
                                    Logger.w("HttpUtils", "http post Exception error:" + th);
                                    dVar.a(3006);
                                    dVar.a("UNKnow execption" + th.getMessage());
                                    p.a((Closeable) errorStream);
                                    p.a((Closeable) inputStream);
                                    p.a(outputStream);
                                    r1 = inputStream;
                                    httpURLConnection3 = httpURLConnection;
                                    outputStream3 = outputStream;
                                    r3 = inputStream;
                                    IsContinueBusiness = httpURLConnection;
                                    r11 = outputStream;
                                    if (httpURLConnection != null) {
                                    }
                                    return dVar;
                                }
                                httpURLConnection3.disconnect();
                                r3 = r1;
                                IsContinueBusiness = httpURLConnection3;
                                r11 = outputStream3;
                            } else {
                                outputStream5 = null;
                                length = i;
                                int responseCode2 = httpURLConnectionA.getResponseCode();
                                dVar.a(responseCode2);
                                inputStream2 = httpURLConnectionA.getInputStream();
                                if (r3.j()) {
                                    bArrA = null;
                                } else {
                                    bArrA = null;
                                }
                                if (bArrA == null) {
                                    errorStream = httpURLConnectionA.getErrorStream();
                                    bArrA = a(errorStream);
                                }
                                if (bArrA != null) {
                                    int length3 = bArrA.length;
                                    dVar.a(new String(bArrA, "UTF-8"));
                                    i2 = length3;
                                    r2 = "UTF-8";
                                } else {
                                    i2 = i;
                                    r2 = r3;
                                }
                                JCoreHelper.netMonitor(context, cVar.a(), cVar.l(), length, i2);
                                a(httpURLConnectionA, dVar);
                                p.a((Closeable) inputStream2);
                                p.a((Closeable) errorStream);
                                p.a(outputStream5);
                                r1 = r2;
                                httpURLConnection3 = httpURLConnectionA;
                                outputStream3 = outputStream5;
                                httpURLConnection3.disconnect();
                                r3 = r1;
                                IsContinueBusiness = httpURLConnection3;
                                r11 = outputStream3;
                            }
                        } catch (MalformedURLException e5) {
                            e = e5;
                            inputStream3 = null;
                            outputStream2 = null;
                            httpURLConnection2 = httpURLConnectionA;
                        } catch (IOException e6) {
                            e = e6;
                            inputStream4 = null;
                            inputStream2 = null;
                            outputStream4 = null;
                        } catch (Throwable th7) {
                            th = th7;
                            inputStream = null;
                            outputStream = null;
                            httpURLConnection = httpURLConnectionA;
                        }
                    } catch (MalformedURLException e7) {
                        e = e7;
                        inputStream3 = null;
                        httpURLConnection2 = null;
                        outputStream2 = null;
                    } catch (IOException e8) {
                        e = e8;
                        r3 = 0;
                        inputStream2 = null;
                        r11 = 0;
                    } catch (Throwable th8) {
                        th = th8;
                        inputStream = null;
                        httpURLConnection = null;
                        outputStream = null;
                    }
                    return dVar;
                }
                Logger.w("HttpUtils", " https sdk limit");
                dVar.a(3006);
                str2 = "https sdk limit";
            } catch (Throwable th9) {
                th = th9;
            }
            p.a((Closeable) errorStream);
            p.a((Closeable) r3);
            p.a((Closeable) r11);
            if (IsContinueBusiness != 0) {
                IsContinueBusiness.disconnect();
            }
            throw th;
        }
        dVar.a(3006);
        str2 = "user not auth!!!";
        dVar.a(str2);
        return dVar;
    }

    public static d a(Context context, c cVar) {
        return a(context, cVar, true, false);
    }

    public static String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder("");
        if (map != null && map.size() > 0) {
            Iterator<Map$Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                try {
                    Map$Entry<String, String> next = it.next();
                    sb.append(next.getKey());
                    sb.append("=");
                    sb.append(URLEncoder.encode(next.getValue(), "UTF-8"));
                    if (it.hasNext()) {
                        sb.append("&");
                    }
                } catch (Exception unused) {
                }
            }
        }
        return sb.toString();
    }

    public static HttpURLConnection a(Context context, String str) {
        return (HttpURLConnection) new URL(str).openConnection();
    }

    private static void a(c cVar, HttpURLConnection httpURLConnection) {
        if (cVar == null || httpURLConnection == null) {
            return;
        }
        a(cVar.i(), httpURLConnection);
        if (cVar.b() >= 0) {
            httpURLConnection.setConnectTimeout(cVar.b());
        }
        if (cVar.c() >= 0) {
            httpURLConnection.setReadTimeout(cVar.c());
        }
    }

    private static void a(HttpURLConnection httpURLConnection, d dVar) {
        if (dVar == null || httpURLConnection == null) {
            return;
        }
        dVar.a(httpURLConnection.getResponseCode());
        dVar.b(httpURLConnection.getResponseCode());
        dVar.a("expires", httpURLConnection.getHeaderField("Expires"));
        dVar.a("cache-control", httpURLConnection.getHeaderField("Cache-Control"));
    }

    public static void a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        if (map == null || map.size() == 0 || httpURLConnection == null) {
            return;
        }
        for (Map$Entry<String, String> map$Entry : map.entrySet()) {
            if (!TextUtils.isEmpty(map$Entry.getKey())) {
                httpURLConnection.setRequestProperty(map$Entry.getKey(), map$Entry.getValue());
            }
        }
    }

    public static byte[] a(InputStream inputStream) {
        return p.b(inputStream);
    }
}
