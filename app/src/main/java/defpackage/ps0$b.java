package defpackage;

import android.content.Context;
import com.tencent.trtc.hardwareearmonitor.honor.HonorResultCode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ps0$b {
    public final Context a;
    public final Map b;
    public int c;
    public jc0 d;
    public boolean e;

    public ps0$b(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
        this.c = HonorResultCode.ADVANCED_RECORD_SUCCESS;
        this.d = jc0.a;
        this.e = true;
        HashMap map = new HashMap(8);
        this.b = map;
        map.put(0, 1000000L);
        map.put(2, -9223372036854775807L);
        map.put(3, -9223372036854775807L);
        map.put(4, -9223372036854775807L);
        map.put(5, -9223372036854775807L);
        map.put(10, -9223372036854775807L);
        map.put(9, -9223372036854775807L);
        map.put(7, -9223372036854775807L);
    }

    public ps0 a() {
        return new ps0(this.a, this.b, this.c, this.d, this.e, null);
    }
}
