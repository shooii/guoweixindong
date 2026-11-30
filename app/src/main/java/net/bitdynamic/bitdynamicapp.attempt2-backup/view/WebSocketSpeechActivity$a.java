package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import defpackage.cg5;
import defpackage.dg5;
import defpackage.rz2$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketSpeechActivity$a implements rz2$a {
    public final /* synthetic */ WebSocketSpeechActivity a;

    public WebSocketSpeechActivity$a(WebSocketSpeechActivity webSocketSpeechActivity) {
        this.a = webSocketSpeechActivity;
    }

    public static /* synthetic */ void a(WebSocketSpeechActivity$a webSocketSpeechActivity$a, String str) {
        webSocketSpeechActivity$a.f(str);
    }

    public static /* synthetic */ void d(WebSocketSpeechActivity$a webSocketSpeechActivity$a) {
        webSocketSpeechActivity$a.e();
    }

    @Override // defpackage.rz2$a
    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.runOnUiThread(new cg5(this, str));
    }

    @Override // defpackage.rz2$a
    public void c(String str) {
        if (str == null || str.trim().equals("")) {
            return;
        }
        this.a.runOnUiThread(new dg5(this));
        WebSocketSpeechActivity.T0(this.a, str);
    }

    public final /* synthetic */ void e() {
        WebSocketSpeechActivity.R0(this.a).setVisibility(8);
    }

    public final /* synthetic */ void f(String str) {
        if (WebSocketSpeechActivity.R0(this.a).getVisibility() != 0) {
            WebSocketSpeechActivity.R0(this.a).setVisibility(0);
        }
        WebSocketSpeechActivity.R0(this.a).setText(str);
    }
}
