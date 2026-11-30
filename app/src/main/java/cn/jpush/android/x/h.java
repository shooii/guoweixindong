package cn.jpush.android.x;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h {
    public static boolean a(ArrayList<String> arrayList, Context context, String str, String str2, boolean z) throws Throwable {
        String str3;
        boolean z2;
        String strB;
        Logger.v("RichHelper", "action:loadHtmlImageResources - urlPrefix:" + str);
        if (!cn.jpush.android.ad.b.c(str) || context == null || arrayList.size() <= 0 || TextUtils.isEmpty(str2)) {
            return true;
        }
        int size = arrayList.size();
        boolean z3 = false;
        int i = 0;
        boolean z4 = true;
        while (i < size) {
            int i2 = i + 1;
            String strA = arrayList.get(i);
            if (strA == null || strA.startsWith(JPushConstants.HTTP_PRE) || strA.startsWith(JPushConstants.HTTPS_PRE)) {
                str3 = strA;
            } else {
                str3 = str + strA;
            }
            if (cn.jpush.android.ad.b.a(str3, z3)) {
                byte[] bArrB = cn.jpush.android.w.b.b(context, str3, "notify_h_img", 5, 5000L);
                if (bArrB != null) {
                    try {
                        String strSubstring = "";
                        if (strA.startsWith(JPushConstants.HTTP_PRE) || strA.startsWith(JPushConstants.HTTPS_PRE)) {
                            z2 = false;
                            strSubstring = strA.substring(0, strA.lastIndexOf("/") + 1);
                            strA = cn.jpush.android.ad.d.a(strA, false);
                        } else {
                            z2 = false;
                        }
                        if (z) {
                            strB = cn.jpush.android.ad.d.c(context, str2);
                        } else {
                            try {
                                strB = cn.jpush.android.ad.d.b(context, str2);
                            } catch (Exception e) {
                                e = e;
                                Logger.ww("RichHelper", "Write storage error,  create img file fail.", e);
                                z4 = z2;
                            }
                        }
                        if (!TextUtils.isEmpty(strSubstring)) {
                            strB = strSubstring.replaceAll(str, strB);
                        }
                        String str4 = strB + strA;
                        cn.jpush.android.ad.d.a(str4, bArrB);
                        Logger.v("RichHelper", "Succeed to load image - " + str4);
                    } catch (Exception e2) {
                        e = e2;
                        z2 = false;
                    }
                    z3 = z2;
                    i = i2;
                } else {
                    z2 = false;
                    cn.jpush.android.helper.d.a(str2, 1020L, (String) null, context);
                }
            } else {
                z2 = z3;
            }
            z4 = z2;
            z3 = z2;
            i = i2;
        }
        return z4;
    }
}
