package defpackage;

import com.microsoft.cognitiveservices.speech.translation.TranslationRecognitionEventArgs;
import net.bitdynamic.bitdynamicapp.view.DeviceNoFoundActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class t01 implements Runnable {
    public final /* synthetic */ DeviceNoFoundActivity a;
    public final /* synthetic */ TranslationRecognitionEventArgs b;

    public /* synthetic */ t01(DeviceNoFoundActivity deviceNoFoundActivity, TranslationRecognitionEventArgs translationRecognitionEventArgs) {
        this.a = deviceNoFoundActivity;
        this.b = translationRecognitionEventArgs;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceNoFoundActivity.K0(this.a, this.b);
    }
}
