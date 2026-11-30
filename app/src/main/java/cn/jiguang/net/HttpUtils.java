package cn.jiguang.net;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.al.c;
import cn.jiguang.al.d;
import cn.jiguang.av.b;
import cn.jiguang.av.e;
import cn.jiguang.av.k;
import cn.jiguang.av.x;
import cn.jiguang.w.f;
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
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class HttpUtils {
    public static final String b;
    public static final String a = k.b(new byte[]{66, 93, 99});
    private static volatile SSLSocketFactory c = null;
    private static final Object d = new Object();

    static {
        try {
            System.setProperty("http.keepAlive", "true");
            System.setProperty("http.maxConnections", "5");
            System.setProperty("http.keepAliveDuration", "60000");
            f.c("HttpUtils", "HTTP Keep-Alive enabled: duration=60s, maxConn=5");
        } catch (Throwable th) {
            f.i("HttpUtils", "Failed to set HTTP Keep-Alive properties: " + th.getMessage());
        }
        b = k.b(new byte[]{32, 0, 14, Command.COMMAND_LANGUAGE, Command.COMMAND_IN_EAR_DETECT, Command.COMMAND_IN_EAR_DETECT, Command.COMMAND_GESTURE_DISABLED, 1, Command.INFO_PRODUCT_COLOR, Command.COMMAND_AUTO_ANSWER});
    }

    private static SSLSocketFactory a() {
        if (c == null) {
            synchronized (d) {
                try {
                    if (c == null) {
                        try {
                            SSLContext sSLContext = SSLContext.getInstance(a);
                            sSLContext.init(null, null, null);
                            c = sSLContext.getSocketFactory();
                            f.c("HttpUtils", "Created cached SSLSocketFactory");
                        } catch (Throwable th) {
                            f.i("HttpUtils", "Failed to create cached SSLSocketFactory: " + th.getMessage());
                            c = (SSLSocketFactory) SSLSocketFactory.getDefault();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return c;
    }

    public static String appendParaToUrl(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.contains("?")) {
            sb.append("&");
        } else {
            sb.append("?");
        }
        sb.append(str2);
        sb.append("=");
        sb.append(str3);
        return sb.toString();
    }

    public static HttpURLConnection getHttpURLConnectionWithProxy(String str) {
        try {
            return (HttpURLConnection) new URL(str).openConnection();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getUrlWithParas(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        String strJoinParas = joinParas(map);
        if (!TextUtils.isEmpty(strJoinParas)) {
            sb.append("?");
            sb.append(strJoinParas);
        }
        return sb.toString();
    }

    public static String getUrlWithValueEncodeParas(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        String strJoinParasWithEncodedValue = joinParasWithEncodedValue(map);
        if (!TextUtils.isEmpty(strJoinParasWithEncodedValue)) {
            sb.append("?");
            sb.append(strJoinParasWithEncodedValue);
        }
        return sb.toString();
    }

    public static void httpGet(Context context, HttpRequest httpRequest, HttpUtils$HttpListener httpUtils$HttpListener) {
        new HttpUtils$a(context, httpUtils$HttpListener).execute(httpRequest);
    }

    public static String httpGetString(Context context, String str) {
        HttpResponse httpResponseHttpGet = httpGet(context, new HttpRequest(str));
        if (httpResponseHttpGet == null) {
            return null;
        }
        return httpResponseHttpGet.getResponseBody();
    }

    public static HttpResponse httpPost(Context context, String str) {
        return httpPost(context, new HttpRequest(str));
    }

    public static String httpPostString(Context context, String str) {
        HttpResponse httpResponseHttpPost = httpPost(context, new HttpRequest(str));
        if (httpResponseHttpPost == null) {
            return null;
        }
        return httpResponseHttpPost.getResponseBody();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0208 A[Catch: all -> 0x01f6, IOException -> 0x01fb, MalformedURLException -> 0x0200, TryCatch #12 {MalformedURLException -> 0x0200, IOException -> 0x01fb, all -> 0x01f6, blocks: (B:88:0x01c7, B:101:0x01e7, B:103:0x01ed, B:111:0x0208, B:112:0x0212), top: B:163:0x01c7 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x021e A[PHI: r12
  0x021e: PHI (r12v12 java.net.HttpURLConnection) = 
  (r12v9 java.net.HttpURLConnection)
  (r12v10 java.net.HttpURLConnection)
  (r12v11 java.net.HttpURLConnection)
  (r12v13 java.net.HttpURLConnection)
 binds: [B:117:0x025b, B:134:0x02b3, B:138:0x02e1, B:113:0x0215] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x026f A[Catch: all -> 0x025e, TryCatch #14 {all -> 0x025e, blocks: (B:115:0x0223, B:122:0x0263, B:124:0x026f, B:128:0x0282, B:132:0x0292, B:125:0x0277, B:127:0x027b, B:129:0x0286, B:131:0x028a, B:136:0x02b6), top: B:157:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0277 A[Catch: all -> 0x025e, TryCatch #14 {all -> 0x025e, blocks: (B:115:0x0223, B:122:0x0263, B:124:0x026f, B:128:0x0282, B:132:0x0292, B:125:0x0277, B:127:0x027b, B:129:0x0286, B:131:0x028a, B:136:0x02b6), top: B:157:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x027b A[Catch: all -> 0x025e, TryCatch #14 {all -> 0x025e, blocks: (B:115:0x0223, B:122:0x0263, B:124:0x026f, B:128:0x0282, B:132:0x0292, B:125:0x0277, B:127:0x027b, B:129:0x0286, B:131:0x028a, B:136:0x02b6), top: B:157:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0286 A[Catch: all -> 0x025e, TryCatch #14 {all -> 0x025e, blocks: (B:115:0x0223, B:122:0x0263, B:124:0x026f, B:128:0x0282, B:132:0x0292, B:125:0x0277, B:127:0x027b, B:129:0x0286, B:131:0x028a, B:136:0x02b6), top: B:157:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x028a A[Catch: all -> 0x025e, TryCatch #14 {all -> 0x025e, blocks: (B:115:0x0223, B:122:0x0263, B:124:0x026f, B:128:0x0282, B:132:0x0292, B:125:0x0277, B:127:0x027b, B:129:0x0286, B:131:0x028a, B:136:0x02b6), top: B:157:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0292 A[Catch: all -> 0x025e, TRY_LEAVE, TryCatch #14 {all -> 0x025e, blocks: (B:115:0x0223, B:122:0x0263, B:124:0x026f, B:128:0x0282, B:132:0x0292, B:125:0x0277, B:127:0x027b, B:129:0x0286, B:131:0x028a, B:136:0x02b6), top: B:157:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed A[Catch: all -> 0x00de, TryCatch #16 {all -> 0x00de, blocks: (B:32:0x00b5, B:34:0x00be, B:35:0x00da, B:41:0x00e7, B:43:0x00ed, B:44:0x00f1, B:45:0x00f5, B:38:0x00e0), top: B:158:0x00b5, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5 A[Catch: all -> 0x00de, TRY_LEAVE, TryCatch #16 {all -> 0x00de, blocks: (B:32:0x00b5, B:34:0x00be, B:35:0x00da, B:41:0x00e7, B:43:0x00ed, B:44:0x00f1, B:45:0x00f5, B:38:0x00e0), top: B:158:0x00b5, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0158  */
    /* JADX WARN: Code duplicated, block: B:80:0x018e A[Catch: all -> 0x019c, TRY_LEAVE, TryCatch #13 {all -> 0x019c, blocks: (B:77:0x017c, B:78:0x0188, B:80:0x018e), top: B:155:0x017c }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01e0  */
    /* JADX WARN: Instruction removed from duplicated block: B:132:0x0292, please report this as an issue */
    /* JADX WARN: Type inference failed for: r12v0, types: [cn.jiguang.al.c, java.net.HttpURLConnection] */
    public static HttpResponse httpResponse(Context context, HttpURLConnection httpURLConnection, HttpRequest httpRequest, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnectionWithProxy;
        InputStream inputStream;
        OutputStream outputStream;
        InputStream inputStream2;
        OutputStream outputStream2;
        InputStream inputStream3;
        OutputStream outputStream3;
        String str;
        SSLSocketFactory sSLSocketFactoryA;
        HostnameVerifier defaultHostVerifier;
        OutputStream outputStream4;
        InputStream inputStream4;
        byte[] inputStream5;
        InputStream errorStream = null;
        if (httpRequest == null) {
            return null;
        }
        HttpResponse httpResponse = new HttpResponse(httpRequest.getUrl());
        if (!b.a()) {
            httpResponse.setResponseCode(3006);
            httpResponse.setResponseBody("user not auth!!!");
            return httpResponse;
        }
        if (!z2 && !c.a().a(context)) {
            f.i("HttpUtils", " https sdk limit");
            httpResponse.setResponseCode(3006);
            httpResponse.setResponseBody("sdk limit");
            return httpResponse;
        }
        String strA = d.a().a(context, httpRequest, z);
        ?? A = c.a();
        A.a(httpRequest, z);
        try {
            if (httpURLConnection == null) {
                try {
                    httpURLConnectionWithProxy = getHttpURLConnectionWithProxy(httpRequest.getUrl());
                } catch (MalformedURLException e) {
                    e = e;
                    httpURLConnectionWithProxy = httpURLConnection;
                    inputStream3 = null;
                    outputStream3 = null;
                    f.i("HttpUtils", "http post  error:" + e.getMessage());
                    httpResponse.setResponseCode(wt3.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED);
                    httpResponse.setResponseBody("MalformedURLException");
                    x.a((Closeable) errorStream);
                    x.a((Closeable) inputStream3);
                    x.a(outputStream3);
                    if (httpURLConnectionWithProxy != null) {
                        httpURLConnectionWithProxy.disconnect();
                    }
                    d.a().a(context, strA, httpResponse);
                    c.a().a(httpRequest, z, httpResponse);
                    return httpResponse;
                } catch (IOException e2) {
                    e = e2;
                    httpURLConnectionWithProxy = httpURLConnection;
                    inputStream2 = null;
                    outputStream2 = null;
                    httpResponse.setResponseCode(2998);
                    httpResponse.setResponseBody("网络错误");
                    if (e instanceof SocketTimeoutException) {
                        httpResponse.setResponseCode(3001);
                        str = "请求超时";
                    } else {
                        if (e instanceof UnknownHostException) {
                            if (e instanceof SSLHandshakeException) {
                                httpResponse.setResponseCode(3005);
                                str = "SSL失败";
                            } else {
                                f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                                x.a((Closeable) errorStream);
                                x.a((Closeable) inputStream2);
                                x.a(outputStream2);
                                if (httpURLConnectionWithProxy != null) {
                                    httpURLConnectionWithProxy.disconnect();
                                }
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        }
                        httpResponse.setResponseCode(3003);
                        str = "域名无效";
                    }
                    httpResponse.setResponseBody(str);
                    f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                    x.a((Closeable) errorStream);
                    x.a((Closeable) inputStream2);
                    x.a(outputStream2);
                    if (httpURLConnectionWithProxy != null) {
                        httpURLConnectionWithProxy.disconnect();
                    }
                    d.a().a(context, strA, httpResponse);
                    c.a().a(httpRequest, z, httpResponse);
                    return httpResponse;
                } catch (Throwable th) {
                    th = th;
                    httpURLConnectionWithProxy = httpURLConnection;
                    inputStream = null;
                    outputStream = null;
                    f.i("HttpUtils", "http post Exception error:" + th);
                    httpResponse.setResponseCode(3006);
                    httpResponse.setResponseBody("UNKnow execption" + th.getMessage());
                    x.a((Closeable) errorStream);
                    x.a((Closeable) inputStream);
                    x.a(outputStream);
                    if (httpURLConnectionWithProxy != null) {
                        httpURLConnectionWithProxy.disconnect();
                    }
                    d.a().a(context, strA, httpResponse);
                    c.a().a(httpRequest, z, httpResponse);
                    return httpResponse;
                }
            } else {
                httpURLConnectionWithProxy = httpURLConnection;
            }
            try {
                URL url = httpURLConnectionWithProxy.getURL();
                int port = url.getPort();
                f.a("HttpUtils", "http url:" + httpRequest.getUrl());
                f.a("HttpUtils", "host:" + url.getHost() + ",port:" + port);
                a(httpRequest, httpURLConnectionWithProxy);
                if (httpURLConnectionWithProxy instanceof HttpsURLConnection) {
                    try {
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnectionWithProxy;
                        if (httpRequest.getSslTrustManager() != null) {
                            SSLContext sSLContext = SSLContext.getInstance(a);
                            sSLContext.init(null, new TrustManager[]{httpRequest.getSslTrustManager()}, new SecureRandom());
                            sSLSocketFactoryA = sSLContext.getSocketFactory();
                        } else {
                            sSLSocketFactoryA = a();
                            if (sSLSocketFactoryA != null) {
                            }
                            if (httpRequest.getHostnameVerifier() != null) {
                                defaultHostVerifier = httpRequest.getHostnameVerifier();
                            } else {
                                defaultHostVerifier = new DefaultHostVerifier(httpURLConnectionWithProxy.getURL().getHost());
                            }
                            httpsURLConnection.setHostnameVerifier(defaultHostVerifier);
                        }
                        httpsURLConnection.setSSLSocketFactory(sSLSocketFactoryA);
                        if (httpRequest.getHostnameVerifier() != null) {
                            defaultHostVerifier = httpRequest.getHostnameVerifier();
                        } else {
                            defaultHostVerifier = new DefaultHostVerifier(httpURLConnectionWithProxy.getURL().getHost());
                        }
                        httpsURLConnection.setHostnameVerifier(defaultHostVerifier);
                    } catch (Throwable th2) {
                        f.j("HttpUtils", "set ssl config error:" + th2.getMessage());
                    }
                }
                if (z || z2) {
                    httpURLConnectionWithProxy.setRequestMethod(z2 ? "PUT" : "POST");
                    httpURLConnectionWithProxy.setDoOutput(true);
                    httpURLConnectionWithProxy.setDoInput(true);
                    httpURLConnectionWithProxy.setUseCaches(httpRequest.isUseCaches());
                    byte[] paras = httpRequest.getParas();
                    if (paras != null) {
                        outputStream4 = httpURLConnectionWithProxy.getOutputStream();
                        try {
                            outputStream4.write(paras);
                        } catch (MalformedURLException e3) {
                            e = e3;
                            outputStream3 = outputStream4;
                            inputStream3 = null;
                            f.i("HttpUtils", "http post  error:" + e.getMessage());
                            httpResponse.setResponseCode(wt3.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED);
                            httpResponse.setResponseBody("MalformedURLException");
                            x.a((Closeable) errorStream);
                            x.a((Closeable) inputStream3);
                            x.a(outputStream3);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        } catch (IOException e4) {
                            e = e4;
                            outputStream2 = outputStream4;
                            inputStream2 = null;
                            httpResponse.setResponseCode(2998);
                            httpResponse.setResponseBody("网络错误");
                            if (e instanceof SocketTimeoutException) {
                                httpResponse.setResponseCode(3001);
                                str = "请求超时";
                            } else {
                                if (e instanceof UnknownHostException) {
                                    if (e instanceof SSLHandshakeException) {
                                        httpResponse.setResponseCode(3005);
                                        str = "SSL失败";
                                    } else {
                                        f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                                        x.a((Closeable) errorStream);
                                        x.a((Closeable) inputStream2);
                                        x.a(outputStream2);
                                        if (httpURLConnectionWithProxy != null) {
                                            httpURLConnectionWithProxy.disconnect();
                                        }
                                    }
                                    d.a().a(context, strA, httpResponse);
                                    c.a().a(httpRequest, z, httpResponse);
                                    return httpResponse;
                                }
                                httpResponse.setResponseCode(3003);
                                str = "域名无效";
                            }
                            httpResponse.setResponseBody(str);
                            f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                            x.a((Closeable) errorStream);
                            x.a((Closeable) inputStream2);
                            x.a(outputStream2);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        } catch (Throwable th3) {
                            th = th3;
                            outputStream = outputStream4;
                            inputStream = null;
                            f.i("HttpUtils", "http post Exception error:" + th);
                            httpResponse.setResponseCode(3006);
                            httpResponse.setResponseBody("UNKnow execption" + th.getMessage());
                            x.a((Closeable) errorStream);
                            x.a((Closeable) inputStream);
                            x.a(outputStream);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                            d.a().a(context, strA, httpResponse);
                            c.a().a(httpRequest, z, httpResponse);
                            return httpResponse;
                        }
                    } else {
                        outputStream4 = null;
                    }
                    if (z2 && !c.a().a(context)) {
                        httpResponse.setResponseCode(3006);
                        httpResponse.setResponseBody("sdk limit");
                        x.a((Closeable) null);
                        x.a((Closeable) null);
                        x.a(outputStream4);
                        httpURLConnectionWithProxy.disconnect();
                        return httpResponse;
                    }
                    int responseCode = httpURLConnectionWithProxy.getResponseCode();
                    try {
                        for (String str2 : httpURLConnectionWithProxy.getHeaderFields().keySet()) {
                            httpResponse.setResponseHeader(str2, httpURLConnectionWithProxy.getHeaderField(str2));
                        }
                    } catch (Throwable unused) {
                    }
                    httpResponse.setResponseCode(responseCode);
                    try {
                        inputStream4 = httpURLConnectionWithProxy.getInputStream();
                    } catch (Throwable th4) {
                        f.c("HttpUtils", "code:" + responseCode + ",get input stream error:" + th4.getMessage());
                        inputStream4 = null;
                    }
                    try {
                        if (httpRequest.isHaveRspData() || inputStream4 == null) {
                            inputStream5 = null;
                        } else {
                            try {
                                inputStream5 = readInputStream(inputStream4);
                                if (inputStream5 != null) {
                                    try {
                                        if (httpRequest.isRspDatazip()) {
                                            inputStream5 = x.b(inputStream5);
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            } catch (Throwable unused3) {
                                inputStream5 = null;
                            }
                        }
                        if (inputStream5 == null && responseCode != 200 && httpRequest.isNeedErrorInput()) {
                            errorStream = httpURLConnectionWithProxy.getErrorStream();
                            inputStream5 = readInputStream(errorStream);
                        }
                        if (inputStream5 != null) {
                            httpResponse.setResponseBody(new String(inputStream5, "UTF-8"));
                        }
                        a(httpURLConnectionWithProxy, httpResponse);
                        x.a((Closeable) inputStream4);
                        x.a((Closeable) errorStream);
                        x.a(outputStream4);
                    } catch (MalformedURLException e5) {
                        e = e5;
                        outputStream3 = outputStream4;
                        inputStream3 = errorStream;
                        errorStream = inputStream4;
                        f.i("HttpUtils", "http post  error:" + e.getMessage());
                        httpResponse.setResponseCode(wt3.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED);
                        httpResponse.setResponseBody("MalformedURLException");
                        x.a((Closeable) errorStream);
                        x.a((Closeable) inputStream3);
                        x.a(outputStream3);
                        if (httpURLConnectionWithProxy != null) {
                        }
                        d.a().a(context, strA, httpResponse);
                        c.a().a(httpRequest, z, httpResponse);
                        return httpResponse;
                    } catch (IOException e6) {
                        e = e6;
                        outputStream2 = outputStream4;
                        inputStream2 = errorStream;
                        errorStream = inputStream4;
                        httpResponse.setResponseCode(2998);
                        httpResponse.setResponseBody("网络错误");
                        if (e instanceof SocketTimeoutException) {
                            httpResponse.setResponseCode(3001);
                            str = "请求超时";
                        } else {
                            if (e instanceof UnknownHostException) {
                                if (e instanceof SSLHandshakeException) {
                                    httpResponse.setResponseCode(3005);
                                    str = "SSL失败";
                                } else {
                                    f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                                    x.a((Closeable) errorStream);
                                    x.a((Closeable) inputStream2);
                                    x.a(outputStream2);
                                    if (httpURLConnectionWithProxy != null) {
                                    }
                                }
                                d.a().a(context, strA, httpResponse);
                                c.a().a(httpRequest, z, httpResponse);
                                return httpResponse;
                            }
                            httpResponse.setResponseCode(3003);
                            str = "域名无效";
                        }
                        httpResponse.setResponseBody(str);
                        f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                        x.a((Closeable) errorStream);
                        x.a((Closeable) inputStream2);
                        x.a(outputStream2);
                        if (httpURLConnectionWithProxy != null) {
                        }
                        d.a().a(context, strA, httpResponse);
                        c.a().a(httpRequest, z, httpResponse);
                        return httpResponse;
                    } catch (Throwable th5) {
                        th = th5;
                        outputStream = outputStream4;
                        inputStream = errorStream;
                        errorStream = inputStream4;
                        f.i("HttpUtils", "http post Exception error:" + th);
                        httpResponse.setResponseCode(3006);
                        httpResponse.setResponseBody("UNKnow execption" + th.getMessage());
                        x.a((Closeable) errorStream);
                        x.a((Closeable) inputStream);
                        x.a(outputStream);
                        if (httpURLConnectionWithProxy != null) {
                        }
                        d.a().a(context, strA, httpResponse);
                        c.a().a(httpRequest, z, httpResponse);
                        return httpResponse;
                    }
                    httpURLConnectionWithProxy.disconnect();
                } else {
                    outputStream4 = null;
                    if (z2) {
                    }
                    int responseCode2 = httpURLConnectionWithProxy.getResponseCode();
                    while (r0.hasNext()) {
                        httpResponse.setResponseHeader(str2, httpURLConnectionWithProxy.getHeaderField(str2));
                    }
                    httpResponse.setResponseCode(responseCode2);
                    inputStream4 = httpURLConnectionWithProxy.getInputStream();
                    if (httpRequest.isHaveRspData()) {
                        inputStream5 = null;
                    } else {
                        inputStream5 = null;
                    }
                    if (inputStream5 == null) {
                        errorStream = httpURLConnectionWithProxy.getErrorStream();
                        inputStream5 = readInputStream(errorStream);
                    }
                    if (inputStream5 != null) {
                        httpResponse.setResponseBody(new String(inputStream5, "UTF-8"));
                    }
                    a(httpURLConnectionWithProxy, httpResponse);
                    x.a((Closeable) inputStream4);
                    x.a((Closeable) errorStream);
                    x.a(outputStream4);
                    httpURLConnectionWithProxy.disconnect();
                }
            } catch (MalformedURLException e7) {
                e = e7;
                inputStream3 = null;
                outputStream3 = null;
                f.i("HttpUtils", "http post  error:" + e.getMessage());
                httpResponse.setResponseCode(wt3.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED);
                httpResponse.setResponseBody("MalformedURLException");
                x.a((Closeable) errorStream);
                x.a((Closeable) inputStream3);
                x.a(outputStream3);
                if (httpURLConnectionWithProxy != null) {
                    httpURLConnectionWithProxy.disconnect();
                }
                d.a().a(context, strA, httpResponse);
                c.a().a(httpRequest, z, httpResponse);
                return httpResponse;
            } catch (IOException e8) {
                e = e8;
                inputStream2 = null;
                outputStream2 = null;
                httpResponse.setResponseCode(2998);
                httpResponse.setResponseBody("网络错误");
                if (e instanceof SocketTimeoutException) {
                    httpResponse.setResponseCode(3001);
                    str = "请求超时";
                } else {
                    if (e instanceof UnknownHostException) {
                        if (e instanceof SSLHandshakeException) {
                            httpResponse.setResponseCode(3005);
                            str = "SSL失败";
                        } else {
                            f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                            x.a((Closeable) errorStream);
                            x.a((Closeable) inputStream2);
                            x.a(outputStream2);
                            if (httpURLConnectionWithProxy != null) {
                                httpURLConnectionWithProxy.disconnect();
                            }
                        }
                        d.a().a(context, strA, httpResponse);
                        c.a().a(httpRequest, z, httpResponse);
                        return httpResponse;
                    }
                    httpResponse.setResponseCode(3003);
                    str = "域名无效";
                }
                httpResponse.setResponseBody(str);
                f.i("HttpUtils", "http post IOException error:" + e.getMessage());
                x.a((Closeable) errorStream);
                x.a((Closeable) inputStream2);
                x.a(outputStream2);
                if (httpURLConnectionWithProxy != null) {
                    httpURLConnectionWithProxy.disconnect();
                }
                d.a().a(context, strA, httpResponse);
                c.a().a(httpRequest, z, httpResponse);
                return httpResponse;
            } catch (Throwable th6) {
                th = th6;
                inputStream = null;
                outputStream = null;
                f.i("HttpUtils", "http post Exception error:" + th);
                httpResponse.setResponseCode(3006);
                httpResponse.setResponseBody("UNKnow execption" + th.getMessage());
                x.a((Closeable) errorStream);
                x.a((Closeable) inputStream);
                x.a(outputStream);
                if (httpURLConnectionWithProxy != null) {
                    httpURLConnectionWithProxy.disconnect();
                }
                d.a().a(context, strA, httpResponse);
                c.a().a(httpRequest, z, httpResponse);
                return httpResponse;
            }
            d.a().a(context, strA, httpResponse);
            c.a().a(httpRequest, z, httpResponse);
            return httpResponse;
        } catch (Throwable th7) {
            x.a((Closeable) null);
            x.a((Closeable) "set ssl config error:");
            x.a((Closeable) "http url:");
            if (A != 0) {
                A.disconnect();
            }
            throw th7;
        }
    }

    public static String joinParas(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Map$Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map$Entry<String, String> next = it.next();
            sb.append(next.getKey());
            sb.append("=");
            sb.append(next.getValue());
            if (it.hasNext()) {
                sb.append("&");
            }
        }
        return sb.toString();
    }

    public static String joinParasWithEncodedValue(Map<String, String> map) {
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

    public static long parseGmtTime(String str) {
        try {
            return e.a("EEE, d MMM yyyy HH:mm:ss z").parse(str).getTime();
        } catch (Exception unused) {
            return -1L;
        }
    }

    public static byte[] readInputStream(InputStream inputStream) {
        return x.a(inputStream);
    }

    public static void setURLConnection(Map<String, String> map, HttpURLConnection httpURLConnection) {
        if (map == null || map.size() == 0 || httpURLConnection == null) {
            return;
        }
        for (Map$Entry<String, String> map$Entry : map.entrySet()) {
            if (!TextUtils.isEmpty(map$Entry.getKey())) {
                httpURLConnection.setRequestProperty(map$Entry.getKey(), map$Entry.getValue());
            }
        }
    }

    public static HttpResponse httpPost(Context context, HttpRequest httpRequest) {
        return httpResponse(context, httpRequest, true, false);
    }

    public static HttpResponse httpGet(Context context, String str) {
        return httpGet(context, new HttpRequest(str));
    }

    public static HttpResponse httpGet(Context context, HttpRequest httpRequest) {
        return httpResponse(context, httpRequest, false);
    }

    public static void httpGet(Context context, String str, HttpUtils$HttpListener httpUtils$HttpListener) {
        new HttpUtils$b(httpUtils$HttpListener, context).execute(str);
    }

    public static String httpGetString(Context context, HttpRequest httpRequest) {
        HttpResponse httpResponseHttpGet = httpGet(context, httpRequest);
        if (httpResponseHttpGet == null) {
            return null;
        }
        return httpResponseHttpGet.getResponseBody();
    }

    public static String httpPostString(Context context, String str, Map<String, String> map) {
        HttpResponse httpResponseHttpPost = httpPost(context, new HttpRequest(str, map));
        if (httpResponseHttpPost == null) {
            return null;
        }
        return httpResponseHttpPost.getResponseBody();
    }

    private static void a(HttpRequest httpRequest, HttpURLConnection httpURLConnection) {
        if (httpRequest == null || httpURLConnection == null) {
            return;
        }
        httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
        setURLConnection(httpRequest.getRequestProperties(), httpURLConnection);
        if (httpRequest.getConnectTimeout() >= 0) {
            httpURLConnection.setConnectTimeout(httpRequest.getConnectTimeout());
        }
        if (httpRequest.getReadTimeout() >= 0) {
            httpURLConnection.setReadTimeout(httpRequest.getReadTimeout());
        }
    }

    private static void a(HttpURLConnection httpURLConnection, HttpResponse httpResponse) {
        if (httpResponse == null || httpURLConnection == null) {
            return;
        }
        httpResponse.setResponseCode(httpURLConnection.getResponseCode());
        httpResponse.setStatusCode(httpURLConnection.getResponseCode());
        httpResponse.setResponseHeader("expires", httpURLConnection.getHeaderField("Expires"));
        httpResponse.setResponseHeader("cache-control", httpURLConnection.getHeaderField("Cache-Control"));
    }

    public static HttpResponse httpResponse(Context context, HttpRequest httpRequest, boolean z, boolean z2) {
        return httpResponse(context, getHttpURLConnectionWithProxy(httpRequest.getUrl()), httpRequest, z, z2);
    }

    public static HttpResponse httpResponse(Context context, HttpRequest httpRequest, boolean z) {
        return httpResponse(context, httpRequest, z, false);
    }
}
