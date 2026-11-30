package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.webkit.JavascriptInterface;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import defpackage.pw;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import io.netty.handler.codec.rtsp.RtspHeaders.Values;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallInitActivity$f {
    public Context a;
    public boolean b = false;
    public final /* synthetic */ CallInitActivity c;

    public CallInitActivity$f(CallInitActivity callInitActivity, Context context) {
        this.c = callInitActivity;
        this.a = context;
    }

    public static /* synthetic */ void a(CallInitActivity$f callInitActivity.f) {
        callInitActivity.f.b();
    }

    public final /* synthetic */ void b() {
        CallInitActivity.m1(this.c, true);
    }

    @JavascriptInterface
    public void notifyStateChange(int i) {
        if (i == 1) {
            CallInitActivity callInitActivity = this.c;
            CallInitActivity.i1(callInitActivity, CallInitActivity.e1(callInitActivity).m());
            CallInitActivity.n1(this.c);
        } else if (i != 2 && i == 3) {
            this.c.runOnUiThread(new pw(this));
            CallInitActivity.o1(this.c);
        }
    }

    @JavascriptInterface
    public void setUserInteracted() {
        this.b = true;
    }

    @JavascriptInterface
    public void shareToInterface(String str) {
        JSONObject object = JSON.parseObject(str);
        if (object.containsKey(RtspHeaders.Values.URL)) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
            intent.putExtra("android.intent.extra.TITLE", object.getString("title"));
            intent.putExtra("android.intent.extra.SUBJECT", object.getString("description"));
            intent.putExtra("android.intent.extra.TEXT", object.getString(RtspHeaders.Values.URL));
            this.c.startActivity(Intent.createChooser(intent, "分享到"));
        }
    }

    @JavascriptInterface
    public void notifyPageChange(String str) {
    }
}
