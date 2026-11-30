package defpackage;

import com.microsoft.cognitiveservices.speech.SpeechRecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.util.EventHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class oz2 implements EventHandler {
    public final /* synthetic */ rz2$b a;

    public /* synthetic */ oz2(rz2$b rz2_b) {
        this.a = rz2_b;
    }

    public final void onEvent(Object obj, Object obj2) {
        rz2.k(this.a, obj, (SpeechRecognitionEventArgs) obj2);
    }
}
