package cn.jiguang.w;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.av.i;
import cn.jiguang.av.x;
import java.io.File;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$1 extends cn.jiguang.au.b {
    final /* synthetic */ Context a;

    public b$1(Context context) {
        this.a = context;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        String str;
        try {
            long jF = cn.jiguang.d.a.f(this.a);
            if (jF == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.a.getFilesDir());
            String str2 = File.separator;
            sb.append(str2);
            sb.append("nes");
            String string = sb.toString();
            String str3 = "android-" + cn.jiguang.av.a.i(this.a) + "-" + jF + ".zip";
            String str4 = this.a.getFilesDir() + str2 + str3;
            x.a(string, str4);
            File file = new File(str4);
            if (file.getParentFile().exists()) {
                if (file.exists() && file.length() != 0) {
                    String strA = b.a(this.a, str3);
                    if (TextUtils.isEmpty(strA)) {
                        f.c("LogFileHelper", "getUploadToken url is empty");
                    } else if (cn.jiguang.x.b.a(this.a, strA, file)) {
                        i.b(new File(string));
                    }
                    file.delete();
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
