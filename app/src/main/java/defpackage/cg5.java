package defpackage;

import net.bitdynamic.bitdynamicapp.view.WebSocketSpeechActivity$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class cg5 implements Runnable {
    public final /* synthetic */ WebSocketSpeechActivity$a a;
    public final /* synthetic */ String b;

    public /* synthetic */ cg5(WebSocketSpeechActivity$a webSocketSpeechActivity$a, String str) {
        this.a = webSocketSpeechActivity$a;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebSocketSpeechActivity$a.a(this.a, this.b);
    }
}
