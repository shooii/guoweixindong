package com.tencent.liteav.base.http;

import android.net.ConnectivityManager;
import android.net.ConnectivityManager$NetworkCallback;
import android.net.NetworkRequest;
import android.net.NetworkRequest$Builder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.HttpDnsUtil;
import com.tencent.liteav.base.util.LiteavLog;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Authenticator;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Proxy$Type;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav")
public class HttpClientAndroid {
    private static final int ERROR_CODE_INVALID_REQUEST = 0;
    private static final String HTTPS_PREFIX = "https://";
    private static final String HTTP_PREFIX = "http://";
    private static final String METHOD_GET = "GET";
    private static final String METHOD_POST = "POST";
    private static final String METHOD_PUT = "PUT";
    private static final int READ_STREAM_SIZE = 8192;
    private static final int REDIRECT_REQUEST_MAX = 3;
    private static final String TAG = "HttpClientAndroid";
    private static final Object mLock = new Object();
    private HttpURLConnection mConnection;
    private HttpClientAndroid$b mHttpConfig;
    private final Handler mHttpHandler;
    private String mLastRequestURL;
    private long mNativeHttpClientAndroidJni;
    private final ConcurrentHashMap<Long, HttpClientAndroid$e> mRunningRequestMap = new ConcurrentHashMap<>();
    private final Object mLocker = new Object();
    private volatile HttpClientAndroid$c mInternalState = HttpClientAndroid$c.NONE;
    private long mTotalReadBytes = 0;
    private long mStartReadTime = 0;
    byte[] mReadDataBytes = new byte[READ_STREAM_SIZE];
    private boolean mPausedRepeatDownloading = false;
    private HttpClientAndroid$d mReallyNetworkChannel = HttpClientAndroid$d.DEFAULT;
    private ConnectivityManager$NetworkCallback mNetworkCallback = null;
    private HttpClientAndroid$h mRepeatDownloadingStatusCode = HttpClientAndroid$h.kUnknownError;
    private ByteBuffer mRepeatByteBuffer = null;

    public HttpClientAndroid(int i, int i2, int i3, boolean z, int i4, int i5, String str, String str2, String str3, int i6, long j) {
        Handler handler = null;
        try {
            this.mHttpConfig = new HttpClientAndroid$b(i, i2, i3, z, i4, i5, str, str2, str3, HttpClientAndroid$d.a(i6));
            this.mNativeHttpClientAndroidJni = j;
            HandlerThread handlerThread = new HandlerThread("HttpClient_" + hashCode());
            handlerThread.start();
            LiteavLog.i(TAG, "Create http client(" + hashCode() + "). [ThreadName:" + handlerThread.getName() + "][ThreadId:" + handlerThread.getId() + "]");
            handler = new Handler(handlerThread.getLooper());
        } catch (Throwable th) {
            LiteavLog.e(TAG, "HttpClientAndroid failed.", th);
        }
        this.mHttpHandler = handler;
    }

    public static /* synthetic */ HttpClientAndroid$b access$000(HttpClientAndroid httpClientAndroid) {
        return httpClientAndroid.mHttpConfig;
    }

    public static /* synthetic */ HttpClientAndroid$b access$002(HttpClientAndroid httpClientAndroid, HttpClientAndroid$b httpClientAndroid$b) {
        httpClientAndroid.mHttpConfig = httpClientAndroid$b;
        return httpClientAndroid$b;
    }

    public static /* synthetic */ HttpClientAndroid$d access$102(HttpClientAndroid httpClientAndroid, HttpClientAndroid$d httpClientAndroid$d) {
        httpClientAndroid.mReallyNetworkChannel = httpClientAndroid$d;
        return httpClientAndroid$d;
    }

    public static /* synthetic */ long access$202(HttpClientAndroid httpClientAndroid, long j) {
        httpClientAndroid.mTotalReadBytes = j;
        return j;
    }

    public static /* synthetic */ long access$302(HttpClientAndroid httpClientAndroid, long j) {
        httpClientAndroid.mStartReadTime = j;
        return j;
    }

    private boolean checkNativeValid() {
        boolean z;
        synchronized (this.mLocker) {
            z = this.mNativeHttpClientAndroidJni != -1;
        }
        return z;
    }

    private boolean checkRequestValid(long j) {
        return this.mRunningRequestMap.containsKey(Long.valueOf(j));
    }

    private void closeConnectionSafely(HttpURLConnection httpURLConnection) {
        if (this.mNetworkCallback != null && LiteavSystemInfo.getSystemOSVersionInt() >= 23) {
            try {
                try {
                    ((ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity")).unregisterNetworkCallback(this.mNetworkCallback);
                } catch (Throwable th) {
                    this.mNetworkCallback = null;
                    throw th;
                }
            } catch (Exception e) {
                LiteavLog.w(TAG, "(" + hashCode() + ")" + Log.getStackTraceString(e));
            }
            this.mNetworkCallback = null;
        }
        if (httpURLConnection != null) {
            try {
                try {
                    closeIO(httpURLConnection.getInputStream());
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } finally {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    private void closeIO(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private HttpURLConnection createConnection(HttpClientAndroid$e httpClientAndroid$e) throws Exception {
        Proxy proxy;
        HttpURLConnection httpURLConnectionCreateConnection;
        String strReplace = httpClientAndroid$e.b.replace(" ", "%20");
        URL url = new URL(strReplace);
        if (TextUtils.isEmpty(this.mHttpConfig.g) || this.mHttpConfig.f <= 0) {
            proxy = ("127.0.0.1".equals(url.getHost()) || "localhost".equals(url.getHost())) ? Proxy.NO_PROXY : null;
        } else {
            Proxy$Type proxy$Type = Proxy$Type.SOCKS;
            HttpClientAndroid$b httpClientAndroid$b = this.mHttpConfig;
            proxy = new Proxy(proxy$Type, new InetSocketAddress(httpClientAndroid$b.g, httpClientAndroid$b.f));
            HttpClientAndroid$b httpClientAndroid$b2 = this.mHttpConfig;
            Authenticator.setDefault(new HttpClientAndroid$a(httpClientAndroid$b2.h, httpClientAndroid$b2.i));
        }
        if (proxy != null) {
            httpURLConnectionCreateConnection = createConnection(url, proxy);
        } else if (HttpDnsUtil.verifyCustomHttpDNS(url.getHost())) {
            try {
                String strConvertHttpDNSURL = HttpDnsUtil.convertHttpDNSURL(strReplace, url.getHost());
                if (TextUtils.isEmpty(strConvertHttpDNSURL)) {
                    httpURLConnectionCreateConnection = createConnection(new URL(strReplace), null);
                } else {
                    httpURLConnectionCreateConnection = createConnection(new URL(strConvertHttpDNSURL), null);
                    httpURLConnectionCreateConnection.setRequestProperty("Host", url.getHost());
                    HttpDnsUtil.applySniForHttpsConnection(httpURLConnectionCreateConnection, url.getHost());
                }
            } catch (Exception e) {
                LiteavLog.w(TAG, "(" + hashCode() + ")createConnectionUseCustomHttpDNS failed. error: " + Log.getStackTraceString(e));
                httpURLConnectionCreateConnection = createConnection(url, null);
            }
        } else {
            httpURLConnectionCreateConnection = createConnection(url, null);
        }
        httpURLConnectionCreateConnection.setInstanceFollowRedirects(false);
        httpURLConnectionCreateConnection.setConnectTimeout(this.mHttpConfig.a);
        httpURLConnectionCreateConnection.setReadTimeout(this.mHttpConfig.b);
        httpURLConnectionCreateConnection.setRequestProperty("Accept-Encoding", "identity");
        httpURLConnectionCreateConnection.setRequestMethod(httpClientAndroid$e.d());
        if (httpClientAndroid$e.c()) {
            httpURLConnectionCreateConnection.setDoOutput(true);
        }
        if (this.mHttpConfig.d) {
            httpURLConnectionCreateConnection.setRequestProperty("Connection", "Keep-Alive");
        } else {
            httpURLConnectionCreateConnection.setRequestProperty("Connection", "close");
        }
        Map<String, String> map = httpClientAndroid$e.e;
        if (map != null && !map.isEmpty()) {
            for (Map$Entry<String, String> map$Entry : httpClientAndroid$e.e.entrySet()) {
                httpURLConnectionCreateConnection.setRequestProperty(map$Entry.getKey(), map$Entry.getValue());
            }
        }
        return httpURLConnectionCreateConnection;
    }

    private HttpURLConnection createConnectionByNetworkType(URL url, Proxy proxy) {
        int i;
        HttpClientAndroid$d httpClientAndroid$d = this.mHttpConfig.j;
        if (httpClientAndroid$d == HttpClientAndroid$d.WIFI) {
            i = 1;
        } else {
            if (httpClientAndroid$d != HttpClientAndroid$d.CELLULAR) {
                return null;
            }
            i = 0;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        HttpURLConnection[] httpURLConnectionArr = {null};
        NetworkRequest networkRequestBuild = new NetworkRequest$Builder().addCapability(12).addTransportType(i).build();
        ConnectivityManager connectivityManager = (ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity");
        HttpClientAndroid$2 httpClientAndroid$2 = new HttpClientAndroid$2(this, proxy, httpURLConnectionArr, url, countDownLatch);
        this.mNetworkCallback = httpClientAndroid$2;
        connectivityManager.requestNetwork(networkRequestBuild, httpClientAndroid$2);
        try {
            countDownLatch.await(2L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            LiteavLog.w(TAG, "(" + hashCode() + ")createConnectionSpecifyNetwork timeout.");
        }
        if (httpURLConnectionArr[0] != null) {
            LiteavLog.i(TAG, "(" + hashCode() + ")createConnectionSpecifyNetwork success.");
        } else {
            LiteavLog.w(TAG, "(" + hashCode() + ")createConnectionSpecifyNetwork lost or timeout.");
        }
        return httpURLConnectionArr[0];
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0028  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:4:0x0007, B:6:0x000f, B:14:0x0020, B:18:0x0029, B:20:0x003a, B:22:0x0040, B:23:0x006d), top: B:29:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0040 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:4:0x0007, B:6:0x000f, B:14:0x0020, B:18:0x0029, B:20:0x003a, B:22:0x0040, B:23:0x006d), top: B:29:0x0007 }] */
    private void doCallbackAndResetState(HttpClientAndroid$g httpClientAndroid$g, long j, HttpClientAndroid$f httpClientAndroid$f, boolean z) {
        long j2;
        boolean z2;
        boolean z3;
        synchronized (this.mLocker) {
            try {
                if (checkNativeValid()) {
                    j2 = j;
                    if (checkRequestValid(j2) && httpClientAndroid$f != null) {
                        z2 = true;
                    }
                    if (HttpClientAndroid$c.RUNNING_REPEAT == this.mInternalState) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.mRunningRequestMap.remove(Long.valueOf(j2));
                    if (this.mRunningRequestMap.size() == 0) {
                        this.mInternalState = HttpClientAndroid$c.NONE;
                    }
                    if (z2) {
                        nativeOnCallback(this.mNativeHttpClientAndroidJni, z3, httpClientAndroid$g.nativeValue, j2, httpClientAndroid$f.a.nativeValue, httpClientAndroid$f.b, httpClientAndroid$f.g, httpClientAndroid$f.c, httpClientAndroid$f.e, httpClientAndroid$f.f, httpClientAndroid$f.d, httpClientAndroid$f.h, httpClientAndroid$f.i, this.mReallyNetworkChannel.nativeValue);
                    }
                } else {
                    j2 = j;
                }
                z2 = false;
                if (HttpClientAndroid$c.RUNNING_REPEAT == this.mInternalState) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.mRunningRequestMap.remove(Long.valueOf(j2));
                if (this.mRunningRequestMap.size() == 0) {
                    this.mInternalState = HttpClientAndroid$c.NONE;
                }
                if (z2) {
                    nativeOnCallback(this.mNativeHttpClientAndroidJni, z3, httpClientAndroid$g.nativeValue, j2, httpClientAndroid$f.a.nativeValue, httpClientAndroid$f.b, httpClientAndroid$f.g, httpClientAndroid$f.c, httpClientAndroid$f.e, httpClientAndroid$f.f, httpClientAndroid$f.d, httpClientAndroid$f.h, httpClientAndroid$f.i, this.mReallyNetworkChannel.nativeValue);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            closeConnectionSafely(this.mConnection);
            this.mConnection = null;
        }
    }

    private boolean doOnCallback(HttpClientAndroid$g httpClientAndroid$g, long j, HttpClientAndroid$f httpClientAndroid$f) {
        synchronized (this.mLocker) {
            try {
                if (!checkNativeValid() || !checkRequestValid(j) || httpClientAndroid$f == null) {
                    return false;
                }
                return nativeOnCallback(this.mNativeHttpClientAndroidJni, HttpClientAndroid$c.RUNNING_REPEAT == this.mInternalState, httpClientAndroid$g.nativeValue, j, httpClientAndroid$f.a.nativeValue, httpClientAndroid$f.b, httpClientAndroid$f.g, httpClientAndroid$f.c, httpClientAndroid$f.e, httpClientAndroid$f.f, httpClientAndroid$f.d, httpClientAndroid$f.h, httpClientAndroid$f.i, this.mReallyNetworkChannel.nativeValue);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void doReadData(long j, HttpClientAndroid$f httpClientAndroid$f) {
        boolean z;
        long jElapsedRealtime;
        boolean zCheckRequestValid = checkRequestValid(j);
        HttpURLConnection httpURLConnection = this.mConnection;
        if (!zCheckRequestValid) {
            closeConnectionSafely(httpURLConnection);
            LiteavLog.w(TAG, "(" + hashCode() + ")Do read data failed. Invalid request id. id:" + j);
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            synchronized (this.mLocker) {
                z = this.mInternalState == HttpClientAndroid$c.RUNNING_ONCE;
            }
            long j2 = 0;
            if (z) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    do {
                        int i = inputStream.read(this.mReadDataBytes);
                        if (i > 0) {
                            byteArrayOutputStream.write(this.mReadDataBytes, 0, i);
                        }
                        if (i <= 0) {
                            break;
                        }
                    } while (checkRequestValid(j));
                    int size = byteArrayOutputStream.size();
                    if (size > 0) {
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size);
                        httpClientAndroid$f.c = byteBufferAllocateDirect;
                        byteBufferAllocateDirect.put(byteArrayOutputStream.toByteArray(), 0, size);
                        httpClientAndroid$f.d = size;
                    }
                    jElapsedRealtime = 0;
                } catch (Throwable th) {
                    th.printStackTrace();
                    LiteavLog.e(TAG, "(" + hashCode() + ")Do read data failed. Catch error when reading.");
                    httpClientAndroid$f.a = getStatusCode(th);
                    httpClientAndroid$f.b = th.toString();
                    doCallbackAndResetState(HttpClientAndroid$g.DISCONNECTED, j, httpClientAndroid$f, true);
                    return;
                }
            } else {
                try {
                    int i2 = inputStream.read(this.mReadDataBytes);
                    this.mTotalReadBytes += (long) i2;
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (i2 > 0) {
                        ByteBuffer byteBuffer = this.mRepeatByteBuffer;
                        if (byteBuffer == null || byteBuffer.capacity() < i2) {
                            this.mRepeatByteBuffer = ByteBuffer.allocateDirect(i2);
                        }
                        this.mRepeatByteBuffer.clear();
                        this.mRepeatByteBuffer.put(this.mReadDataBytes, 0, i2);
                        httpClientAndroid$f.c = this.mRepeatByteBuffer;
                        httpClientAndroid$f.d = i2;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    LiteavLog.e(TAG, "(" + hashCode() + ")Do read data failed. Catch error when reading.");
                    httpClientAndroid$f.a = getStatusCode(e);
                    httpClientAndroid$f.b = e.toString();
                    doCallbackAndResetState(HttpClientAndroid$g.DISCONNECTED, j, httpClientAndroid$f, true);
                    return;
                }
            }
            if (httpClientAndroid$f.d == 0 && !z) {
                LiteavLog.w(TAG, "(" + hashCode() + ")Do read data failed. Rsp size is 0.");
                doCallbackAndResetState(HttpClientAndroid$g.FINISHED, j, httpClientAndroid$f, this.mHttpConfig.d ^ true);
                return;
            }
            if (z) {
                doCallbackAndResetState(HttpClientAndroid$g.FINISHED, j, httpClientAndroid$f, !this.mHttpConfig.d);
                return;
            }
            long j3 = jElapsedRealtime;
            boolean zDoOnCallback = doOnCallback(HttpClientAndroid$g.CONNECTED, j, httpClientAndroid$f);
            this.mPausedRepeatDownloading = zDoOnCallback;
            this.mRepeatDownloadingStatusCode = httpClientAndroid$f.a;
            if (zDoOnCallback) {
                return;
            }
            int i3 = this.mHttpConfig.e;
            if (i3 > 0) {
                long j4 = this.mStartReadTime;
                long j5 = j3 - j4 == 0 ? 1L : j3 - j4;
                long j6 = this.mTotalReadBytes;
                if (j6 / j5 > i3 / 1000) {
                    j2 = ((j6 * 1000) / ((long) i3)) - j5;
                }
            }
            this.mHttpHandler.postDelayed(f.a(this, httpClientAndroid$f, j), j2);
        } catch (Exception e2) {
            e2.printStackTrace();
            LiteavLog.e(TAG, "(" + hashCode() + ")Do read data failed. Fail to get InputStream.");
            httpClientAndroid$f.a = getStatusCode(e2);
            httpClientAndroid$f.b = e2.toString();
            doCallbackAndResetState(HttpClientAndroid$g.DISCONNECTED, j, httpClientAndroid$f, true);
        }
    }

    private void doRequest(HttpClientAndroid$e httpClientAndroid$e) {
        HttpClientAndroid$h httpClientAndroid$h;
        HttpClientAndroid$f httpClientAndroid$fInternalRequest = null;
        for (int i = 0; i < 4; i++) {
            httpClientAndroid$fInternalRequest = internalRequest(httpClientAndroid$e);
            if (httpClientAndroid$fInternalRequest == null) {
                return;
            }
            if (!httpClientAndroid$e.h || ((httpClientAndroid$h = httpClientAndroid$fInternalRequest.a) != HttpClientAndroid$h.kHTTP301MovedPermanently && httpClientAndroid$h != HttpClientAndroid$h.kHTTP302Found)) {
                break;
            }
            String headerField = this.mConnection.getHeaderField("Location");
            httpClientAndroid$e.b = headerField;
            httpClientAndroid$e.f++;
            httpClientAndroid$e.g = headerField;
        }
        this.mTotalReadBytes = 0L;
        this.mStartReadTime = SystemClock.elapsedRealtime();
        doReadData(httpClientAndroid$e.a, httpClientAndroid$fInternalRequest);
    }

    public static HashMap getJavaHashMap(String[] strArr, String[] strArr2) {
        if (strArr != null) {
            try {
                if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
                    if (strArr.length != strArr2.length) {
                        LiteavLog.w(TAG, "Invalid parameter, keys and values do not match.");
                        return new HashMap();
                    }
                    HashMap map = new HashMap();
                    for (int i = 0; i < strArr.length; i++) {
                        map.put(strArr[i], strArr2[i]);
                    }
                    return map;
                }
            } catch (Throwable th) {
                LiteavLog.e(TAG, "getJavaHashMap failed.", th);
                return null;
            }
        }
        return new HashMap();
    }

    public static String[] getMapKeys(Map<String, String> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    Set<String> setKeySet = map.keySet();
                    return (String[]) setKeySet.toArray(new String[setKeySet.size()]);
                }
            } catch (Throwable th) {
                LiteavLog.e(TAG, "getMapKeys failed.", th);
                return null;
            }
        }
        return new String[0];
    }

    public static String[] getMapValue(Map<String, String> map, String[] strArr) {
        if (map != null) {
            try {
                if (!map.isEmpty() && strArr != null && strArr.length != 0) {
                    String[] strArr2 = new String[strArr.length];
                    for (int i = 0; i < strArr.length; i++) {
                        strArr2[i] = map.get(strArr[i]);
                    }
                    return strArr2;
                }
            } catch (Throwable th) {
                LiteavLog.e(TAG, "getMapValue failed.", th);
                return null;
            }
        }
        return new String[0];
    }

    private Map<String, String> getResponseHeaders(Map<String, List<String>> map) {
        HashMap map2 = new HashMap();
        for (Map$Entry<String, List<String>> map$Entry : map.entrySet()) {
            if (!TextUtils.isEmpty(map$Entry.getKey())) {
                map2.put(map$Entry.getKey(), map$Entry.getValue().get(0));
            }
        }
        return map2;
    }

    private HttpClientAndroid$h getStatusCode(int i) {
        HttpClientAndroid$h httpClientAndroid$h = HttpClientAndroid$h.kUnknownError;
        if (i == 200) {
            return HttpClientAndroid$h.kHTTP200OK;
        }
        if (i == 204) {
            return HttpClientAndroid$h.kHTTP204NoContent;
        }
        if (i == 206) {
            return HttpClientAndroid$h.kHTTP206PartialContent;
        }
        if (i == 301) {
            return HttpClientAndroid$h.kHTTP301MovedPermanently;
        }
        if (i == 302) {
            return HttpClientAndroid$h.kHTTP302Found;
        }
        if (i == 303) {
            return HttpClientAndroid$h.kHTTP303SeeOther;
        }
        if (i == 304) {
            return HttpClientAndroid$h.kHTTP304NotModified;
        }
        if (i == 307) {
            return HttpClientAndroid$h.kHTTP307TemporaryRedirect;
        }
        if (i == 308) {
            return HttpClientAndroid$h.kHTTP308PermanentRedirect;
        }
        if (i == 403) {
            return HttpClientAndroid$h.kHTTP403Forbidden;
        }
        if (i == 404) {
            return HttpClientAndroid$h.kHTTP404NotFound;
        }
        if (i == 405) {
            return HttpClientAndroid$h.kHTTP405MethodNotAllowed;
        }
        if (i == 503) {
            return HttpClientAndroid$h.kHTTP503ServiceUnavailable;
        }
        Log.w(TAG, "(" + hashCode() + ")Failed to convert status code：" + i, new Object[0]);
        return httpClientAndroid$h;
    }

    private HttpClientAndroid$f internalRequest(HttpClientAndroid$e httpClientAndroid$e) {
        boolean z;
        if (!httpClientAndroid$e.a()) {
            LiteavLog.e(TAG, "(" + hashCode() + ")Send request failed. Invalid request url(" + httpClientAndroid$e.b + ").");
            return null;
        }
        if (!checkRequestValid(httpClientAndroid$e.a)) {
            LiteavLog.w(TAG, "(" + hashCode() + ")Do send failed. ignore request when cancelled. request:" + httpClientAndroid$e);
            return null;
        }
        HttpClientAndroid$f httpClientAndroid$f = new HttpClientAndroid$f();
        httpClientAndroid$f.h = httpClientAndroid$e.f;
        httpClientAndroid$f.i = httpClientAndroid$e.g;
        synchronized (this.mLocker) {
            z = this.mInternalState == HttpClientAndroid$c.RUNNING_ONCE;
        }
        if (z && this.mConnection != null && !httpClientAndroid$e.b.equals(this.mLastRequestURL)) {
            closeConnectionSafely(this.mConnection);
            this.mConnection = null;
        }
        this.mLastRequestURL = httpClientAndroid$e.b;
        try {
            this.mConnection = createConnection(httpClientAndroid$e);
            writeRequestBody(httpClientAndroid$e);
            try {
                httpClientAndroid$f.a = getStatusCode(this.mConnection.getResponseCode());
                httpClientAndroid$f.b = this.mConnection.getResponseMessage();
                httpClientAndroid$f.e = parseHostAddress(this.mConnection.getURL().getHost());
                httpClientAndroid$f.g = this.mConnection.getURL().getPort();
                httpClientAndroid$f.f = getResponseHeaders(this.mConnection.getHeaderFields());
                if (checkRequestValid(httpClientAndroid$e.a)) {
                    return httpClientAndroid$f;
                }
                closeConnectionSafely(this.mConnection);
                LiteavLog.w(TAG, "(" + hashCode() + ")Do send failed. Invalid request, abort request.");
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                LiteavLog.e(TAG, "(" + hashCode() + ")Do send failed. Catch error. ex= " + Log.getStackTraceString(e));
                httpClientAndroid$f.a = getStatusCode(e);
                httpClientAndroid$f.b = e.toString();
                doCallbackAndResetState(HttpClientAndroid$g.DISCONNECTED, httpClientAndroid$e.a, httpClientAndroid$f, true);
                return null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            LiteavLog.e(TAG, "(" + hashCode() + ")Do send failed. Fail to create http connection. ex= " + Log.getStackTraceString(e2));
            httpClientAndroid$f.a = getStatusCode(e2);
            httpClientAndroid$f.b = e2.toString();
            doCallbackAndResetState(HttpClientAndroid$g.DISCONNECTED, httpClientAndroid$e.a, httpClientAndroid$f, true);
            return null;
        }
    }

    public static /* synthetic */ void lambda$cancelAll$1(HttpClientAndroid httpClientAndroid) {
        httpClientAndroid.closeConnectionSafely(httpClientAndroid.mConnection);
        httpClientAndroid.mConnection = null;
    }

    public static /* synthetic */ void lambda$destroy$4(HttpClientAndroid httpClientAndroid) {
        httpClientAndroid.closeConnectionSafely(httpClientAndroid.mConnection);
        httpClientAndroid.mConnection = null;
        int systemOSVersionInt = LiteavSystemInfo.getSystemOSVersionInt();
        Handler handler = httpClientAndroid.mHttpHandler;
        if (systemOSVersionInt >= 18) {
            handler.getLooper().quitSafely();
        } else {
            handler.getLooper().quit();
        }
    }

    public static /* synthetic */ void lambda$doReadData$5(HttpClientAndroid httpClientAndroid, HttpClientAndroid$f httpClientAndroid$f, long j) {
        HttpClientAndroid$f httpClientAndroid$f2 = new HttpClientAndroid$f();
        httpClientAndroid$f2.a = httpClientAndroid$f.a;
        httpClientAndroid.doReadData(j, httpClientAndroid$f2);
    }

    public static /* synthetic */ void lambda$resumeRepeatDownload$2(HttpClientAndroid httpClientAndroid, Long l) {
        HttpClientAndroid$f httpClientAndroid$f = new HttpClientAndroid$f();
        httpClientAndroid$f.a = httpClientAndroid.mRepeatDownloadingStatusCode;
        httpClientAndroid.doReadData(l.longValue(), httpClientAndroid$f);
    }

    public static /* synthetic */ void lambda$resumeRepeatDownload$3(HttpClientAndroid httpClientAndroid, long j) {
        HttpClientAndroid$f httpClientAndroid$f = new HttpClientAndroid$f();
        httpClientAndroid$f.a = httpClientAndroid.mRepeatDownloadingStatusCode;
        httpClientAndroid.doReadData(j, httpClientAndroid$f);
    }

    public static /* synthetic */ void lambda$sendInternal$0(HttpClientAndroid httpClientAndroid, HttpClientAndroid$e httpClientAndroid$e) {
        httpClientAndroid.doRequest(httpClientAndroid$e);
    }

    private static native boolean nativeOnCallback(long j, boolean z, int i, long j2, int i2, String str, int i3, ByteBuffer byteBuffer, String str2, Map map, int i4, int i5, String str3, int i6);

    private static native void nativeOnUploadProgress(long j, long j2, long j3, long j4);

    private HttpURLConnection openConnection(URL url, Proxy proxy) throws Exception {
        return proxy != null ? (HttpURLConnection) url.openConnection(proxy) : (HttpURLConnection) url.openConnection();
    }

    private String parseHostAddress(String str) {
        try {
            return InetAddress.getByName(str).getHostAddress();
        } catch (Exception unused) {
            LiteavLog.w(TAG, "(" + hashCode() + ")Parse host error. host:" + str);
            return "";
        }
    }

    private long sendInternal(long j, HttpClientAndroid$e httpClientAndroid$e, boolean z) {
        if (httpClientAndroid$e == null || !httpClientAndroid$e.a()) {
            LiteavLog.e(TAG, "(" + hashCode() + ")upload file failed. Invalid request url(" + httpClientAndroid$e.b + ").");
            return 0L;
        }
        if (TextUtils.isEmpty(httpClientAndroid$e.d())) {
            LiteavLog.e(TAG, "(" + hashCode() + ")upload file failed. Request method(" + httpClientAndroid$e.c + ") is not supported.");
            return 0L;
        }
        synchronized (this.mLocker) {
            try {
                if (this.mInternalState == HttpClientAndroid$c.NONE) {
                    this.mInternalState = z ? HttpClientAndroid$c.RUNNING_REPEAT : HttpClientAndroid$c.RUNNING_ONCE;
                } else if (this.mInternalState != HttpClientAndroid$c.RUNNING_ONCE) {
                    LiteavLog.e(TAG, "(" + hashCode() + ")Send request failed. Invalid state:" + this.mInternalState);
                    return 0L;
                }
                httpClientAndroid$e.a = j;
                this.mRunningRequestMap.put(Long.valueOf(j), httpClientAndroid$e);
                this.mHttpHandler.post(a.a(this, httpClientAndroid$e));
                return httpClientAndroid$e.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void uploadFileByPath(HttpClientAndroid$e httpClientAndroid$e, OutputStream outputStream) throws Exception {
        Throwable th;
        long j;
        if (TextUtils.isEmpty(httpClientAndroid$e.i)) {
            return;
        }
        Closeable closeable = null;
        try {
            File file = new File(httpClientAndroid$e.i);
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[524288];
                long length = file.length();
                long j2 = 0;
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i != -1) {
                        synchronized (this.mLocker) {
                            try {
                                if (!checkRequestValid(httpClientAndroid$e.a) || !checkNativeValid()) {
                                    break;
                                    break;
                                } else {
                                    j = j2 + ((long) i);
                                    outputStream.write(bArr, 0, i);
                                    nativeOnUploadProgress(this.mNativeHttpClientAndroidJni, httpClientAndroid$e.a, j, length);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    closeIO(fileInputStream);
                    j2 = j;
                }
                closeIO(fileInputStream);
            } catch (Throwable th3) {
                th = th3;
                closeable = fileInputStream;
                closeIO(closeable);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private void writeRequestBody(HttpClientAndroid$e httpClientAndroid$e) {
        OutputStream outputStream = null;
        try {
            if (httpClientAndroid$e.c() && httpClientAndroid$e.b()) {
                outputStream = this.mConnection.getOutputStream();
                outputStream.write(httpClientAndroid$e.d);
                outputStream.flush();
            } else if (httpClientAndroid$e.c() && !TextUtils.isEmpty(httpClientAndroid$e.i)) {
                outputStream = this.mConnection.getOutputStream();
                byte[] bArr = httpClientAndroid$e.j;
                if (bArr != null && bArr.length > 0) {
                    outputStream.write(bArr);
                }
                uploadFileByPath(httpClientAndroid$e, outputStream);
                byte[] bArr2 = httpClientAndroid$e.k;
                if (bArr2 != null && bArr2.length > 0) {
                    outputStream.write(bArr2);
                }
                outputStream.flush();
            }
        } catch (Exception e) {
            e.printStackTrace();
            LiteavLog.w(TAG, "(" + hashCode() + ")Do write request body failed.");
        } finally {
            closeIO(null);
        }
    }

    public void cancel(long j) {
        try {
            synchronized (this.mLocker) {
                try {
                    if (!checkNativeValid()) {
                        LiteavLog.e(TAG, "(" + hashCode() + ")Cancel request failed. Invalid native handle.");
                        return;
                    }
                    if (this.mRunningRequestMap.size() == 0) {
                        return;
                    }
                    LiteavLog.i(TAG, "(" + hashCode() + ")Cancel request. request:" + this.mRunningRequestMap.remove(Long.valueOf(j)));
                    if (this.mRunningRequestMap.size() == 0) {
                        this.mInternalState = HttpClientAndroid$c.NONE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            LiteavLog.e(TAG, "cancel failed.", th2);
        }
    }

    public void cancelAll() {
        try {
            synchronized (this.mLocker) {
                try {
                    if (!checkNativeValid()) {
                        LiteavLog.e(TAG, "(" + hashCode() + ")Cancel all request failed. Invalid native handle.");
                        return;
                    }
                    HttpClientAndroid$c httpClientAndroid$c = this.mInternalState;
                    HttpClientAndroid$c httpClientAndroid$c2 = HttpClientAndroid$c.NONE;
                    if (httpClientAndroid$c == httpClientAndroid$c2) {
                        return;
                    }
                    this.mInternalState = httpClientAndroid$c2;
                    LiteavLog.i(TAG, "(" + hashCode() + ")Cancel all. size:" + this.mRunningRequestMap.size());
                    this.mRunningRequestMap.clear();
                    this.mHttpHandler.post(b.a(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            LiteavLog.e(TAG, "cancelAll failed.", th2);
        }
    }

    public void destroy() {
        try {
            synchronized (this.mLocker) {
                this.mRunningRequestMap.clear();
                this.mNativeHttpClientAndroidJni = -1L;
                this.mHttpHandler.post(e.a(this));
            }
        } catch (Throwable th) {
            LiteavLog.e(TAG, "destroy failed.", th);
        }
    }

    public void resumeRepeatDownload(long j) {
        try {
            synchronized (this.mLocker) {
                try {
                    if (!checkNativeValid()) {
                        LiteavLog.e(TAG, "(" + hashCode() + ")Cancel request failed. Invalid native handle.");
                        return;
                    }
                    if (this.mRunningRequestMap.size() == 0) {
                        return;
                    }
                    if (this.mInternalState == HttpClientAndroid$c.RUNNING_REPEAT && this.mPausedRepeatDownloading) {
                        this.mPausedRepeatDownloading = false;
                        if (j == 0) {
                            Iterator<Long> it = this.mRunningRequestMap.keySet().iterator();
                            while (it.hasNext()) {
                                this.mHttpHandler.post(c.a(this, it.next()));
                            }
                        } else if (checkRequestValid(j)) {
                            if (this.mRunningRequestMap.get(Long.valueOf(j)) == null) {
                            } else {
                                this.mHttpHandler.post(d.a(this, j));
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            LiteavLog.e(TAG, "resumeRepeatDownload failed.", th2);
        }
    }

    public long send(long j, String str, String str2, byte[] bArr, Map<String, String> map, boolean z, boolean z2) {
        try {
            if (checkNativeValid()) {
                return sendInternal(j, new HttpClientAndroid$e(str, str2, bArr, map, z2), z);
            }
            LiteavLog.e(TAG, "(" + hashCode() + ")Send request failed. Invalid native handle.");
            return 0L;
        } catch (Throwable th) {
            LiteavLog.e(TAG, "send failed.", th);
            return 0L;
        }
    }

    public void updateConfig(int i, int i2, int i3, boolean z, int i4, int i5, String str, String str2, String str3, int i6, long j) {
        try {
            this.mHttpHandler.post(new HttpClientAndroid$1(this, i, i2, i3, z, i4, i5, str, str2, str3, i6));
        } catch (Throwable th) {
            LiteavLog.e(TAG, "updateConfig failed.", th);
        }
    }

    public long uploadFile(long j, String str, String str2, byte[] bArr, Map<String, String> map, boolean z, boolean z2, String str3, byte[] bArr2, byte[] bArr3) {
        try {
            if (!checkNativeValid()) {
                LiteavLog.e(TAG, "(" + hashCode() + ")upload file failed. Invalid native handle.");
                return 0L;
            }
            if (!str3.isEmpty()) {
                return sendInternal(j, new HttpClientAndroid$e(str, str2, bArr, map, z2, str3, bArr2, bArr3), z);
            }
            LiteavLog.e(TAG, "(" + hashCode() + ")upload file failed. Invalid file path(" + str3 + ").");
            return 0L;
        } catch (Throwable th) {
            LiteavLog.e(TAG, "uploadFile failed.", th);
            return 0L;
        }
    }

    private HttpClientAndroid$h getStatusCode(Throwable th) {
        HttpClientAndroid$h httpClientAndroid$h = HttpClientAndroid$h.kUnknownError;
        if (th instanceof FileNotFoundException) {
            return HttpClientAndroid$h.kSystemFileOpenFailed;
        }
        if (th instanceof EOFException) {
            return HttpClientAndroid$h.kSystemFileWriteFailed;
        }
        if (th instanceof UnknownHostException) {
            return HttpClientAndroid$h.kSystemUnknownHost;
        }
        if (th instanceof NoRouteToHostException) {
            return HttpClientAndroid$h.kSystemConnectHostFailed;
        }
        if (!(th instanceof SocketException) && !(th instanceof MalformedURLException)) {
            if (th instanceof SocketTimeoutException) {
                return HttpClientAndroid$h.kSystemConnectTimeout;
            }
            if (th instanceof ConnectException) {
                return HttpClientAndroid$h.kSystemConnectRefused;
            }
            if (th instanceof ProtocolException) {
                return HttpClientAndroid$h.kSystemProtocolError;
            }
            if (th instanceof SSLException) {
                return HttpClientAndroid$h.kSystemSSLError;
            }
            Log.w(TAG, "(" + hashCode() + ")Failed to convert status code, exception：", th.toString());
            return httpClientAndroid$h;
        }
        return HttpClientAndroid$h.kSystemCreateSocketFailed;
    }

    private HttpURLConnection createConnection(URL url, Proxy proxy) throws Exception {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 23) {
            return openConnection(url, proxy);
        }
        if (this.mHttpConfig.j == HttpClientAndroid$d.DEFAULT) {
            return openConnection(url, proxy);
        }
        HttpURLConnection httpURLConnectionCreateConnectionByNetworkType = createConnectionByNetworkType(url, proxy);
        return httpURLConnectionCreateConnectionByNetworkType != null ? httpURLConnectionCreateConnectionByNetworkType : openConnection(url, proxy);
    }
}
