package defpackage;

import com.iflytek.sparkchain.core.tts.TTS$TTSError;
import com.iflytek.sparkchain.core.tts.TTS$TTSResult;
import com.iflytek.sparkchain.core.tts.TTSCallbacks;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class es3$a implements TTSCallbacks {
    public final /* synthetic */ int a;
    public final /* synthetic */ es3 b;

    public es3$a(es3 es3Var, int i) {
        this.b = es3Var;
        this.a = i;
    }

    public void onError(TTS$TTSError tTS$TTSError, Object obj) {
        tTS$TTSError.getCode();
        tTS$TTSError.getErrMsg();
        if (es3.c(this.b)) {
            this.b.n();
        }
    }

    public void onResult(TTS$TTSResult tTS$TTSResult, Object obj) {
        byte[] data = tTS$TTSResult.getData();
        int status = tTS$TTSResult.getStatus();
        this.b.q(this.a, data);
        if (status == 2) {
            es3.d(this.b);
        }
    }
}
