package cn.jpush.android.w;

import android.content.Context;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.ad.p;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.HashMap;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public static final String a = cn.jpush.android.ad.e.b(new byte[]{32, 0, 14, Command.COMMAND_LANGUAGE, Command.COMMAND_IN_EAR_DETECT, Command.COMMAND_IN_EAR_DETECT, Command.COMMAND_GESTURE_DISABLED, 1, Command.INFO_PRODUCT_COLOR, Command.COMMAND_AUTO_ANSWER});
    private static final String b = cn.jpush.android.ad.e.b(new byte[]{62, 82, Command.COMMAND_IN_EAR_DETECT, 113, Command.INFO_ANC_GAIN_NUM, 93, 73, 85, 84, 2, Command.INFO_PRODUCT_COLOR, 92, 58, 34, Command.COMMAND_NOTIFY, 115, Command.INFO_ANC_GAIN_NUM, Command.COMMAND_CLEAR_PAIR_RECORD, 78, 84, 32, 3, Command.INFO_ANC_GAIN_NUM, Command.COMMAND_NOTIFY, 57, 83, 32, 114, Command.INFO_PRODUCT_COLOR, 93, Command.COMMAND_TRANSPARENCY_GAIN, 82});
    private static HashMap<String, String> c = new HashMap<>();

    /* JADX WARN: Code duplicated, block: B:68:0x013f A[Catch: all -> 0x0168, TRY_ENTER, TryCatch #6 {all -> 0x0168, blocks: (B:60:0x011b, B:61:0x011e, B:83:0x0162, B:70:0x0144, B:68:0x013f), top: B:98:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0144 A[Catch: all -> 0x0168, PHI: r9 r14
  0x0144: PHI (r9v3 java.net.HttpURLConnection) = (r9v2 java.net.HttpURLConnection), (r9v4 java.net.HttpURLConnection) binds: [B:84:0x0165, B:69:0x0142] A[DONT_GENERATE, DONT_INLINE]
  0x0144: PHI (r14v3 byte[]) = (r14v2 byte[]), (r14v4 byte[]) binds: [B:84:0x0165, B:69:0x0142] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #6 {all -> 0x0168, blocks: (B:60:0x011b, B:61:0x011e, B:83:0x0162, B:70:0x0144, B:68:0x013f), top: B:98:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x014d A[Catch: all -> 0x0148, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0148, blocks: (B:75:0x014d, B:66:0x012a), top: B:98:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0162 A[Catch: all -> 0x0168, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x0168, blocks: (B:60:0x011b, B:61:0x011e, B:83:0x0162, B:70:0x0144, B:68:0x013f), top: B:98:0x0046 }] */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0155: IF  (r13 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:79:0x015a (LINE:342), block:B:77:0x0155 */
    private static byte[] a(Context context, String str, String str2, int i, boolean z) {
        Throwable th;
        InputStream inputStream;
        byte[] bArrA;
        InputStream inputStream2;
        String str3;
        Logger.d("HttpManager", "action:httpGetIconBytes-" + str);
        boolean zIsContinueBusiness = JCoreHelper.isContinueBusiness(context);
        Logger.w("HttpManager", " https sdk continueBusiness=" + zIsContinueBusiness);
        HttpURLConnection httpURLConnection = null;
        InputStream inputStream3 = null;
        httpURLConnection = null;
        if (!zIsContinueBusiness) {
            Logger.w("HttpManager", " https sdk limit");
            return null;
        }
        int i2 = i > 30720 ? i : 30720;
        try {
            try {
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        try {
                            httpURLConnection2.setRequestProperty("Accept-Encoding", "identity");
                            httpURLConnection2.addRequestProperty("Connection", "Close");
                            httpURLConnection2.setConnectTimeout(30000);
                            httpURLConnection2.setReadTimeout(5000);
                            int responseCode = httpURLConnection2.getResponseCode();
                            if (responseCode == 200) {
                                int contentLength = httpURLConnection2.getContentLength();
                                inputStream = httpURLConnection2.getInputStream();
                                if (inputStream != null) {
                                    try {
                                        bArrA = a(inputStream);
                                    } catch (SocketTimeoutException | ConnectTimeoutException unused) {
                                        bArrA = null;
                                        httpURLConnection = httpURLConnection2;
                                        if (z) {
                                            c.put(str, "1000");
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        return bArrA;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bArrA = null;
                                        httpURLConnection = httpURLConnection2;
                                        Logger.w("HttpManager", "httpGetIconBytes failed:" + th.getMessage());
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        return bArrA;
                                    }
                                } else {
                                    bArrA = null;
                                }
                                try {
                                    try {
                                        JCoreHelper.netMonitor(context, str, str2, 0L, bArrA.length);
                                        if (contentLength == 0) {
                                            Logger.d("HttpManager", "httpGetIconBytes - Unexpected: downloaded bytes content length is 0");
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Throwable unused2) {
                                                }
                                            }
                                            httpURLConnection2.disconnect();
                                            return null;
                                        }
                                        if (contentLength > i2) {
                                            Logger.d("HttpManager", "httpGetIconBytes - Unexpected:icon  size too big,max size is" + i2);
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                            httpURLConnection2.disconnect();
                                            return null;
                                        }
                                        if (bArrA.length < contentLength) {
                                            Logger.d("HttpManager", "httpGetIconBytes - Download bytes failed. Got bytes len < header content length.");
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Throwable unused4) {
                                                }
                                            }
                                            httpURLConnection2.disconnect();
                                            return null;
                                        }
                                        inputStream3 = inputStream;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        httpURLConnection = httpURLConnection2;
                                        Logger.w("HttpManager", "httpGetIconBytes failed:" + th.getMessage());
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                    }
                                } catch (SocketTimeoutException | ConnectTimeoutException unused5) {
                                    httpURLConnection = httpURLConnection2;
                                    if (z) {
                                        c.put(str, "1000");
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                }
                            } else {
                                if (400 == responseCode) {
                                    str3 = "httpGetIconBytes - server response failure - " + str;
                                } else if (404 == responseCode) {
                                    str3 = "httpGetIconBytes - Request path does not exist: 404 - " + str;
                                } else {
                                    str3 = "httpGetIconBytes - Other wrong response status - " + responseCode + ", url:" + str;
                                }
                                Logger.d("HttpManager", str3);
                                bArrA = null;
                            }
                            if (inputStream3 != null) {
                                inputStream3.close();
                            }
                            httpURLConnection2.disconnect();
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                            bArrA = null;
                        }
                    } catch (SocketTimeoutException | ConnectTimeoutException unused6) {
                        inputStream = null;
                        bArrA = null;
                    }
                } catch (Throwable th5) {
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Throwable unused7) {
                            throw th5;
                        }
                    }
                    if (0 == 0) {
                        throw th5;
                    }
                    httpURLConnection.disconnect();
                    throw th5;
                }
            } catch (Throwable unused8) {
            }
        } catch (SocketTimeoutException | ConnectTimeoutException unused9) {
            inputStream = null;
            bArrA = null;
        } catch (Throwable th6) {
            th = th6;
            inputStream = null;
            bArrA = null;
        }
        return bArrA;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e8 A[PHI: r6 r9 r11 r12
  0x00e8: PHI (r6v3 int) = (r6v2 int), (r6v4 int) binds: [B:52:0x00e6, B:89:0x019a] A[DONT_GENERATE, DONT_INLINE]
  0x00e8: PHI (r9v5 java.io.InputStream) = (r9v4 java.io.InputStream), (r9v6 java.io.InputStream) binds: [B:52:0x00e6, B:89:0x019a] A[DONT_GENERATE, DONT_INLINE]
  0x00e8: PHI (r11v5 java.net.HttpURLConnection) = (r11v4 java.net.HttpURLConnection), (r11v6 java.net.HttpURLConnection) binds: [B:52:0x00e6, B:89:0x019a] A[DONT_GENERATE, DONT_INLINE]
  0x00e8: PHI (r12v3 int) = (r12v2 int), (r12v4 int) binds: [B:52:0x00e6, B:89:0x019a] A[DONT_GENERATE, DONT_INLINE]] */
    public static byte[] b(Context context, String str, String str2, int i, long j) throws Throwable {
        Throwable th;
        byte[] bArrA;
        HttpURLConnection httpURLConnection;
        boolean zIsContinueBusiness = JCoreHelper.isContinueBusiness(context);
        Logger.w("HttpManager", " https sdk continueBusiness=" + zIsContinueBusiness);
        if (!zIsContinueBusiness) {
            Logger.w("HttpManager", " https sdk limit");
            return null;
        }
        int i2 = 1;
        if (i >= 1 && i <= 10) {
            i2 = i;
        }
        long j2 = (j < 200 || j > JConstants.MIN) ? 2000L : j;
        Logger.d("HttpManager", "action:httpGet - " + str);
        int responseCode = -1;
        int i3 = 0;
        int contentLength = 0;
        InputStream inputStream = null;
        HttpURLConnection httpURLConnection2 = null;
        while (true) {
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                        httpURLConnection.addRequestProperty("Connection", "Close");
                        responseCode = httpURLConnection.getResponseCode();
                        Logger.v("HttpManager", "statusCode:" + responseCode);
                        if (responseCode == 200) {
                            contentLength = httpURLConnection.getContentLength();
                            inputStream = httpURLConnection.getInputStream();
                            if (inputStream == null) {
                                bArrA = null;
                                break;
                            }
                            bArrA = a(inputStream);
                            break;
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        httpURLConnection.disconnect();
                        httpURLConnection2 = httpURLConnection;
                        if (i3 >= i2) {
                            return null;
                        }
                        i3++;
                        try {
                            Thread.sleep(((long) i3) * j2);
                        } catch (InterruptedException unused2) {
                        }
                    } catch (SSLHandshakeException e) {
                        e = e;
                        httpURLConnection2 = httpURLConnection;
                        Logger.dd("HttpManager", "Catch SSLHandshakeException, http client execute error!" + e.getMessage());
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        bArrA = null;
                    } catch (SSLPeerUnverifiedException unused4) {
                        httpURLConnection2 = httpURLConnection;
                        Logger.ee("HttpManager", "Catch SSLPeerUnverifiedException, http client execute error!");
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused5) {
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        httpURLConnection2 = httpURLConnection;
                        Logger.d("HttpManager", "http client execute error:" + e.getMessage());
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused6) {
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection2 = httpURLConnection;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused7) {
                            }
                        }
                        if (httpURLConnection2 == null) {
                            throw th;
                        }
                        httpURLConnection2.disconnect();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (SSLHandshakeException e3) {
                e = e3;
            } catch (SSLPeerUnverifiedException unused8) {
            } catch (Exception e4) {
                e = e4;
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused9) {
            }
        }
        httpURLConnection.disconnect();
        int i4 = responseCode;
        JCoreHelper.netMonitor(context, str, str2, 0L, bArrA != null ? bArrA.length : 0);
        if (200 == i4) {
            try {
                if (contentLength == 0) {
                    Logger.d("HttpManager", "Unexpected: downloaded bytes content length is 0");
                    return null;
                }
                if (bArrA.length >= contentLength) {
                    return bArrA;
                }
                Logger.d("HttpManager", "Download bytes failed. Got bytes len < header content length.");
                return null;
            } catch (Exception e5) {
                Logger.d("HttpManager", "parse response error:" + e5.getMessage());
                return null;
            }
        }
        if (400 == i4) {
            Logger.d("HttpManager", "server response failure - " + str);
            return null;
        }
        if (404 == i4) {
            Logger.d("HttpManager", "Request path does not exist: 404 - " + str);
            return null;
        }
        Logger.d("HttpManager", "Other wrong response status - " + i4 + ", url:" + str);
        return null;
    }

    public static String a(String str) {
        HashMap<String, String> map = c;
        if (map == null || map.size() <= 0 || !c.containsKey(str)) {
            return null;
        }
        return c.get(str);
    }

    public static byte[] a(Context context, String str, String str2, int i, int i2) {
        return a(context, str, str2, i, i2, false);
    }

    public static byte[] a(Context context, String str, String str2, int i, int i2, boolean z) {
        byte[] bArrA = null;
        for (int i3 = 0; i3 < i; i3++) {
            bArrA = a(context, str, str2, i2, z);
            if (bArrA != null) {
                return bArrA;
            }
        }
        return bArrA;
    }

    public static byte[] a(Context context, String str, String str2, int i, long j, int i2) {
        byte[] bArrB = null;
        for (int i3 = 0; i3 < i2; i3++) {
            bArrB = b(context, str, str2, i, j);
            if (bArrB != null) {
                return bArrB;
            }
        }
        return bArrB;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x013b  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.net.HttpURLConnection] */
    public static String a(Context context, String str, String str2, int i, long j) {
        Closeable closeable;
        int responseCode;
        ?? r15;
        ?? r1;
        ?? inputStream;
        String str3 = str;
        Logger.d("HttpManager", "action:httpSimpleGet - " + str3);
        boolean zIsContinueBusiness = JCoreHelper.isContinueBusiness(context);
        Logger.w("HttpManager", " https sdk continueBusiness=" + zIsContinueBusiness);
        Closeable closeable2 = null;
        if (!zIsContinueBusiness) {
            Logger.w("HttpManager", " https sdk limit");
            return null;
        }
        int i2 = (i < 1 || i > 10) ? 1 : i;
        long j2 = (j < 200 || j > JConstants.MIN) ? 2000L : j;
        int i3 = -1;
        int i4 = 0;
        String str4 = null;
        while (true) {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                try {
                    httpURLConnection.setRequestProperty("Connection", "Close");
                    httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                    responseCode = httpURLConnection.getResponseCode();
                    try {
                        Logger.v("HttpManager", "statusCode:" + responseCode);
                        if (responseCode == 200) {
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArrA = a((InputStream) inputStream);
                                closeable = closeable2;
                                try {
                                    JCoreHelper.netMonitor(context, str3, str2, 0L, bArrA.length);
                                    String str5 = new String(bArrA, "UTF-8");
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Throwable unused) {
                                    }
                                    try {
                                        p.a((Closeable) inputStream);
                                        return str5;
                                    } catch (AssertionError e) {
                                        e = e;
                                        str4 = str5;
                                    } catch (Exception e2) {
                                        e = e2;
                                        str4 = str5;
                                        Logger.d("HttpManager", "http client execute error:" + e.getMessage());
                                        i3 = responseCode;
                                        if (i4 >= i2) {
                                            return str4;
                                        }
                                        i4++;
                                        try {
                                            Thread.sleep(j2);
                                        } catch (InterruptedException unused2) {
                                        }
                                        str3 = str;
                                        closeable2 = closeable;
                                    }
                                } catch (Throwable unused3) {
                                    r1 = httpURLConnection;
                                    r15 = inputStream;
                                    try {
                                        Logger.d("HttpManager", "httpSimpleGet failed,retriedCount:" + i4 + ",statusCode:" + responseCode);
                                        if (r1 != 0) {
                                            try {
                                                r1.disconnect();
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                        try {
                                            p.a((Closeable) r15);
                                        } catch (AssertionError e3) {
                                            e = e3;
                                            Logger.e("HttpManager", "Catch AssertionError to avoid http close crash - " + e.toString());
                                        } catch (Exception e4) {
                                            e = e4;
                                            Logger.d("HttpManager", "http client execute error:" + e.getMessage());
                                        }
                                        i3 = responseCode;
                                        if (i4 >= i2) {
                                            return str4;
                                        }
                                        i4++;
                                        Thread.sleep(j2);
                                        str3 = str;
                                        closeable2 = closeable;
                                    } catch (Throwable th) {
                                        if (r1 != 0) {
                                            try {
                                                r1.disconnect();
                                            } catch (Throwable unused5) {
                                            }
                                        }
                                        p.a((Closeable) r15);
                                        throw th;
                                    }
                                }
                            } catch (Throwable unused6) {
                                closeable = closeable2;
                            }
                        } else {
                            closeable = closeable2;
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable unused7) {
                            }
                            p.a(closeable);
                            i3 = responseCode;
                            if (i4 >= i2) {
                                return str4;
                            }
                            i4++;
                            Thread.sleep(j2);
                            str3 = str;
                            closeable2 = closeable;
                        }
                    } catch (Throwable unused8) {
                        closeable = closeable2;
                        r1 = httpURLConnection;
                        r15 = closeable;
                        Logger.d("HttpManager", "httpSimpleGet failed,retriedCount:" + i4 + ",statusCode:" + responseCode);
                        if (r1 != 0) {
                            r1.disconnect();
                        }
                        p.a((Closeable) r15);
                        i3 = responseCode;
                        if (i4 >= i2) {
                            return str4;
                        }
                        i4++;
                        Thread.sleep(j2);
                        str3 = str;
                        closeable2 = closeable;
                    }
                } catch (Throwable unused9) {
                    closeable = closeable2;
                    responseCode = i3;
                    inputStream = closeable;
                }
            } catch (Throwable unused10) {
                closeable = closeable2;
                responseCode = i3;
                Closeable closeable3 = closeable;
                r15 = closeable3;
                r1 = closeable3;
            }
            Logger.e("HttpManager", "Catch AssertionError to avoid http close crash - " + e.toString());
            i3 = responseCode;
            if (i4 >= i2) {
                return str4;
            }
            i4++;
            Thread.sleep(j2);
            str3 = str;
            closeable2 = closeable;
        }
    }

    public static byte[] a(InputStream inputStream) {
        return p.b(inputStream);
    }

    public static void b(String str) {
        try {
            HashMap<String, String> map = c;
            if (map != null) {
                map.remove(str);
            }
        } catch (Throwable unused) {
        }
    }
}
