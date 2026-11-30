package cn.jiguang.aj;

import android.content.Context;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$2 extends cn.jiguang.au.b {
    final /* synthetic */ Context a;
    final /* synthetic */ h b;

    public h$2(h hVar, Context context) {
        this.b = hVar;
        this.a = context;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        File file = new File(this.a.getFilesDir().getAbsolutePath() + File.separator + "sentry");
        if (file.exists() && file.isDirectory() && file.canWrite() && file.canRead()) {
            for (File file2 : file.listFiles(new h$2$1(this))) {
                String str = "sentry" + File.separator + file2.getName();
                JSONObject jSONObjectA = cn.jiguang.av.i.a(str);
                if (jSONObjectA != null) {
                    this.b.a(this.a, jSONObjectA, str);
                }
            }
        }
    }
}
