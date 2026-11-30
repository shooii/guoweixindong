package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.io.InputStream;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kt$e extends Thread {
    public final InputStream a;
    public r74 b;
    public final /* synthetic */ kt c;

    public kt$e(kt ktVar, r74 r74Var, InputStream inputStream) {
        this.c = ktVar;
        this.b = r74Var;
        this.a = inputStream;
    }

    public final void a() {
        int i;
        byte[] bArr = new byte[Segment.SHARE_MINIMUM];
        while (!isInterrupted()) {
            try {
                InputStream inputStream = this.a;
                if (inputStream == null || (i = inputStream.read(bArr)) <= 0) {
                    return;
                }
                us.d = true;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
                tp3.a(bArrCopyOf);
                this.b.d(bArrCopyOf);
                pw3.a(fy1.c);
                SystemClock.sleep(20L);
            } catch (Exception e) {
                Log.e("AABB", "读取蓝牙数据失败: " + e.getMessage());
                if (e.getMessage().contains("socket closed")) {
                    try {
                        kt.s(this.c);
                        return;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
                return;
            }
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        a();
    }
}
