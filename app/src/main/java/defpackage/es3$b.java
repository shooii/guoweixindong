package defpackage;

import com.iflytek.sparkchain.core.tts.TTS$TTSError;
import com.iflytek.sparkchain.core.tts.TTS$TTSResult;
import com.iflytek.sparkchain.core.tts.TTSCallbacks;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class es3$b implements TTSCallbacks {
    public final /* synthetic */ es3 a;

    public es3$b(es3 es3Var) {
        this.a = es3Var;
    }

    public void onError(TTS$TTSError tTS$TTSError, Object obj) {
        tTS$TTSError.getCode();
        tTS$TTSError.getErrMsg();
        tTS$TTSError.getSid();
        if (es3.c(this.a)) {
            this.a.n();
        }
    }

    public void onResult(TTS$TTSResult tTS$TTSResult, Object obj) {
        byte[] data = tTS$TTSResult.getData();
        tTS$TTSResult.getLen();
        int status = tTS$TTSResult.getStatus();
        tTS$TTSResult.getSeq();
        tTS$TTSResult.getCed();
        tTS$TTSResult.getPybuf();
        tTS$TTSResult.getVersion();
        tTS$TTSResult.getSid();
        this.a.q(0, data);
        if (status == 2) {
            this.a.l();
            es3.d(this.a);
        }
    }
}
