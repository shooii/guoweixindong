package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.poisearch.PoiSearchV2$ShowFields;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
abstract class y<T, V> extends b<T, V> {
    public y(Context context, T t) {
        super(context, t);
    }

    public static String a(PoiSearchV2$ShowFields poiSearchV2$ShowFields) {
        if (poiSearchV2$ShowFields != null && poiSearchV2$ShowFields.getValue() != 0) {
            StringBuilder sb = new StringBuilder();
            if ((poiSearchV2$ShowFields.getValue() & 1) != 0) {
                sb.append("children,");
            }
            if ((poiSearchV2$ShowFields.getValue() & 2) != 0) {
                sb.append("business,");
            }
            if ((poiSearchV2$ShowFields.getValue() & 4) != 0) {
                sb.append("indoor,");
            }
            if ((poiSearchV2$ShowFields.getValue() & 8) != 0) {
                sb.append("navi,");
            }
            if ((poiSearchV2$ShowFields.getValue() & 16) != 0) {
                sb.append("photos,");
            }
            if (sb.length() > 0) {
                sb.replace(sb.length() - 1, sb.length(), "");
                return sb.toString();
            }
        }
        return null;
    }

    public static boolean c(String str) {
        return str == null || str.equals("") || str.equals("[]");
    }
}
