package cn.jiguang.w;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.av.k;
import cn.jiguang.av.v;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedList;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public static String a;
    private static final String b;
    private static final String c;
    private static LinkedList<String> d;

    static {
        String strB = k.b(new byte[]{121, 68, 84, 105, 123, Command.COMMAND_ANC_MODE, 62, Command.INFO_BASS_ENGINE_VALUE, 67, 124, Command.COMMAND_OPUS_STATE, 115, Command.COMMAND_IN_EAR_DETECT, 5, 68, Command.COMMAND_ANC_MODE, Command.COMMAND_IN_EAR_DETECT, 124, 97, 69, 83, 113, Command.COMMAND_IN_EAR_DETECT, 117, 127, Command.INFO_BASS_ENGINE_VALUE, 87, 112, Command.COMMAND_DEVICE_INFO, 122, 124, 95, 80, 106});
        b = strB;
        String strB2 = k.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 69, Command.COMMAND_FIND_DEVICE, 109, 33, Command.COMMAND_FACTORY_RESET, 84, Command.INFO_ALL_EQ_SETTINGS, Command.COMMAND_VOICE_RECOGNITION, 97, 102, 103, 6, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 102, 89, 15, 117, 101, 121, 97, 67});
        c = strB2;
        a = "";
        LinkedList<String> linkedList = new LinkedList<>();
        d = linkedList;
        linkedList.clear();
        d.add(strB);
        d.add(strB2);
    }

    public static String a(Context context, String str) {
        try {
            String strA = cn.jiguang.v.a.a(context);
            if (TextUtils.isEmpty(strA)) {
                f.i("LogFileHelper", "request upload token failed because can't get appKey");
                return "";
            }
            v.a(context, d);
            for (String str2 : d) {
                long jF = cn.jiguang.d.a.f(context);
                if (jF == 0) {
                    f.i("LogFileHelper", "request l config failed because can't get uid");
                    return null;
                }
                String strJ = cn.jiguang.d.a.j(context);
                if (TextUtils.isEmpty(strJ)) {
                    f.i("LogFileHelper", "request l config failed because need register first");
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appkey", strA);
                jSONObject.put("uid", jF);
                jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
                jSONObject.put("key", str);
                String upperCase = v.f(jF + v.f(strJ).toUpperCase()).toUpperCase();
                if (TextUtils.isEmpty(upperCase)) {
                    return null;
                }
                String strEncodeToString = Base64.encodeToString((jF + ":" + upperCase).getBytes(), 10);
                if (TextUtils.isEmpty(strEncodeToString)) {
                    return null;
                }
                f.c("LogFileHelper", "url:" + str2 + ", param json:" + jSONObject.toString());
                HttpRequest httpRequest = new HttpRequest(str2);
                httpRequest.setRequestProperty("Content-Type", "application/json");
                httpRequest.setRequestProperty("Accept", "application/json");
                httpRequest.setRequestProperty("X-Http-Platform", "android");
                httpRequest.setRequestProperty("X-Http-Appkey", strA);
                httpRequest.setRequestProperty("Authorization", "Basic " + strEncodeToString);
                httpRequest.setRequestProperty("Charset", "UTF-8");
                httpRequest.setBody(jSONObject.toString());
                HttpResponse httpResponseHttpPost = HttpUtils.httpPost(context, httpRequest);
                int responseCode = httpResponseHttpPost.getResponseCode();
                f.c("LogFileHelper", "responseCode:" + responseCode);
                if (200 == responseCode) {
                    String responseBody = httpResponseHttpPost.getResponseBody();
                    f.c("LogFileHelper", "responseBody:" + responseBody);
                    if (TextUtils.isEmpty(responseBody)) {
                        continue;
                    } else {
                        f.c("LogFileHelper", "request upload token success,response body:" + responseBody);
                        JSONObject jSONObject2 = new JSONObject(responseBody);
                        if (jSONObject2.optInt(JThirdPlatFormInterface.KEY_CODE) == 2000) {
                            return jSONObject2.optJSONObject(JThirdPlatFormInterface.KEY_DATA) != null ? jSONObject2.optJSONObject(JThirdPlatFormInterface.KEY_DATA).optString("uploadPreSignedURL") : "";
                        }
                        f.i("LogFileHelper", "start to open log ");
                        a(context, false, "", jSONObject2.optString("content"));
                    }
                }
            }
            return "";
        } catch (Throwable th) {
            f.i("LogFileHelper", "getUploadToken error is " + th.getMessage());
            return "";
        }
    }

    public static void b(Context context) {
        if (context == null) {
            return;
        }
        int iIntValue = ((Integer) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aO())).intValue();
        int iE = cn.jiguang.e.c.e(context);
        boolean zD = cn.jiguang.e.c.d(context);
        int iMax = Math.max(iIntValue, 10);
        f.c("LogFileHelper", "startUpload delay is " + iMax + ", uploadLog is " + zD + ", serverUploadState is " + iE);
        if (iE == 0) {
            f.c("LogFileHelper", "serverUploadState is 0, not uploadLog");
        } else if (iE < 2 || zD) {
            cn.jiguang.au.d.a("DELAY_TASK", new b$2(context), iMax * 1000);
        } else {
            f.c("LogFileHelper", "serverUploadState is 2 and local_upload is false, not uploadLog");
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    public static String a(Context context, long j) {
        long j2;
        Throwable th;
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir());
        String str = File.separator;
        sb.append(str);
        sb.append(e.a);
        sb.append(str);
        String string = sb.toString();
        File file = new File(string);
        if (!file.exists() || !file.isDirectory()) {
            f.i("LogFileHelper", "Log directory does not exist or is not a directory: ".concat(string));
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            File[] fileArrListFiles = file.listFiles(new b$3());
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                Arrays.sort(fileArrListFiles, new b$4());
                j2 = j;
                for (File file2 : fileArrListFiles) {
                    try {
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new FileReader(file2));
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    long jA = a(line);
                                    if (jA > j) {
                                        sb2.append(line);
                                        sb2.append("\n");
                                    }
                                    j2 = jA;
                                } catch (Throwable th2) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                    throw th2;
                                }
                            }
                            bufferedReader.close();
                        } catch (IOException e) {
                            f.i("LogFileHelper", "Error reading log file: " + e.getMessage());
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        f.i("LogFileHelper", "Error merging logs: " + th.getMessage());
                        j = j2;
                        if (!TextUtils.isEmpty(sb2)) {
                            cn.jiguang.e.c.a(context, j);
                        }
                        return sb2.toString();
                    }
                }
                j = j2;
            }
        } catch (Throwable th5) {
            j2 = j;
            th = th5;
        }
        if (!TextUtils.isEmpty(sb2)) {
            cn.jiguang.e.c.a(context, j);
        }
        return sb2.toString();
    }

    private static long a(String str) {
        if (str != null) {
            try {
                if (str.length() > 23) {
                    Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ENGLISH).parse(str.substring(0, 23));
                    if (date != null) {
                        return date.getTime();
                    }
                    return 0L;
                }
            } catch (Throwable th) {
                f.i("LogFileHelper", "Error parsing timestamp from log: " + th.getMessage());
            }
        }
        return 0L;
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        int iIntValue = ((Integer) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aO())).intValue();
        if (iIntValue <= 10) {
            iIntValue = 10;
        }
        cn.jiguang.au.d.a("DELAY_TASK", new b$1(context), iIntValue * 1000);
    }

    public static void a(Context context, boolean z, String str, String str2) {
        if (((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.ay())).booleanValue()) {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.jiguang.openlog");
            launchIntentForPackage.putExtra("uid", cn.jiguang.d.a.f(context));
            launchIntentForPackage.putExtra("appKey", cn.jiguang.v.a.a(context));
            launchIntentForPackage.putExtra("appName", str);
            launchIntentForPackage.putExtra("content", str2);
            launchIntentForPackage.putExtra("result", z);
            context.startActivity(launchIntentForPackage);
        }
    }
}
