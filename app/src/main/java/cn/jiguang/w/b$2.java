package cn.jiguang.w;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$2 extends cn.jiguang.au.b {
    final /* synthetic */ Context a;

    public b$2(Context context) {
        this.a = context;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        String str;
        String str2;
        String str3;
        try {
            long jF = cn.jiguang.d.a.f(this.a);
            if (jF == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.a.getFilesDir());
            String str4 = File.separator;
            sb.append(str4);
            sb.append(e.a);
            sb.append(str4);
            String string = sb.toString();
            File file = new File(string + e.b);
            if (file.getParentFile().exists()) {
                if (file.exists() && file.length() != 0) {
                    String strI = cn.jiguang.av.a.i(this.a);
                    String str5 = "android-" + strI + "-" + jF + ".aes";
                    File file2 = new File(string.concat(str5));
                    if (file2.exists()) {
                        file2.delete();
                        file2.createNewFile();
                        str2 = " repeat Create aesFile : " + file2.getName();
                    } else {
                        file2.createNewFile();
                        str2 = "Create aesFile : " + file2.getName();
                    }
                    f.a("LogFileHelper", str2);
                    cn.jiguang.x.a.a(cn.jiguang.v.a.a(this.a), file, file2);
                    if (file2.length() != 0) {
                        String strA = b.a(this.a, str5);
                        if (TextUtils.isEmpty(strA)) {
                            str3 = "getUploadToken url is empty";
                        } else {
                            boolean zA = cn.jiguang.x.b.a(this.a, strA, file2);
                            if (zA) {
                                if (d.c(this.a)) {
                                    file.delete();
                                }
                                b.a(this.a, zA, strI, "");
                            }
                        }
                        file2.delete();
                        return;
                    }
                    str3 = "aesFile encrypt fail";
                    f.c("LogFileHelper", str3);
                    file2.delete();
                    return;
                }
                str = "there is no log file to upload!";
            } else {
                str = "there is no log file dir!";
            }
            f.c("LogFileHelper", str);
        } catch (Throwable th) {
            f.i("LogFileHelper", "startUpload error is " + th.getMessage());
        }
    }
}
