package defpackage;

import com.microsoft.cognitiveservices.speech.SpeechSynthesizer;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class nz2 implements Runnable {
    public final /* synthetic */ Future a;
    public final /* synthetic */ SpeechSynthesizer b;

    public /* synthetic */ nz2(Future future, SpeechSynthesizer speechSynthesizer) {
        this.a = future;
        this.b = speechSynthesizer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rz2.f(this.a, this.b);
    }
}
