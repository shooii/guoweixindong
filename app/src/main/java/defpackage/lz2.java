package defpackage;

import com.microsoft.cognitiveservices.speech.SpeechRecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.util.EventHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class lz2 implements EventHandler {
    public final /* synthetic */ rz2 a;
    public final /* synthetic */ rz2$a b;

    public /* synthetic */ lz2(rz2 rz2Var, rz2$a rz2_a) {
        this.a = rz2Var;
        this.b = rz2_a;
    }

    public final void onEvent(Object obj, Object obj2) {
        rz2.c(this.a, this.b, obj, (SpeechRecognitionEventArgs) obj2);
    }
}
