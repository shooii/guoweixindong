package cn.jiguang.u;

import android.content.Context;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    private static final SimpleDateFormat a = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss z", Locale.ENGLISH);

    public static String a(Context context, String str, int i, String str2) {
        try {
            boolean zB = f.b(context);
            cn.jiguang.t.b.e("HttpUtils", " https sdk continueBusiness=" + zB);
            if (!zB) {
                cn.jiguang.t.b.e("HttpUtils", " https sdk limit");
                return null;
            }
            HttpURLConnection httpURLConnectionA = a(str);
            httpURLConnectionA.setRequestProperty("Content-Type", "application/json");
            httpURLConnectionA.setConnectTimeout(i);
            httpURLConnectionA.setReadTimeout(i);
            httpURLConnectionA.setRequestMethod("POST");
            httpURLConnectionA.setDoOutput(true);
            httpURLConnectionA.setDoInput(true);
            byte[] bytes = str2.getBytes();
            httpURLConnectionA.getOutputStream().write(bytes);
            int responseCode = httpURLConnectionA.getResponseCode();
            byte[] bArrA = a(httpURLConnectionA.getInputStream());
            f.a(context, str, bytes.length, bArrA != null ? bArrA.length : 0);
            cn.jiguang.t.b.e("HttpUtils", "httpPost:" + str + " responseCode:" + responseCode);
            if (200 == responseCode && bArrA != null) {
                return new String(bArrA, "UTF-8");
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.t.b.a("HttpUtils", "httpPost:" + str + " fail.", th);
            return null;
        }
    }

    public static File b(Context context, String str, int i, String str2) {
        try {
            boolean zB = f.b(context);
            cn.jiguang.t.b.e("HttpUtils", " https download continueBusiness=" + zB);
            if (!zB) {
                cn.jiguang.t.b.e("HttpUtils", " https sdk limit");
                return null;
            }
            HttpURLConnection httpURLConnectionA = a(str);
            httpURLConnectionA.setConnectTimeout(i);
            httpURLConnectionA.setReadTimeout(i);
            int responseCode = httpURLConnectionA.getResponseCode();
            byte[] bArrA = a(httpURLConnectionA.getInputStream());
            f.a(context, str, 0L, bArrA != null ? bArrA.length : 0);
            cn.jiguang.t.b.e("HttpUtils", "download:" + str + " responseCode:" + responseCode);
            if (200 != responseCode) {
                return null;
            }
            return a(str2, bArrA);
        } catch (Throwable th) {
            cn.jiguang.t.b.a("HttpUtils", "download:" + str + " fail." + th.getMessage(), th);
            return null;
        }
    }

    private static File a(String str, byte[] bArr) throws IOException {
        File file = new File(str);
        if (!file.getParentFile().exists()) {
            file.mkdirs();
        }
        if (file.exists()) {
            file.delete();
        }
        file.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file;
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static HttpURLConnection a(String str) {
        return (HttpURLConnection) new URL(str).openConnection();
    }

    public static byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[DataUtil.SIZE_1K];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        byteArrayOutputStream.flush();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        inputStream.close();
                        byteArrayOutputStream.close();
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                th = th;
                try {
                    cn.jiguang.t.b.a("HttpUtils", " readInputStream failed , error is : " + th.getMessage());
                    return null;
                } finally {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
    }
}
