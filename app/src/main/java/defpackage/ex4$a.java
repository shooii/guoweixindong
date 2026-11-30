package defpackage;

import android.util.Log;
import java.nio.ByteBuffer;
import net.bitdynamic.bitdynamicapp.model.SynthesizerBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ex4$a implements ex4$b {
    public final /* synthetic */ int a;
    public final /* synthetic */ ex4 b;

    public ex4$a(ex4 ex4Var, int i) {
        this.b = ex4Var;
        this.a = i;
    }

    @Override // defpackage.ex4$b
    public void b(byte[] bArr, int i, int i2) {
        synchronized (ex4.c(this.b)) {
            ex4.c(this.b).offer(new SynthesizerBuffer(this.a, ByteBuffer.wrap(bArr)));
        }
        ex4.d(this.b);
    }

    @Override // defpackage.ex4$b
    public void onError(int i, String str) {
        Log.e("AABB", "speakQueued 合成错误: code=" + i + ", msg=" + str);
    }

    @Override // defpackage.ex4$b
    public void a(String str) {
    }
}
