package cn.jpush.android.g;

import android.content.Intent;
import android.text.TextUtils;
import cn.jiguang.push.asus.PushMessageReceiver;
import defpackage.bn0;
import defpackage.y42;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b extends y42 {
    @Override // defpackage.z42
    public final void call(bn0 bn0Var) {
        try {
            cn.jpush.android.i.b.a("ClientAIDLCallBack", "[call] data:" + String.valueOf(bn0Var) + ",cmd:" + bn0Var.a);
            String str = bn0Var.a;
            long j = bn0Var.b.getLong("message_rid", -1L);
            String string = bn0Var.b.getString("message_content");
            String strB = cn.jpush.android.f.c.b(cn.jpush.android.f.c.a);
            if (!TextUtils.isEmpty(strB)) {
                ((PushMessageReceiver) Class.forName(strB).newInstance()).a(cn.jpush.android.f.c.a, j, str, string);
                return;
            }
            Intent intent = new Intent();
            bn0Var.b.putString("message_cmd", bn0Var.a);
            intent.putExtras(bn0Var.b);
            intent.setAction("com.ups.push.PUSH_RESPONSE");
            intent.setPackage(cn.jpush.android.f.c.c);
            cn.jpush.android.f.c.a.sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }
}
