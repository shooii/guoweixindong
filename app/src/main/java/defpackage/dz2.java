package defpackage;

import com.microsoft.cognitiveservices.speech.translation.TranslationRecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.util.EventHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class dz2 implements EventHandler {
    public final /* synthetic */ rz2$d a;

    public /* synthetic */ dz2(rz2$d rz2_d) {
        this.a = rz2_d;
    }

    public final void onEvent(Object obj, Object obj2) {
        rz2.e(this.a, obj, (TranslationRecognitionEventArgs) obj2);
    }
}
