package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Build$VERSION;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.r$a;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import java.lang.ref.SoftReference;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.UUID;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dl5 {
    public static SoftReference s;
    public static SoftReference t;
    public boolean a;
    public SSLContext b;
    public Proxy c;
    public String g;
    public dl5$d h;
    public boolean j;
    public String k;
    public String l;
    public volatile boolean d = false;
    public long e = -1;
    public long f = 0;
    public String i = "";
    public boolean m = false;
    public boolean n = false;
    public String o = "";
    public String p = "";
    public String q = "";
    public dl5$f r = new dl5$f(this);

    public dl5() {
        uq5.M();
        try {
            this.g = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            xj5.c(th, "ht", "ic");
        }
    }

    public static int a(Exception exc) {
        if (exc instanceof SSLHandshakeException) {
            return r$a.e;
        }
        if (exc instanceof SSLKeyException) {
            return r$a.f;
        }
        if (exc instanceof SSLProtocolException) {
            return r$a.g;
        }
        if (exc instanceof SSLPeerUnverifiedException) {
            return r$a.h;
        }
        if (exc instanceof ConnectException) {
            return 6101;
        }
        if (exc instanceof SocketException) {
            return 6102;
        }
        if (exc instanceof ConnectTimeoutException) {
            return 2101;
        }
        return exc instanceof SocketTimeoutException ? 2102 : 0;
    }

    public static /* synthetic */ String d(dl5 dl5Var) {
        return dl5Var.l;
    }

    public static String e(String str) {
        a0.b();
        return str;
    }

    public static String f(String str, String str2) {
        String str3 = Build.MANUFACTURER;
        Context context = uq5.g;
        return String.format("platform=Android&sdkversion=%s&product=%s&manufacture=%s&abitype=%s", str, str2, str3, context != null ? fr5.c(context) : "");
    }

    public static String g(Map map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map$Entry map$Entry : map.entrySet()) {
            String str = (String) map$Entry.getKey();
            String str2 = (String) map$Entry.getValue();
            if (str2 == null) {
                str2 = "";
            }
            if (sb.length() > 0) {
                sb.append(ContainerUtils.FIELD_DELIMITER);
            }
            sb.append(URLEncoder.encode(str));
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(URLEncoder.encode(str2));
        }
        return sb.toString();
    }

    public static /* synthetic */ boolean j(dl5 dl5Var, String str) {
        return dl5Var.p(str);
    }

    public static String m(Map map) {
        try {
            List list = (List) map.get("sc");
            if (list == null || list.size() <= 0) {
                return "";
            }
            String str = (String) list.get(0);
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (!str.contains("#")) {
                return str;
            }
            String[] strArrSplit = str.split("#");
            return strArrSplit.length > 1 ? strArrSplit[0] : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static /* synthetic */ boolean o(dl5 dl5Var) {
        return dl5Var.n;
    }

    public static boolean r(String str) {
        return str.contains("rest") || str.contains("apilocate");
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6 A[PHI: r2
  0x00b6: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String), (r2v4 java.lang.String) binds: [B:4:0x0017, B:150:0x00b6, B:20:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.InputStream] */
    public final gl5 b(dl5$b dl5_b) throws Throwable {
        ?? r4;
        InputStream inputStream;
        PushbackInputStream pushbackInputStream;
        InputStream inputStream2;
        boolean zK;
        InputStream inputStream3;
        InputStream inputStream4;
        char c;
        String str = "";
        ByteArrayOutputStream byteArrayOutputStream = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        InputStream gZIPInputStream = null;
        byteArrayOutputStream = null;
        byteArrayOutputStream = null;
        try {
            try {
                cl5.b();
                HttpURLConnection httpURLConnection = dl5_b.a;
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                int responseCode = httpURLConnection.getResponseCode();
                if (headerFields == null) {
                    zK = false;
                } else {
                    List<String> list = headerFields.get("gsid");
                    if (list != null && list.size() > 0) {
                        str = list.get(0);
                    }
                    this.r.c.k = m(headerFields);
                    try {
                        if (TextUtils.isEmpty(this.i)) {
                            zK = false;
                        } else {
                            if (!this.m) {
                                zK = k(headerFields, true);
                                c = 2;
                            } else if (headerFields.containsKey("sc")) {
                                zK = k(headerFields, false);
                                c = 1;
                            } else {
                                uq5.O(this.i);
                                zK = false;
                                c = 0;
                            }
                            try {
                                if (zK) {
                                    if (this.i.equals("loc")) {
                                        String host = this.q;
                                        if (TextUtils.isEmpty(host)) {
                                            host = httpURLConnection.getURL().getHost();
                                        }
                                        uq5.o(this.i, c == 2, host, host, this.l);
                                    } else {
                                        uq5.D(this.i, c == 2);
                                    }
                                } else if (c == 1) {
                                    cl5.j(false, this.i);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
                if (responseCode != 200) {
                    sq5 sq5Var = new sq5("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode + "  " + str + " " + this.g, str, this.g);
                    sq5Var.a(httpURLConnection.getResponseMessage());
                    sq5Var.a(headerFields);
                    this.r.g(responseCode);
                    this.r.b(10);
                    sq5Var.h();
                    throw sq5Var;
                }
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    this.r.b = SystemClock.elapsedRealtime();
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        pushbackInputStream = new PushbackInputStream(inputStream, 2);
                        try {
                            byte[] bArr = new byte[2];
                            pushbackInputStream.read(bArr);
                            pushbackInputStream.unread(bArr);
                            gZIPInputStream = (bArr[0] == 31 && bArr[1] == -117) ? new GZIPInputStream(pushbackInputStream) : pushbackInputStream;
                            byte[] bArr2 = new byte[Encrypter.BUFFER_SIZE];
                            while (true) {
                                int i = gZIPInputStream.read(bArr2);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream2.write(bArr2, 0, i);
                            }
                            this.r.h();
                            ak5.n();
                            gl5 gl5Var = new gl5();
                            gl5Var.a = byteArrayOutputStream2.toByteArray();
                            gl5Var.b = headerFields;
                            gl5Var.c = this.g;
                            gl5Var.d = str;
                            gl5Var.e = zK;
                            cl5.h(httpURLConnection.getURL(), gl5Var);
                            this.r.c(gl5Var.a.length);
                            try {
                                byteArrayOutputStream2.close();
                            } catch (Throwable th) {
                                xj5.c(th, "ht", "par");
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th2) {
                                    xj5.c(th2, "ht", "par");
                                }
                            }
                            try {
                                pushbackInputStream.close();
                            } catch (Throwable th3) {
                                xj5.c(th3, "ht", "par");
                            }
                            try {
                                gZIPInputStream.close();
                            } catch (Throwable th4) {
                                xj5.c(th4, "ht", "par");
                            }
                            return gl5Var;
                        } catch (SocketTimeoutException e) {
                            e = e;
                            throw e;
                        } catch (ConnectTimeoutException e2) {
                            e = e2;
                            throw e;
                        } catch (IOException e3) {
                            e = e3;
                            inputStream4 = gZIPInputStream;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            inputStream2 = inputStream4;
                            try {
                                if (!(e instanceof InterruptedIOException)) {
                                    throw e;
                                }
                                sq5 sq5Var2 = new sq5("IO 操作异常 - IOException", str, this.g);
                                if (TextUtils.isEmpty(e.getMessage()) || !e.getMessage().equals("thread interrupted")) {
                                    throw sq5Var2;
                                }
                                sq5Var2.j();
                                throw sq5Var2;
                            } catch (Throwable th5) {
                                th = th5;
                                r4 = inputStream2;
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (Throwable th6) {
                                        xj5.c(th6, "ht", "par");
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th7) {
                                        xj5.c(th7, "ht", "par");
                                    }
                                }
                                if (pushbackInputStream != null) {
                                    try {
                                        pushbackInputStream.close();
                                    } catch (Throwable th8) {
                                        xj5.c(th8, "ht", "par");
                                    }
                                }
                                if (r4 != 0) {
                                    throw th;
                                }
                                try {
                                    r4.close();
                                    throw th;
                                } catch (Throwable th9) {
                                    xj5.c(th9, "ht", "par");
                                    throw th;
                                }
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            inputStream3 = gZIPInputStream;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            r4 = inputStream3;
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (pushbackInputStream != null) {
                                pushbackInputStream.close();
                            }
                            if (r4 != 0) {
                                throw th;
                            }
                            r4.close();
                            throw th;
                        }
                    } catch (SocketTimeoutException e4) {
                        e = e4;
                    } catch (ConnectTimeoutException e5) {
                        e = e5;
                    } catch (IOException e6) {
                        e = e6;
                        inputStream4 = null;
                        pushbackInputStream = null;
                    } catch (Throwable th11) {
                        th = th11;
                        inputStream3 = null;
                        pushbackInputStream = null;
                    }
                } catch (SocketTimeoutException e7) {
                    e = e7;
                } catch (ConnectTimeoutException e8) {
                    e = e8;
                } catch (IOException e9) {
                    e = e9;
                    inputStream4 = null;
                    inputStream = null;
                    pushbackInputStream = null;
                } catch (Throwable th12) {
                    th = th12;
                    inputStream3 = null;
                    inputStream = null;
                    pushbackInputStream = null;
                }
            } catch (Throwable th13) {
                th = th13;
                r4 = dl5_b;
            }
        } catch (SocketTimeoutException e10) {
            throw e10;
        } catch (ConnectTimeoutException e11) {
            throw e11;
        } catch (IOException e12) {
            e = e12;
            inputStream2 = null;
            inputStream = null;
            pushbackInputStream = null;
        } catch (Throwable th14) {
            th = th14;
            r4 = 0;
            inputStream = null;
            pushbackInputStream = null;
        }
    }

    public final gl5 c(fl5 fl5Var) {
        DataOutputStream dataOutputStream;
        Throwable th;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                n(fl5Var);
                gl5 gl5VarO = cl5.o(this.k, this.i);
                if (gl5VarO != null) {
                    this.r.i();
                    return gl5VarO;
                }
                dl5$b dl5_bQ = q(fl5Var);
                HttpURLConnection httpURLConnection2 = dl5_bQ.a;
                try {
                    this.r.b = SystemClock.elapsedRealtime();
                    httpURLConnection2.connect();
                    this.r.a();
                    byte[] bArrR = fl5Var.r();
                    if (bArrR == null || bArrR.length == 0) {
                        Map mapQ = fl5Var.q();
                        HashMap map = al5.e;
                        if (map != null) {
                            if (mapQ != null) {
                                mapQ.putAll(map);
                            } else {
                                mapQ = map;
                            }
                        }
                        String strG = g(mapQ);
                        if (!TextUtils.isEmpty(strG)) {
                            bArrR = fr5.n(strG);
                        }
                    }
                    if (bArrR != null && bArrR.length > 0) {
                        try {
                            this.r.b = SystemClock.elapsedRealtime();
                            outputStream = httpURLConnection2.getOutputStream();
                            try {
                                dataOutputStream = new DataOutputStream(outputStream);
                                try {
                                    dataOutputStream.write(bArrR);
                                    dataOutputStream.close();
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    this.r.f();
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (dataOutputStream != null) {
                                        dataOutputStream.close();
                                    }
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    this.r.f();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                dataOutputStream = null;
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            dataOutputStream = null;
                            th = th4;
                            outputStream = null;
                        }
                    }
                    gl5 gl5VarB = b(dl5_bQ);
                    this.r.e(gl5VarB);
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Throwable th5) {
                        xj5.c(th5, "ht", "mPt");
                    }
                    this.r.i();
                    return gl5VarB;
                } catch (ConnectException e) {
                    e = e;
                    e.printStackTrace();
                    this.r.g(a(e));
                    this.r.b(6);
                    throw new sq5("http连接失败 - ConnectionException");
                } catch (MalformedURLException e2) {
                    e = e2;
                    e.printStackTrace();
                    this.r.b(8);
                    throw new sq5("url异常 - MalformedURLException");
                } catch (SocketException e3) {
                    e = e3;
                    e.printStackTrace();
                    this.r.g(a(e));
                    this.r.b(6);
                    throw new sq5("socket 连接异常 - SocketException");
                } catch (SocketTimeoutException e4) {
                    e = e4;
                    e.printStackTrace();
                    this.r.g(a(e));
                    this.r.b(2);
                    throw new sq5("socket 连接超时 - SocketTimeoutException");
                } catch (UnknownHostException e5) {
                    e = e5;
                    e.printStackTrace();
                    this.r.b(5);
                    throw new sq5("未知主机 - UnKnowHostException");
                } catch (SSLException e6) {
                    e = e6;
                    e.printStackTrace();
                    this.r.g(a(e));
                    this.r.b(4);
                    throw new sq5("IO 操作异常 - IOException");
                } catch (ConnectTimeoutException e7) {
                    e = e7;
                    e.printStackTrace();
                    this.r.g(a(e));
                    this.r.b(2);
                    throw new sq5("IO 操作异常 - IOException");
                } catch (sq5 e8) {
                    e = e8;
                    if (!e.i() && e.g() != 10) {
                        this.r.b(e.g());
                    }
                    xj5.c(e, "ht", "mPt");
                    throw e;
                } catch (InterruptedIOException unused) {
                } catch (IOException e9) {
                    e = e9;
                    e.printStackTrace();
                    this.r.b(7);
                    throw new sq5("IO 操作异常 - IOException");
                } catch (Throwable th6) {
                    th = th6;
                    xj5.c(th, "ht", "mPt");
                    this.r.b(9);
                    throw new sq5("未知的错误");
                }
            } catch (Throwable th7) {
                if (0 != 0) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th8) {
                        xj5.c(th8, "ht", "mPt");
                    }
                }
                this.r.i();
                throw th7;
            }
        } catch (InterruptedIOException unused2) {
        } catch (ConnectException e10) {
            e = e10;
        } catch (MalformedURLException e11) {
            e = e11;
        } catch (SocketException e12) {
            e = e12;
        } catch (SocketTimeoutException e13) {
            e = e13;
        } catch (UnknownHostException e14) {
            e = e14;
        } catch (SSLException e15) {
            e = e15;
        } catch (ConnectTimeoutException e16) {
            e = e16;
        } catch (IOException e17) {
            e = e17;
        } catch (sq5 e18) {
            e = e18;
        } catch (Throwable th9) {
            th = th9;
        }
        this.r.g(7101);
        this.r.b(7);
        throw new sq5("未知的错误");
    }

    public final void i(Map map, HttpURLConnection httpURLConnection) {
        dl5$c dl5_cR;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    httpURLConnection.addRequestProperty(str, (String) map.get(str));
                }
            } catch (Throwable th) {
                xj5.c(th, "ht", "adh");
                return;
            }
        }
        HashMap map2 = al5.d;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                httpURLConnection.addRequestProperty(str2, (String) al5.d.get(str2));
            }
        }
        String strF = "";
        if (!this.k.contains("/v3/iasdkauth") && !TextUtils.isEmpty(this.i) && uq5.L(this.i)) {
            this.m = true;
            uq5$h uq5_hQ = uq5.Q(this.i);
            httpURLConnection.addRequestProperty("lct", String.valueOf(uq5_hQ.a));
            httpURLConnection.addRequestProperty("lct-info", uq5_hQ.b);
            httpURLConnection.addRequestProperty("aks", uq5.F(uq5.b(this.i)));
            httpURLConnection.addRequestProperty("lct-args", f(uq5.A(this.i) != null ? uq5.A(this.i).e() : "", this.i));
        }
        httpURLConnection.addRequestProperty("csid", this.g);
        if (p(this.r.c.e)) {
            dl5$f dl5_f = this.r;
            if (!TextUtils.isEmpty(dl5_f.c.c)) {
                strF = xq5.f(rk5.a(dl5_f.c.c.getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                String str3 = dl5_f.c.c;
            }
            if (!TextUtils.isEmpty(strF)) {
                httpURLConnection.addRequestProperty("sip", strF);
            }
            if (uq5.z && (dl5_cR = uq5.R()) != null) {
                httpURLConnection.addRequestProperty("nls", dl5_cR.b());
                this.r.e = dl5_cR;
            }
            dl5$a dl5_aP = uq5.P();
            if (dl5_aP != null) {
                httpURLConnection.addRequestProperty("nlf", dl5_aP.b());
                this.r.d = dl5_aP;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (com.umeng.commonsdk.statistics.SdkVersion.MINI_VERSION.equals(r1[1]) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(Map map, boolean z) {
        List list;
        try {
            List list2 = (List) map.get("sc");
            if (list2 != null && list2.size() > 0) {
                String str = (String) list2.get(0);
                if (!TextUtils.isEmpty(str)) {
                    if (str.contains("#")) {
                        String[] strArrSplit = str.split("#");
                        if (strArrSplit.length > 1) {
                        }
                    }
                    if (!z) {
                        return true;
                    }
                    if (!map.containsKey("lct") || (list = (List) map.get("lct")) == null || list.size() <= 0) {
                        return false;
                    }
                    return uq5.u(this.i, uq5.a(list));
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final el5 l() {
        try {
            SoftReference softReference = t;
            if (softReference == null || softReference.get() == null) {
                t = new SoftReference(new el5(uq5.g, this.b));
            }
            el5 el5Var = s != null ? (el5) t.get() : null;
            return el5Var == null ? new el5(uq5.g, this.b) : el5Var;
        } catch (Throwable th) {
            ak5.l(th, "ht", "gsf");
            return null;
        }
    }

    public final void n(fl5 fl5Var) {
        this.h = new dl5$d((byte) 0);
        this.n = fl5Var.H();
        this.c = fl5Var.x();
        fl5Var.C();
        this.j = fl5Var.z();
        this.i = fl5Var.I();
        this.a = yq5.b().e(fl5Var.B());
        String strV = fl5Var.D().b() ? fl5Var.v() : fl5Var.u();
        this.k = strV;
        String strE = e(strV);
        this.k = strE;
        this.k = cl5.a(strE, this.i);
        this.l = fl5Var.s();
        if ("loc".equals(this.i)) {
            String strU = fl5Var.u();
            String strV2 = fl5Var.v();
            if (!TextUtils.isEmpty(strU)) {
                try {
                    this.p = new URL(strU).getHost();
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(strV2)) {
                return;
            }
            try {
                this.o = !TextUtils.isEmpty(this.l) ? this.l : new URL(strV2).getHost();
            } catch (Exception unused2) {
            }
        }
    }

    public final boolean p(String str) {
        if (this.j) {
            return true;
        }
        return (!TextUtils.isEmpty(this.l) && (this.l.contains("rest") || this.l.contains("apilocate"))) || r(str);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01eb A[Catch: all -> 0x01f2, TRY_LEAVE, TryCatch #0 {all -> 0x01f2, blocks: (B:93:0x01d2, B:95:0x01d6, B:98:0x01e7, B:100:0x01eb, B:97:0x01dc), top: B:125:0x01d2 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:115:0x021c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0229  */
    /* JADX WARN: Code duplicated, block: B:120:0x022f  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0153  */
    /* JADX WARN: Code duplicated, block: B:79:0x017c A[Catch: all -> 0x01a6, TryCatch #1 {all -> 0x01a6, blocks: (B:41:0x00c4, B:44:0x00dc, B:46:0x00df, B:48:0x00e3, B:50:0x00e9, B:54:0x00f2, B:57:0x00fe, B:59:0x0101, B:61:0x0107, B:71:0x0133, B:73:0x0139, B:75:0x0143, B:77:0x0154, B:79:0x017c, B:81:0x019d, B:82:0x01a0, B:62:0x011d, B:64:0x0121, B:66:0x0124, B:68:0x012a, B:69:0x012f), top: B:127:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x019d A[Catch: all -> 0x01a6, TryCatch #1 {all -> 0x01a6, blocks: (B:41:0x00c4, B:44:0x00dc, B:46:0x00df, B:48:0x00e3, B:50:0x00e9, B:54:0x00f2, B:57:0x00fe, B:59:0x0101, B:61:0x0107, B:71:0x0133, B:73:0x0139, B:75:0x0143, B:77:0x0154, B:79:0x017c, B:81:0x019d, B:82:0x01a0, B:62:0x011d, B:64:0x0121, B:66:0x0124, B:68:0x012a, B:69:0x012f), top: B:127:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01dc A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:93:0x01d2, B:95:0x01d6, B:98:0x01e7, B:100:0x01eb, B:97:0x01dc), top: B:125:0x01d2 }] */
    public final dl5$b q(fl5 fl5Var) throws IOException {
        String str;
        boolean z;
        URL url;
        URL url2;
        Proxy proxy;
        URLConnection uRLConnectionOpenConnection;
        HttpURLConnection httpURLConnection;
        SSLContext sSLContext;
        HttpsURLConnection httpsURLConnection;
        el5 el5VarL;
        SoftReference softReference;
        SoftReference softReference2;
        String str2;
        InetAddress[] allByName;
        String hostAddress;
        String host;
        dl5$f dl5_f = this.r;
        fl5$b fl5_bD = fl5Var.D();
        dl5$c dl5_c = dl5_f.c;
        dl5_c.a = dl5_f.h.g;
        dl5_c.b = fl5_bD;
        dl5_f.a = SystemClock.elapsedRealtime();
        Map mapB = fl5Var.b();
        if (mapB == null) {
            mapB = new HashMap();
        }
        dl5$e dl5_eA = this.h.a(this.l);
        int i = al5.a;
        String string = this.k;
        Uri uri = Uri.parse(string);
        String host2 = uri.getHost();
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                HashMap map = al5.c;
                str = map != null ? (String) map.get(host2) : "";
                z = false;
            }
            if (!TextUtils.isEmpty(str)) {
                fl5Var.F();
                string = uri.buildUpon().encodedAuthority(str).build().toString();
                if (z) {
                    mapB.put("targetHost", host2);
                    this.q = host2;
                }
                if (z && this.a) {
                    dl5_eA.b(str);
                }
            }
            this.k = string;
            url = new URL(this.k);
            this.r.d(fl5Var, url);
            if (r(url.getHost()) && fl5Var.p()) {
                fl5$b fl5_bD2 = fl5Var.D();
                str2 = this.r.c.e;
                if (p(str2) && ((fl5_bD2.b() && uq5.u) || (fl5_bD2.c() && uq5.U(str2)))) {
                    try {
                        this.r.b = SystemClock.elapsedRealtime();
                        allByName = InetAddress.getAllByName(this.r.c.e);
                        if (allByName != null || allByName.length <= 0 || allByName[0] == null) {
                            hostAddress = "";
                        } else {
                            boolean z2 = uq5.t() && uq5.I();
                            "---canUseIpv6---".concat(String.valueOf(z2));
                            if (!z2) {
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= allByName.length) {
                                        hostAddress = "";
                                        break;
                                    }
                                    InetAddress inetAddress = allByName[i2];
                                    if (inetAddress instanceof Inet4Address) {
                                        hostAddress = inetAddress.getHostAddress();
                                        break;
                                    }
                                    i2++;
                                }
                            } else {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= allByName.length) {
                                        hostAddress = "";
                                        break;
                                    }
                                    if (allByName[i3] instanceof Inet6Address) {
                                        hostAddress = "[" + allByName[i3].getHostAddress() + "]";
                                        break;
                                    }
                                    i3++;
                                }
                            }
                            if (TextUtils.isEmpty(hostAddress)) {
                                InetAddress inetAddress2 = allByName[0];
                                hostAddress = inetAddress2.getHostAddress();
                                if (inetAddress2 instanceof Inet6Address) {
                                    hostAddress = "[" + hostAddress + "]";
                                }
                            }
                        }
                        dl5$f dl5_f2 = this.r;
                        "---onDNSEnd---ip=".concat(String.valueOf(hostAddress));
                        dl5_f2.c.c = hostAddress.replace("[", "").replace("]", "");
                        dl5_f2.c.g = SystemClock.elapsedRealtime() - dl5_f2.b;
                        if (!TextUtils.isEmpty(hostAddress)) {
                            Uri uri2 = Uri.parse(this.k);
                            host = uri2.getHost();
                            Uri uriBuild = uri2.buildUpon().encodedAuthority(hostAddress).build();
                            this.l = host;
                            mapB.put("host", host);
                            if (this.a) {
                                dl5_eA.c(host);
                            }
                            this.k = uriBuild.toString();
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.a) {
                this.k = yq5.a(this.k);
            }
            Objects.toString(fl5Var.D());
            url2 = new URL(this.k);
            proxy = this.c;
            if (proxy != null) {
                uRLConnectionOpenConnection = url2.openConnection(proxy);
            } else {
                uRLConnectionOpenConnection = url2.openConnection();
            }
            if (this.a) {
                try {
                    softReference = s;
                    if (softReference != null || softReference.get() == null) {
                        s = new SoftReference(SSLContext.getInstance("TLS"));
                    }
                    softReference2 = s;
                    if (softReference2 != null) {
                        sSLContext = (SSLContext) softReference2.get();
                    } else {
                        sSLContext = null;
                    }
                } catch (Throwable unused2) {
                }
                if (sSLContext == null) {
                    try {
                        sSLContext = SSLContext.getInstance("TLS");
                    } catch (Throwable th) {
                        xj5.c(th, "ht", "ne");
                    }
                }
                sSLContext.init(null, null, null);
                this.b = sSLContext;
                httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                if (uq5$g.a || (el5VarL = l()) == null) {
                    httpsURLConnection.setSSLSocketFactory(this.b.getSocketFactory());
                } else {
                    httpsURLConnection.setSSLSocketFactory(el5VarL);
                    el5VarL.b();
                }
                httpsURLConnection.setHostnameVerifier(dl5_eA);
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            }
            if (Build$VERSION.SDK != null) {
                httpURLConnection.setRequestProperty("Connection", "close");
            }
            int iE = (int) (((long) fl5Var.E()) - (this.r.c.g / 1000));
            i(mapB, httpURLConnection);
            httpURLConnection.setConnectTimeout(iE);
            httpURLConnection.setReadTimeout(iE);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            return new dl5$b(httpURLConnection);
        }
        str = al5.b;
        z = true;
        if (!TextUtils.isEmpty(str)) {
            fl5Var.F();
            string = uri.buildUpon().encodedAuthority(str).build().toString();
            if (z) {
                mapB.put("targetHost", host2);
                this.q = host2;
            }
            if (z) {
                dl5_eA.b(str);
            }
        }
        this.k = string;
        url = new URL(this.k);
        this.r.d(fl5Var, url);
        if (r(url.getHost())) {
            fl5$b fl5_bD3 = fl5Var.D();
            str2 = this.r.c.e;
            if (p(str2)) {
                this.r.b = SystemClock.elapsedRealtime();
                allByName = InetAddress.getAllByName(this.r.c.e);
                if (allByName != null) {
                    hostAddress = "";
                } else {
                    hostAddress = "";
                }
                dl5$f dl5_f3 = this.r;
                "---onDNSEnd---ip=".concat(String.valueOf(hostAddress));
                dl5_f3.c.c = hostAddress.replace("[", "").replace("]", "");
                dl5_f3.c.g = SystemClock.elapsedRealtime() - dl5_f3.b;
                if (!TextUtils.isEmpty(hostAddress)) {
                    Uri uri3 = Uri.parse(this.k);
                    host = uri3.getHost();
                    Uri uriBuild2 = uri3.buildUpon().encodedAuthority(hostAddress).build();
                    this.l = host;
                    mapB.put("host", host);
                    if (this.a) {
                        dl5_eA.c(host);
                    }
                    this.k = uriBuild2.toString();
                }
            }
        }
        if (this.a) {
            this.k = yq5.a(this.k);
        }
        Objects.toString(fl5Var.D());
        url2 = new URL(this.k);
        proxy = this.c;
        if (proxy != null) {
            uRLConnectionOpenConnection = url2.openConnection(proxy);
        } else {
            uRLConnectionOpenConnection = url2.openConnection();
        }
        if (this.a) {
            softReference = s;
            if (softReference != null) {
                s = new SoftReference(SSLContext.getInstance("TLS"));
            } else {
                s = new SoftReference(SSLContext.getInstance("TLS"));
            }
            softReference2 = s;
            if (softReference2 != null) {
                sSLContext = (SSLContext) softReference2.get();
            } else {
                sSLContext = null;
            }
            if (sSLContext == null) {
                sSLContext = SSLContext.getInstance("TLS");
            }
            sSLContext.init(null, null, null);
            this.b = sSLContext;
            httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
            if (uq5$g.a) {
                httpsURLConnection.setSSLSocketFactory(this.b.getSocketFactory());
            } else {
                httpsURLConnection.setSSLSocketFactory(this.b.getSocketFactory());
            }
            httpsURLConnection.setHostnameVerifier(dl5_eA);
            httpURLConnection = httpsURLConnection;
        } else {
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        }
        if (Build$VERSION.SDK != null) {
            httpURLConnection.setRequestProperty("Connection", "close");
        }
        int iE2 = (int) (((long) fl5Var.E()) - (this.r.c.g / 1000));
        i(mapB, httpURLConnection);
        httpURLConnection.setConnectTimeout(iE2);
        httpURLConnection.setReadTimeout(iE2);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        return new dl5$b(httpURLConnection);
    }

    public static void h() {
    }
}
