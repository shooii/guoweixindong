package cn.jpush.android.l;

import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.local.JPushConstants;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a {
    public static int a() {
        return !TextUtils.isEmpty(JPushConstants.SDK_NAME) ? 2 : 0;
    }

    public static int b() {
        if (JConstants.SDK_VERSION_INT >= 220) {
            return 1;
        }
        return cn.jpush.android.m.a.a != JPushConstants.SDK_VERSION_CODE ? 2 : 0;
    }
}
