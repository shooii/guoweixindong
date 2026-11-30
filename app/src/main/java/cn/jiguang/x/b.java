package cn.jiguang.x;

import android.content.Context;
import cn.jiguang.av.x;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import cn.jiguang.w.f;
import java.io.File;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public static boolean a(Context context, String str, File file) {
        f.c("UploadLogUtils", "url is : " + str + "\n fileName is : " + file.getName());
        RandomAccessFile randomAccessFile = null;
        try {
            byte[] bArr = new byte[(int) file.length()];
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                randomAccessFile2.read(bArr);
                HttpRequest httpRequest = new HttpRequest(str);
                httpRequest.setRequestProperty("Connection", "Keep-Alive");
                httpRequest.setRequestProperty("Content-Type", "multipart/form-data");
                httpRequest.setUseCaches(false);
                httpRequest.setHaveRspData(true);
                httpRequest.setDoInPut(true);
                httpRequest.setDoOutPut(true);
                httpRequest.setBody(bArr);
                HttpResponse httpResponse = HttpUtils.httpResponse(context, httpRequest, false, true);
                int responseCode = httpResponse.getResponseCode();
                f.c("UploadLogUtils", "response code is " + responseCode + ", response message is " + httpResponse.toString());
                if (responseCode == 200) {
                    x.a(randomAccessFile2);
                    return true;
                }
                String responseBody = httpResponse.getResponseBody();
                cn.jiguang.w.b.a(context, false, "", responseBody);
                f.c("UploadLogUtils", "error response is : " + responseBody);
                x.a(randomAccessFile2);
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                try {
                    f.c("UploadLogUtils", "error message is : " + th.getMessage());
                } finally {
                    x.a(randomAccessFile);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return false;
    }
}
