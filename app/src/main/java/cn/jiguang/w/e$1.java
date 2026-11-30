package cn.jiguang.w;

import android.content.Context;
import cn.jiguang.av.i;
import java.io.File;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$1 implements Runnable {
    final /* synthetic */ String a;

    public e$1(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            synchronized (e.b()) {
                try {
                    Context contextA = cn.jiguang.av.c.a(null);
                    if (contextA != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(contextA.getFilesDir());
                        String str = File.separator;
                        sb.append(str);
                        sb.append(e.a);
                        sb.append(str);
                        File file = new File(sb.toString() + e.b);
                        File parentFile = file.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        if (!file.exists()) {
                            file.createNewFile();
                            f.a("Logger", "create log file: " + file.getName());
                        }
                        e.a(file);
                        i.a(file, this.a + "\n");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            f.i("Logger", "write logs to file error is " + th2.getMessage());
        }
    }
}
