package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.webkit.ConsoleMessage;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import defpackage.qw;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallInitActivity$d extends WebChromeClient {
    public final /* synthetic */ CallInitActivity a;

    public CallInitActivity$d(CallInitActivity callInitActivity) {
        this.a = callInitActivity;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        consoleMessage.message();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        permissionRequest.grant(permissionRequest.getResources());
    }

    public /* synthetic */ CallInitActivity$d(CallInitActivity callInitActivity, qw qwVar) {
        this(callInitActivity);
    }
}
