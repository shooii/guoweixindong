package cn.jiguang.commons.p008j;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.commons.v.a;
import cn.jiguang.commons.v.c;
import java.util.LinkedHashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class m {
    private static LinkedHashSet<c> bs = new LinkedHashSet<>();
    static a c = new c();

    public static void a(c cVar) {
        bs.add(cVar);
    }

    public static void b(Bundle bundle) {
        for (c cVar : bs) {
            if (cVar != null) {
                cVar.c(bundle);
            }
        }
    }

    public static void e(JSONObject jSONObject) {
        try {
            for (c cVar : bs) {
                if (cVar != null) {
                    cVar.r(jSONObject);
                }
            }
        } catch (Exception unused) {
        }
    }

    public static Object e(Context context, int i, String str, Bundle bundle, Object... objArr) {
        return c.a(context, i, str, bundle, objArr);
    }

    public static Object e(int i, String str, Bundle bundle, Object... objArr) {
        return c.a(null, i, str, bundle, objArr);
    }
}
