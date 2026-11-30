package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.EnumMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class no0 {
    public static final String a = "no0";
    public static final Pattern b = Pattern.compile(",");

    public static Map a(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.isEmpty()) {
            return null;
        }
        EnumMap enumMap = new EnumMap(oo0.class);
        for (oo0 oo0Var : oo0.values()) {
            if (oo0Var != oo0.CHARACTER_SET && oo0Var != oo0.NEED_RESULT_POINT_CALLBACK && oo0Var != oo0.POSSIBLE_FORMATS) {
                String strName = oo0Var.name();
                if (extras.containsKey(strName)) {
                    if (oo0Var.getValueType().equals(Void.class)) {
                        enumMap.put(oo0Var, Boolean.TRUE);
                    } else {
                        Object obj = extras.get(strName);
                        if (oo0Var.getValueType().isInstance(obj)) {
                            enumMap.put(oo0Var, obj);
                        } else {
                            Log.w(a, "Ignoring hint " + oo0Var + " because it is not assignable from " + obj);
                        }
                    }
                }
            }
        }
        enumMap.toString();
        return enumMap;
    }
}
