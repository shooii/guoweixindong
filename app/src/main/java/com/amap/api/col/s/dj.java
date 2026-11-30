package com.amap.api.col.s;

import android.net.Uri;
import android.os.Build$VERSION;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.maps2d.AMapException;
import com.iflytek.sparkchain.utils.DataUtil;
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
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dj {
    private static SoftReference<SSLContext> k;
    private static SoftReference<dk> t;
    private boolean a;
    private SSLContext b;
    private Proxy c;
    private String g;
    private dg$a h;
    private dj$d i;
    private boolean l;
    private String m;
    private String n;
    private volatile boolean d = false;
    private long e = -1;
    private long f = 0;
    private String j = "";
    private boolean o = false;
    private boolean p = false;
    private String q = "";
    private String r = "";
    private String s = "";
    private dj$f u = new dj$f(this);

    public dj() {
        bs.d();
        try {
            this.g = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            cp.a(th, "ht", "ic");
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e8 A[Catch: all -> 0x01fe, TryCatch #2 {all -> 0x01fe, blocks: (B:97:0x01de, B:99:0x01e2, B:102:0x01f3, B:104:0x01f7, B:101:0x01e8), top: B:138:0x01de }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01f7 A[Catch: all -> 0x01fe, TRY_LEAVE, TryCatch #2 {all -> 0x01fe, blocks: (B:97:0x01de, B:99:0x01e2, B:102:0x01f3, B:104:0x01f7, B:101:0x01e8), top: B:138:0x01de }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:122:0x023f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0245  */
    /* JADX WARN: Code duplicated, block: B:128:0x0267  */
    /* JADX WARN: Code duplicated, block: B:129:0x0276  */
    /* JADX WARN: Code duplicated, block: B:134:0x0201 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0153  */
    /* JADX WARN: Code duplicated, block: B:79:0x017c A[Catch: all -> 0x01a6, TryCatch #1 {all -> 0x01a6, blocks: (B:41:0x00c4, B:44:0x00dc, B:46:0x00df, B:48:0x00e3, B:50:0x00e9, B:54:0x00f2, B:57:0x00fe, B:59:0x0101, B:61:0x0107, B:71:0x0133, B:73:0x0139, B:75:0x0143, B:77:0x0154, B:79:0x017c, B:81:0x019d, B:82:0x01a0, B:62:0x011d, B:64:0x0121, B:66:0x0124, B:68:0x012a, B:69:0x012f), top: B:136:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x019d A[Catch: all -> 0x01a6, TryCatch #1 {all -> 0x01a6, blocks: (B:41:0x00c4, B:44:0x00dc, B:46:0x00df, B:48:0x00e3, B:50:0x00e9, B:54:0x00f2, B:57:0x00fe, B:59:0x0101, B:61:0x0107, B:71:0x0133, B:73:0x0139, B:75:0x0143, B:77:0x0154, B:79:0x017c, B:81:0x019d, B:82:0x01a0, B:62:0x011d, B:64:0x0121, B:66:0x0124, B:68:0x012a, B:69:0x012f), top: B:136:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d6  */
    private dj$b a(dm dmVar, boolean z) throws IOException, bq {
        String str;
        boolean z2;
        URL url;
        URL url2;
        dg$a dg_a;
        URLConnection uRLConnectionOpenConnection;
        SSLContext sSLContext;
        HttpsURLConnection httpsURLConnection;
        dk dkVarB;
        SoftReference<SSLContext> softReference;
        SoftReference<SSLContext> softReference2;
        HttpURLConnection httpURLConnection;
        Proxy proxy;
        String str2;
        InetAddress[] allByName;
        String hostAddress;
        String host;
        dj$f dj_f = this.u;
        dm$b dm_bT = dmVar.t();
        dj$c dj_c = dj_f.c;
        dj_c.a = dj_f.h.g;
        dj_c.b = dm_bT;
        dj_f.a = SystemClock.elapsedRealtime();
        Map<String, String> mapF = dmVar.f();
        if (mapF == null) {
            mapF = new HashMap<>();
        }
        dj$e dj_eA = this.i.a(this.n);
        int i = dg.a;
        String string = this.m;
        Uri uri = Uri.parse(string);
        String host2 = uri.getHost();
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                HashMap<String, String> map = dg.c;
                str = map != null ? map.get(host2) : "";
                z2 = false;
            }
            if (!TextUtils.isEmpty(str)) {
                dmVar.v();
                string = uri.buildUpon().encodedAuthority(str).build().toString();
                if (z2) {
                    mapF.put("targetHost", host2);
                    this.s = host2;
                }
                if (z2 && this.a) {
                    dj_eA.a(str);
                }
            }
            this.m = string;
            url = new URL(this.m);
            this.u.a(dmVar, url);
            if (b(url.getHost()) && dmVar.b_()) {
                dm$b dm_bT2 = dmVar.t();
                str2 = this.u.c.e;
                if (a(str2) && ((dm_bT2.b() && bs.g) || (dm_bT2.c() && bs.e(str2)))) {
                    try {
                        this.u.b = SystemClock.elapsedRealtime();
                        allByName = InetAddress.getAllByName(this.u.c.e);
                        if (allByName != null || allByName.length <= 0 || allByName[0] == null) {
                            hostAddress = "";
                        } else {
                            boolean z3 = bs.a() && bs.b();
                            "---canUseIpv6---".concat(String.valueOf(z3));
                            if (!z3) {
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
                        dj$f dj_f2 = this.u;
                        "---onDNSEnd---ip=".concat(String.valueOf(hostAddress));
                        dj_f2.c.c = hostAddress.replace("[", "").replace("]", "");
                        dj_f2.c.g = SystemClock.elapsedRealtime() - dj_f2.b;
                        if (!TextUtils.isEmpty(hostAddress)) {
                            Uri uri2 = Uri.parse(this.m);
                            host = uri2.getHost();
                            Uri uriBuild = uri2.buildUpon().encodedAuthority(hostAddress).build();
                            this.n = host;
                            mapF.put("host", host);
                            if (this.a) {
                                dj_eA.b(host);
                            }
                            this.m = uriBuild.toString();
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.a) {
                this.m = bx.a(this.m);
            }
            Objects.toString(dmVar.t());
            url2 = new URL(this.m);
            dg_a = this.h;
            if (dg_a != null) {
                uRLConnectionOpenConnection = dg_a.a();
            } else {
                uRLConnectionOpenConnection = null;
            }
            if (uRLConnectionOpenConnection == null) {
                proxy = this.c;
                if (proxy != null) {
                    uRLConnectionOpenConnection = url2.openConnection(proxy);
                } else {
                    uRLConnectionOpenConnection = url2.openConnection();
                }
            }
            if (this.a) {
                try {
                    softReference = k;
                    if (softReference != null || softReference.get() == null) {
                        k = new SoftReference<>(SSLContext.getInstance("TLS"));
                    }
                    softReference2 = k;
                    if (softReference2 != null) {
                        sSLContext = softReference2.get();
                    } else {
                        sSLContext = null;
                    }
                } catch (Throwable unused2) {
                }
                if (sSLContext == null) {
                    try {
                        sSLContext = SSLContext.getInstance("TLS");
                    } catch (Throwable th) {
                        cp.a(th, "ht", "ne");
                    }
                }
                sSLContext.init(null, null, null);
                this.b = sSLContext;
                httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                if (bs$f.a || (dkVarB = b()) == null) {
                    httpsURLConnection.setSSLSocketFactory(this.b.getSocketFactory());
                } else {
                    httpsURLConnection.setSSLSocketFactory(dkVarB);
                    dkVarB.a();
                }
                httpsURLConnection.setHostnameVerifier(dj_eA);
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            }
            if (Build$VERSION.SDK != null) {
                httpURLConnection.setRequestProperty("Connection", "close");
            }
            int iU = (int) (((long) dmVar.u()) - (this.u.c.g / 1000));
            a(mapF, httpURLConnection);
            httpURLConnection.setConnectTimeout(iU);
            httpURLConnection.setReadTimeout(iU);
            if (z) {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
            } else {
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
            }
            return new dj$b(httpURLConnection);
        }
        str = dg.b;
        z2 = true;
        if (!TextUtils.isEmpty(str)) {
            dmVar.v();
            string = uri.buildUpon().encodedAuthority(str).build().toString();
            if (z2) {
                mapF.put("targetHost", host2);
                this.s = host2;
            }
            if (z2) {
                dj_eA.a(str);
            }
        }
        this.m = string;
        url = new URL(this.m);
        this.u.a(dmVar, url);
        if (b(url.getHost())) {
            dm$b dm_bT3 = dmVar.t();
            str2 = this.u.c.e;
            if (a(str2)) {
                this.u.b = SystemClock.elapsedRealtime();
                allByName = InetAddress.getAllByName(this.u.c.e);
                if (allByName != null) {
                    hostAddress = "";
                } else {
                    hostAddress = "";
                }
                dj$f dj_f3 = this.u;
                "---onDNSEnd---ip=".concat(String.valueOf(hostAddress));
                dj_f3.c.c = hostAddress.replace("[", "").replace("]", "");
                dj_f3.c.g = SystemClock.elapsedRealtime() - dj_f3.b;
                if (!TextUtils.isEmpty(hostAddress)) {
                    Uri uri3 = Uri.parse(this.m);
                    host = uri3.getHost();
                    Uri uriBuild2 = uri3.buildUpon().encodedAuthority(hostAddress).build();
                    this.n = host;
                    mapF.put("host", host);
                    if (this.a) {
                        dj_eA.b(host);
                    }
                    this.m = uriBuild2.toString();
                }
            }
        }
        if (this.a) {
            this.m = bx.a(this.m);
        }
        Objects.toString(dmVar.t());
        url2 = new URL(this.m);
        dg_a = this.h;
        if (dg_a != null) {
            uRLConnectionOpenConnection = dg_a.a();
        } else {
            uRLConnectionOpenConnection = null;
        }
        if (uRLConnectionOpenConnection == null) {
            proxy = this.c;
            if (proxy != null) {
                uRLConnectionOpenConnection = url2.openConnection(proxy);
            } else {
                uRLConnectionOpenConnection = url2.openConnection();
            }
        }
        if (this.a) {
            softReference = k;
            if (softReference != null) {
                k = new SoftReference<>(SSLContext.getInstance("TLS"));
            } else {
                k = new SoftReference<>(SSLContext.getInstance("TLS"));
            }
            softReference2 = k;
            if (softReference2 != null) {
                sSLContext = softReference2.get();
            } else {
                sSLContext = null;
            }
            if (sSLContext == null) {
                sSLContext = SSLContext.getInstance("TLS");
            }
            sSLContext.init(null, null, null);
            this.b = sSLContext;
            httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
            if (bs$f.a) {
                httpsURLConnection.setSSLSocketFactory(this.b.getSocketFactory());
            } else {
                httpsURLConnection.setSSLSocketFactory(this.b.getSocketFactory());
            }
            httpsURLConnection.setHostnameVerifier(dj_eA);
            httpURLConnection = httpsURLConnection;
        } else {
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        }
        if (Build$VERSION.SDK != null) {
            httpURLConnection.setRequestProperty("Connection", "close");
        }
        int iU2 = (int) (((long) dmVar.u()) - (this.u.c.g / 1000));
        a(mapF, httpURLConnection);
        httpURLConnection.setConnectTimeout(iU2);
        httpURLConnection.setReadTimeout(iU2);
        if (z) {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
        } else {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setDoInput(true);
        }
        return new dj$b(httpURLConnection);
    }

    private void c(dm dmVar) throws bq {
        this.i = new dj$d((byte) 0);
        this.p = dmVar.x();
        this.c = dmVar.n();
        this.h = dmVar.s();
        this.l = dmVar.p();
        this.j = dmVar.y();
        this.a = bx.a().b(dmVar.r());
        String strL = dmVar.t().b() ? dmVar.l() : dmVar.k();
        this.m = strL;
        this.m = di.a(strL, this.j);
        this.n = dmVar.i();
        if ("loc".equals(this.j)) {
            String strK = dmVar.k();
            String strL2 = dmVar.l();
            if (!TextUtils.isEmpty(strK)) {
                try {
                    this.r = new URL(strK).getHost();
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(strL2)) {
                return;
            }
            try {
                if (TextUtils.isEmpty(this.n)) {
                    this.q = new URL(strL2).getHost();
                } else {
                    this.q = this.n;
                }
            } catch (Exception unused2) {
            }
        }
    }

    public final dn b(dm dmVar) throws bq {
        DataOutputStream dataOutputStream;
        Throwable th;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                c(dmVar);
                dn dnVarB = di.b(this.m, this.j);
                if (dnVarB != null) {
                    this.u.d();
                    return dnVarB;
                }
                dj$b dj_bA = a(dmVar, true);
                HttpURLConnection httpURLConnection2 = dj_bA.a;
                try {
                    this.u.b = SystemClock.elapsedRealtime();
                    httpURLConnection2.connect();
                    this.u.a();
                    byte[] bArrG = dmVar.g();
                    if (bArrG == null || bArrG.length == 0) {
                        Map<String, String> mapE = dmVar.e();
                        HashMap<String, String> map = dg.e;
                        if (map != null) {
                            if (mapE != null) {
                                mapE.putAll(map);
                            } else {
                                mapE = map;
                            }
                        }
                        String strA = a(mapE);
                        if (!TextUtils.isEmpty(strA)) {
                            bArrG = cd.a(strA);
                        }
                    }
                    if (bArrG != null && bArrG.length > 0) {
                        try {
                            this.u.b = SystemClock.elapsedRealtime();
                            outputStream = httpURLConnection2.getOutputStream();
                            try {
                                dataOutputStream = new DataOutputStream(outputStream);
                                try {
                                    dataOutputStream.write(bArrG);
                                    dataOutputStream.close();
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    this.u.b();
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (dataOutputStream != null) {
                                        dataOutputStream.close();
                                    }
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    this.u.b();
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
                    dn dnVarA = a(dj_bA);
                    this.u.a(dnVarA);
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Throwable th5) {
                        cp.a(th5, "ht", "mPt");
                    }
                    this.u.d();
                    return dnVarA;
                } catch (bq e) {
                    e = e;
                } catch (InterruptedIOException unused) {
                    this.u.b(7101);
                    this.u.a(7);
                    throw new bq(AMapException.ERROR_UNKNOWN);
                } catch (ConnectException e2) {
                    e = e2;
                    e.printStackTrace();
                    this.u.b(a(e));
                    this.u.a(6);
                    throw new bq(AMapException.ERROR_CONNECTION);
                } catch (MalformedURLException e3) {
                    e = e3;
                    e.printStackTrace();
                    this.u.a(8);
                    throw new bq("url异常 - MalformedURLException");
                } catch (SocketException e4) {
                    e = e4;
                    e.printStackTrace();
                    this.u.b(a(e));
                    this.u.a(6);
                    throw new bq(AMapException.ERROR_SOCKET);
                } catch (SocketTimeoutException e5) {
                    e = e5;
                    e.printStackTrace();
                    this.u.b(a(e));
                    this.u.a(2);
                    throw new bq("socket 连接超时 - SocketTimeoutException");
                } catch (UnknownHostException e6) {
                    e = e6;
                    e.printStackTrace();
                    this.u.a(5);
                    throw new bq("未知主机 - UnKnowHostException");
                } catch (SSLException e7) {
                    e = e7;
                    e.printStackTrace();
                    this.u.b(a(e));
                    this.u.a(4);
                    throw new bq("IO 操作异常 - IOException");
                } catch (ConnectTimeoutException e8) {
                    e = e8;
                    e.printStackTrace();
                    this.u.b(a(e));
                    this.u.a(2);
                    throw new bq("IO 操作异常 - IOException");
                } catch (IOException e9) {
                    e = e9;
                    e.printStackTrace();
                    this.u.a(7);
                    throw new bq("IO 操作异常 - IOException");
                } catch (Throwable th6) {
                    th = th6;
                    cp.a(th, "ht", "mPt");
                    this.u.a(9);
                    throw new bq(AMapException.ERROR_UNKNOWN);
                }
            } catch (Throwable th7) {
                if (0 != 0) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th8) {
                        cp.a(th8, "ht", "mPt");
                    }
                }
                this.u.d();
                throw th7;
            }
        } catch (bq e10) {
            e = e10;
        } catch (InterruptedIOException unused2) {
        } catch (ConnectException e11) {
            e = e11;
        } catch (MalformedURLException e12) {
            e = e12;
        } catch (SocketException e13) {
            e = e13;
        } catch (SocketTimeoutException e14) {
            e = e14;
        } catch (UnknownHostException e15) {
            e = e15;
        } catch (SSLException e16) {
            e = e16;
        } catch (ConnectTimeoutException e17) {
            e = e17;
        } catch (IOException e18) {
            e = e18;
        } catch (Throwable th9) {
            th = th9;
        }
        if (!e.i() && e.g() != 10) {
            this.u.a(e.g());
        }
        cp.a(e, "ht", "mPt");
        throw e;
    }

    public static /* synthetic */ boolean b(dj djVar) {
        return djVar.p;
    }

    private dk b() {
        try {
            SoftReference<dk> softReference = t;
            if (softReference == null || softReference.get() == null) {
                t = new SoftReference<>(new dk(bs.c, this.b));
            }
            dk dkVar = k != null ? t.get() : null;
            return dkVar == null ? new dk(bs.c, this.b) : dkVar;
        } catch (Throwable th) {
            cs.c(th, "ht", "gsf");
            return null;
        }
    }

    private static String b(Map<String, List<String>> map) {
        try {
            List<String> list = map.get("sc");
            if (list != null && list.size() > 0) {
                String str = list.get(0);
                if (!TextUtils.isEmpty(str)) {
                    if (!str.contains("#")) {
                        return str;
                    }
                    String[] strArrSplit = str.split("#");
                    if (strArrSplit.length > 1) {
                        return strArrSplit[0];
                    }
                    return "";
                }
                return "";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean b(String str) {
        return str.contains("rest") || str.contains("apilocate");
    }

    public static /* synthetic */ String a(dj djVar) {
        return djVar.n;
    }

    public static /* synthetic */ boolean a(dj djVar, String str) {
        return djVar.a(str);
    }

    private static String a(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        HashMap<String, String> map2 = dg.e;
        if (map2 != null) {
            if (map != null) {
                map.putAll(map2);
            } else {
                map = map2;
            }
        }
        if (map == null || map.size() <= 0) {
            return str;
        }
        int iIndexOf = str.indexOf("?");
        if (iIndexOf >= 0) {
            HashMap map3 = new HashMap();
            String strSubstring = str.substring(iIndexOf);
            for (Map$Entry<String, String> map$Entry : map.entrySet()) {
                String key = map$Entry.getKey();
                String value = map$Entry.getValue();
                if (value == null) {
                    value = "";
                }
                if (!strSubstring.matches(".*[\\?\\&]" + URLEncoder.encode(key) + "=.*")) {
                    map3.put(key, value);
                }
            }
            map = map3;
        }
        if (map.size() == 0) {
            return str;
        }
        String strA = a(map);
        StringBuffer stringBuffer = new StringBuffer(str);
        if (iIndexOf >= 0) {
            if (!str.endsWith("?") && !str.endsWith("&")) {
                stringBuffer.append("&");
            }
        } else {
            stringBuffer.append("?");
        }
        if (strA != null) {
            stringBuffer.append(strA);
        }
        return stringBuffer.toString();
    }

    public final dn a(dm dmVar) throws bq {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        c(dmVar);
                                        String strA = a(this.m, dmVar.e());
                                        this.m = strA;
                                        dn dnVarB = di.b(strA, this.j);
                                        if (dnVarB != null) {
                                            this.u.d();
                                            return dnVarB;
                                        }
                                        dj$b dj_bA = a(dmVar, false);
                                        httpURLConnection = dj_bA.a;
                                        this.u.b = SystemClock.elapsedRealtime();
                                        httpURLConnection.connect();
                                        this.u.a();
                                        dn dnVarA = a(dj_bA);
                                        this.u.a(dnVarA);
                                        try {
                                            httpURLConnection.disconnect();
                                        } catch (Throwable th) {
                                            cp.a(th, "ht", "mgr");
                                        }
                                        this.u.d();
                                        return dnVarA;
                                    } catch (Throwable th2) {
                                        th2.printStackTrace();
                                        this.u.a(9);
                                        throw new bq(AMapException.ERROR_UNKNOWN);
                                    }
                                } catch (ConnectException e) {
                                    this.u.b(a(e));
                                    this.u.a(6);
                                    throw new bq(AMapException.ERROR_CONNECTION);
                                }
                            } catch (ConnectTimeoutException e2) {
                                e2.printStackTrace();
                                this.u.b(a(e2));
                                this.u.a(2);
                                throw new bq("IO 操作异常 - IOException");
                            }
                        } catch (bq e3) {
                            if (!e3.i() && e3.g() != 10) {
                                this.u.a(e3.f());
                            }
                            throw e3;
                        } catch (MalformedURLException unused) {
                            this.u.a(8);
                            throw new bq("url异常 - MalformedURLException");
                        }
                    } catch (SocketTimeoutException e4) {
                        this.u.b(a(e4));
                        this.u.a(2);
                        throw new bq("socket 连接超时 - SocketTimeoutException");
                    } catch (IOException unused2) {
                        this.u.a(7);
                        throw new bq("IO 操作异常 - IOException");
                    }
                } catch (SocketException e5) {
                    this.u.b(a(e5));
                    this.u.a(6);
                    throw new bq(AMapException.ERROR_SOCKET);
                } catch (SSLException e6) {
                    e6.printStackTrace();
                    this.u.b(a(e6));
                    this.u.a(4);
                    throw new bq("IO 操作异常 - IOException");
                }
            } catch (InterruptedIOException unused3) {
                this.u.b(7101);
                this.u.a(7);
                throw new bq(AMapException.ERROR_UNKNOWN);
            } catch (UnknownHostException unused4) {
                this.u.a(9);
                throw new bq("未知主机 - UnKnowHostException");
            }
        } catch (Throwable th3) {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th4) {
                    cp.a(th4, "ht", "mgr");
                }
            }
            this.u.d();
            throw th3;
        }
    }

    public static void a() {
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
    private dn a(dj$b dj_b) throws Throwable {
        ?? r4;
        InputStream inputStream;
        PushbackInputStream pushbackInputStream;
        InputStream inputStream2;
        boolean zA;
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
                di.a();
                HttpURLConnection httpURLConnection = dj_b.a;
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                int responseCode = httpURLConnection.getResponseCode();
                if (headerFields == null) {
                    zA = false;
                } else {
                    List<String> list = headerFields.get("gsid");
                    if (list != null && list.size() > 0) {
                        str = list.get(0);
                    }
                    this.u.c.k = b(headerFields);
                    try {
                        if (TextUtils.isEmpty(this.j)) {
                            zA = false;
                        } else {
                            if (this.o) {
                                if (headerFields.containsKey("sc")) {
                                    zA = a(headerFields, false);
                                    c = 1;
                                } else {
                                    bs.b(this.j);
                                    zA = false;
                                    c = 0;
                                }
                            } else {
                                zA = a(headerFields, true);
                                c = 2;
                            }
                            try {
                                if (zA) {
                                    if (this.j.equals("loc")) {
                                        String host = this.s;
                                        if (TextUtils.isEmpty(host)) {
                                            host = httpURLConnection.getURL().getHost();
                                        }
                                        bs.a(this.j, c == 2, host, host, this.n);
                                    } else {
                                        bs.b(this.j, c == 2);
                                    }
                                } else if (c == 1) {
                                    di.a(false, this.j);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
                if (responseCode == 200) {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        this.u.b = SystemClock.elapsedRealtime();
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            pushbackInputStream = new PushbackInputStream(inputStream, 2);
                            try {
                                byte[] bArr = new byte[2];
                                pushbackInputStream.read(bArr);
                                pushbackInputStream.unread(bArr);
                                gZIPInputStream = (bArr[0] == 31 && bArr[1] == -117) ? new GZIPInputStream(pushbackInputStream) : pushbackInputStream;
                                byte[] bArr2 = new byte[DataUtil.SIZE_1K];
                                while (true) {
                                    int i = gZIPInputStream.read(bArr2);
                                    if (i == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream2.write(bArr2, 0, i);
                                }
                                this.u.c();
                                cs.b();
                                dn dnVar = new dn();
                                dnVar.a = byteArrayOutputStream2.toByteArray();
                                dnVar.b = headerFields;
                                dnVar.c = this.g;
                                dnVar.d = str;
                                dnVar.e = zA;
                                di.a(httpURLConnection.getURL(), dnVar);
                                this.u.a(dnVar.a.length);
                                try {
                                    byteArrayOutputStream2.close();
                                } catch (Throwable th) {
                                    cp.a(th, "ht", "par");
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th2) {
                                        cp.a(th2, "ht", "par");
                                    }
                                }
                                try {
                                    pushbackInputStream.close();
                                } catch (Throwable th3) {
                                    cp.a(th3, "ht", "par");
                                }
                                try {
                                    gZIPInputStream.close();
                                } catch (Throwable th4) {
                                    cp.a(th4, "ht", "par");
                                }
                                return dnVar;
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
                                    if (e instanceof InterruptedIOException) {
                                        bq bqVar = new bq("IO 操作异常 - IOException", str, this.g);
                                        if (!TextUtils.isEmpty(e.getMessage()) && e.getMessage().equals("thread interrupted")) {
                                            bqVar.j();
                                            throw bqVar;
                                        }
                                        throw bqVar;
                                    }
                                    throw e;
                                } catch (Throwable th5) {
                                    th = th5;
                                    r4 = inputStream2;
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Throwable th6) {
                                            cp.a(th6, "ht", "par");
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable th7) {
                                            cp.a(th7, "ht", "par");
                                        }
                                    }
                                    if (pushbackInputStream != null) {
                                        try {
                                            pushbackInputStream.close();
                                        } catch (Throwable th8) {
                                            cp.a(th8, "ht", "par");
                                        }
                                    }
                                    if (r4 != 0) {
                                        try {
                                            r4.close();
                                            throw th;
                                        } catch (Throwable th9) {
                                            cp.a(th9, "ht", "par");
                                            throw th;
                                        }
                                    }
                                    throw th;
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
                                    r4.close();
                                    throw th;
                                }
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
                } else {
                    bq bqVar2 = new bq("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode + "  " + str + " " + this.g, str, this.g);
                    bqVar2.a(httpURLConnection.getResponseMessage());
                    bqVar2.a(headerFields);
                    this.u.b(responseCode);
                    this.u.a(10);
                    bqVar2.h();
                    throw bqVar2;
                }
            } catch (Throwable th13) {
                th = th13;
                r4 = dj_b;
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

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (cn.jpush.android.service.WakedResultReceiver.CONTEXT_KEY.equals(r1[1]) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(Map<String, List<String>> map, boolean z) {
        List<String> list;
        try {
            List<String> list2 = map.get("sc");
            if (list2 != null && list2.size() > 0) {
                String str = list2.get(0);
                if (!TextUtils.isEmpty(str)) {
                    if (str.contains("#")) {
                        String[] strArrSplit = str.split("#");
                        if (strArrSplit.length > 1) {
                        }
                    }
                    if (!z) {
                        return true;
                    }
                    if (!map.containsKey("lct") || (list = map.get("lct")) == null || list.size() <= 0) {
                        return false;
                    }
                    String str2 = list.get(0);
                    if (TextUtils.isEmpty(str2)) {
                        return false;
                    }
                    return bs.a(this.j, Long.valueOf(str2).longValue());
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private void a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        String str;
        dj$c dj_cF;
        if (map != null) {
            try {
                for (String str2 : map.keySet()) {
                    httpURLConnection.addRequestProperty(str2, map.get(str2));
                }
            } catch (Throwable th) {
                cp.a(th, "ht", "adh");
                return;
            }
        }
        HashMap<String, String> map2 = dg.d;
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                httpURLConnection.addRequestProperty(str3, dg.d.get(str3));
            }
        }
        if (!this.m.contains("/v3/iasdkauth") && !TextUtils.isEmpty(this.j) && bs.a(this.j)) {
            this.o = true;
            httpURLConnection.addRequestProperty("lct", String.valueOf(bs.c(this.j)));
        }
        httpURLConnection.addRequestProperty("csid", this.g);
        if (a(this.u.c.e)) {
            dj$f dj_f = this.u;
            if (TextUtils.isEmpty(dj_f.c.c)) {
                str = "";
            } else {
                String strB = bw.b(dc.a(dj_f.c.c.getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                String str4 = dj_f.c.c;
                str = strB;
            }
            if (!TextUtils.isEmpty(str)) {
                httpURLConnection.addRequestProperty("sip", str);
            }
            if (bs.j && (dj_cF = bs.f()) != null) {
                httpURLConnection.addRequestProperty("nls", dj_cF.b());
                this.u.e = dj_cF;
            }
            dj$a dj_aE = bs.e();
            if (dj_aE != null) {
                httpURLConnection.addRequestProperty("nlf", dj_aE.b());
                this.u.d = dj_aE;
            }
        }
    }

    public static String a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map$Entry<String, String> map$Entry : map.entrySet()) {
            String key = map$Entry.getKey();
            String value = map$Entry.getValue();
            if (value == null) {
                value = "";
            }
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(URLEncoder.encode(key));
            sb.append("=");
            sb.append(URLEncoder.encode(value));
        }
        return sb.toString();
    }

    private boolean a(String str) {
        if (this.l) {
            return true;
        }
        return (!TextUtils.isEmpty(this.n) && (this.n.contains("rest") || this.n.contains("apilocate"))) || b(str);
    }

    private static int a(Exception exc) {
        if (exc instanceof SSLHandshakeException) {
            return 4101;
        }
        if (exc instanceof SSLKeyException) {
            return 4102;
        }
        if (exc instanceof SSLProtocolException) {
            return 4103;
        }
        if (exc instanceof SSLPeerUnverifiedException) {
            return 4104;
        }
        if (exc instanceof ConnectException) {
            return 6101;
        }
        if (exc instanceof SocketException) {
            return 6102;
        }
        if (exc instanceof ConnectTimeoutException) {
            return com.amap.api.services.core.AMapException.CODE_AMAP_NEARBY_KEY_NOT_BIND;
        }
        return exc instanceof SocketTimeoutException ? 2102 : 0;
    }
}
