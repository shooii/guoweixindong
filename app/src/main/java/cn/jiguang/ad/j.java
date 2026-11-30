package cn.jiguang.ad;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JDispatchAction;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j {
    private Map<Long, String> a;

    private j() {
        this.a = new HashMap();
    }

    public void a(Context context, long j) {
        String str;
        Map<Long, String> map;
        String strRemove = this.a.remove(Long.valueOf(j));
        if (!TextUtils.isEmpty(strRemove)) {
            cn.jiguang.w.f.c("UserCtrlHelper", "userCtrlSuccess rid:" + j + ",sdkType:" + strRemove);
            String strB = b.a().b(strRemove, "");
            if (TextUtils.isEmpty(strB)) {
                str = "userCtrlSuccess but not found sdkversion by sdkType:" + strRemove;
            } else {
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.a(strRemove).a(strB)});
            }
            map = this.a;
            if (map == null && map.isEmpty() && !cn.jiguang.v.c.a().a(context)) {
                g.a().a(context, "tcp_a21", (Bundle) null);
                return;
            }
            return;
        }
        str = "userCtrlSuccess but not found rid:" + j;
        cn.jiguang.w.f.c("UserCtrlHelper", str);
        map = this.a;
        if (map == null) {
        }
    }

    public boolean b(Context context) {
        if (context == null) {
            cn.jiguang.w.f.j("UserCtrlHelper", "get isNeedUserCtrl failed,context is null");
            return false;
        }
        HashMap<String, JDispatchAction> map = b.a;
        if (map != null && !map.isEmpty()) {
            for (Map$Entry<String, JDispatchAction> map$Entry : map.entrySet()) {
                JDispatchAction value = map$Entry.getValue();
                if (value != null && !TextUtils.isEmpty(a(context, map$Entry.getKey(), value.getSdkVersion(map$Entry.getKey())))) {
                    return true;
                }
            }
        }
        return false;
    }

    public /* synthetic */ j(j$1 j_1) {
        this();
    }

    public void b(Context context, long j) {
        cn.jiguang.w.f.c("UserCtrlHelper", "onUserCtrlTimeout rid:" + j);
        this.a.remove(Long.valueOf(j));
    }

    private String a(Context context, String str, String str2) {
        String str3 = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.a(str));
        if (!TextUtils.isEmpty(str2) && !str2.equals(str3)) {
            return str2;
        }
        StringBuilder sb = new StringBuilder("need not ");
        sb.append(str);
        sb.append(" userctrl,newest version:");
        if (TextUtils.isEmpty(str2)) {
            str2 = "null";
        }
        sb.append(str2);
        cn.jiguang.w.f.a("UserCtrlHelper", sb.toString());
        return "";
    }

    public void a(Context context) {
        if (context == null) {
            cn.jiguang.w.f.i("UserCtrlHelper", "handleUserCtrl failed,context is null");
            return;
        }
        HashMap<String, JDispatchAction> map = b.a;
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map$Entry<String, JDispatchAction> map$Entry : map.entrySet()) {
            JDispatchAction value = map$Entry.getValue();
            if (value != null) {
                String strA = a(context, map$Entry.getKey(), value.getSdkVersion(map$Entry.getKey()));
                if (!TextUtils.isEmpty(strA)) {
                    a(context, value.getUserCtrlProperty(map$Entry.getKey()), strA, map$Entry.getKey());
                }
            }
        }
    }

    public static j a() {
        return j$a.a();
    }

    public void a(Context context, long j, int i) {
        String str;
        String strRemove = this.a.remove(Long.valueOf(j));
        if (TextUtils.isEmpty(strRemove)) {
            str = "onUserCtrlFailed but not found rid:" + j;
        } else {
            cn.jiguang.w.f.c("UserCtrlHelper", "onUserCtrlFailed rid:" + j + ",sdkType:" + strRemove + ",errorCode:" + i);
            if (!TextUtils.isEmpty(b.a().b(strRemove, ""))) {
                return;
            }
            str = "onUserCtrlFailed but not found sdkversion by sdkType:" + strRemove;
        }
        cn.jiguang.w.f.c("UserCtrlHelper", str);
    }

    private void a(Context context, short s, String str, String str2) {
        cn.jiguang.w.f.c("UserCtrlHelper", "sendUserCtrlInfo sdkType:" + str2 + ",property:" + ((int) s) + ",verInfo:" + str);
        long jB = i.b();
        i.a().a(context, jB, 26, 0, cn.jiguang.af.b.a(s, (short) 1, str), str2, 10000L);
        this.a.put(Long.valueOf(jB), str2);
    }
}
