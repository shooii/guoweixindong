package defpackage;

import com.microsoft.cognitiveservices.speech.translation.TranslationRecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.util.EventHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class cz2 implements EventHandler {
    public final /* synthetic */ String a;
    public final /* synthetic */ rz2$d b;

    public /* synthetic */ cz2(String str, rz2$d rz2_d) {
        this.a = str;
        this.b = rz2_d;
    }

    public final void onEvent(Object obj, Object obj2) {
        rz2.n(this.a, this.b, obj, (TranslationRecognitionEventArgs) obj2);
    }
}
