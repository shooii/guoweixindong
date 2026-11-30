package cn.jiguang.commons.t;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import cn.jiguang.commons.L.ad;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    Context a;
    String c = ad.d("7vqR3nNqKoDAlUrx74tE1g==");
    public final LinkedBlockingQueue d = new LinkedBlockingQueue(1);
    ServiceConnection e = new c$a(this);

    public c(Context context) {
        this.a = context;
    }

    public String a() {
        try {
            String packageName = this.a.getPackageName();
            a(packageName);
            Intent intent = new Intent();
            intent.setClassName(this.c, ad.d("dYE0CPNDFJTaYbJHvdYTEBK/MhYfAvKlbba3ZFsuZ+on9OG47ABUmhfzcQhqhJOU"));
            intent.setAction(ad.d("AdKS/+o+CvOMDbvCnPWRYUnA2ZKRLZpCerAAd95VliYNvOuVTnj4/o7GUNhJXhWl"));
            intent.putExtra(ad.d("iCmt493CpcicRY98bz8pUhEUlhy7cl4p/yoqnN2nlNM="), packageName);
            if (!this.a.bindService(intent, this.e, 1)) {
                return "";
            }
            try {
                d dVar = new d((IBinder) this.d.take());
                String strA = dVar.a();
                dVar.c();
                this.a.unbindService(this.e);
                this.a.unbindService(this.e);
                return strA;
            } catch (Throwable th) {
                try {
                    cn.jiguang.commons.w.a.f("MsaOpenIDHelper", "getOAID error: " + th.getMessage());
                    return "";
                } finally {
                    this.a.unbindService(this.e);
                }
            }
        } catch (Throwable th2) {
            cn.jiguang.commons.w.a.f("MsaOpenIDHelper", "get o failed: " + th2.getMessage());
            return "";
        }
    }

    private void a(String str) {
        Intent intent = new Intent();
        intent.setClassName(this.c, ad.d("dYE0CPNDFJTaYbJHvdYTELPkLL9xmlHysh4O1rCwUiLYHLJ6VxirNHcrSo3Xn2UJ"));
        intent.setAction(ad.d("AdKS/+o+CvOMDbvCnPWRYS8wCU0Ooy6tyMT0tXjLMUvWRKeDq6D985Ar35mAOPu+"));
        intent.putExtra(ad.d("iCmt493CpcicRY98bz8pUhEUlhy7cl4p/yoqnN2nlNM="), str);
        try {
            intent.putExtra(ad.d("iCmt493CpcicRY98bz8pUjI+wbDT5u8oLPJxFa2B2Zg="), true);
            this.a.startService(intent);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("MsaOpenIDHelper", "startMsaklServer error: " + th.getMessage());
        }
    }
}
