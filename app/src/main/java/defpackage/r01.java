package defpackage;

import com.microsoft.cognitiveservices.speech.translation.TranslationRecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.util.EventHandler;
import net.bitdynamic.bitdynamicapp.view.DeviceNoFoundActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class r01 implements EventHandler {
    public final /* synthetic */ DeviceNoFoundActivity a;

    public /* synthetic */ r01(DeviceNoFoundActivity deviceNoFoundActivity) {
        this.a = deviceNoFoundActivity;
    }

    public final void onEvent(Object obj, Object obj2) {
        DeviceNoFoundActivity.N0(this.a, obj, (TranslationRecognitionEventArgs) obj2);
    }
}
