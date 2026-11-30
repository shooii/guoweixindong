package defpackage;

import android.util.Log;
import com.iflytek.sparkchain.core.asr.ASR$ASRError;
import com.iflytek.sparkchain.core.asr.ASR$ASRResult;
import com.iflytek.sparkchain.core.asr.AsrCallbacks;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class nk4$a implements AsrCallbacks {
    public final /* synthetic */ nk4$b a;
    public final /* synthetic */ nk4 b;

    public nk4$a(nk4 nk4Var, nk4$b nk4_b) {
        this.b = nk4Var;
        this.a = nk4_b;
    }

    public void onError(ASR$ASRError aSR$ASRError, Object obj) {
        Log.e("AABB", "讯飞识别错误码: " + aSR$ASRError.getCode() + " 错误信息: " + aSR$ASRError.getErrMsg());
        nk4$b nk4_b = this.a;
        if (nk4_b != null) {
            nk4_b.onError(aSR$ASRError.getCode(), aSR$ASRError.getErrMsg());
        }
    }

    public void onResult(ASR$ASRResult aSR$ASRResult, Object obj) {
        aSR$ASRResult.getBestMatchText();
        int status = aSR$ASRResult.getStatus();
        StringBuilder sb = new StringBuilder();
        String strB = nk4.b(this.b, sb, aSR$ASRResult.getTranscriptions());
        if (status == 2) {
            this.b.g();
        }
        nk4$b nk4_b = this.a;
        if (nk4_b != null) {
            nk4_b.a(status, sb.toString(), strB);
        }
    }

    public void onBeginOfSpeech() {
    }

    public void onEndOfSpeech() {
    }
}
