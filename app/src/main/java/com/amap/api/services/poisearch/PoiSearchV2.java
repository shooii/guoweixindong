package com.amap.api.services.poisearch;

import android.content.Context;
import com.amap.api.col.s.bk;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.interfaces.IPoiSearchV2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PoiSearchV2 {
    public static final String CHINESE = "zh-CN";
    public static final String ENGLISH = "en";
    private IPoiSearchV2 a;

    public PoiSearchV2(Context context, PoiSearchV2$Query poiSearchV2$Query) throws AMapException {
        this.a = null;
        try {
            this.a = new bk(context, poiSearchV2$Query);
        } catch (Exception e) {
            e.printStackTrace();
            if (e instanceof AMapException) {
                throw ((AMapException) e);
            }
        }
    }

    public static /* synthetic */ boolean a(String str, String str2) {
        return b(str, str2);
    }

    private static boolean b(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public PoiSearchV2$SearchBound getBound() {
        IPoiSearchV2 iPoiSearchV2 = this.a;
        if (iPoiSearchV2 != null) {
            return iPoiSearchV2.getBound();
        }
        return null;
    }

    public PoiSearchV2$Query getQuery() {
        IPoiSearchV2 iPoiSearchV2 = this.a;
        if (iPoiSearchV2 != null) {
            return iPoiSearchV2.getQuery();
        }
        return null;
    }

    public PoiResultV2 searchPOI() throws AMapException {
        IPoiSearchV2 iPoiSearchV2 = this.a;
        if (iPoiSearchV2 != null) {
            return iPoiSearchV2.searchPOI();
        }
        return null;
    }

    public void searchPOIAsyn() {
        IPoiSearchV2 iPoiSearchV2 = this.a;
        if (iPoiSearchV2 != null) {
            iPoiSearchV2.searchPOIAsyn();
        }
    }

    public PoiItemV2 searchPOIId(String str) throws AMapException {
        IPoiSearchV2 iPoiSearchV2 = this.a;
        if (iPoiSearchV2 != null) {
            return iPoiSearchV2.searchPOIId(str);
        }
        return null;
    }

    public void searchPOIIdAsyn(String str) {
        IPoiSearchV2 iPoiSearchV2 = this.a;
        if (iPoiSearchV2 != null) {
            iPoiSearchV2.searchPOIIdAsyn(str);
        }
    }

    public void setBound(PoiSearchV2$SearchBound poiSearchV2$SearchBound) {
        IPoiSearchV2 iPoiSearchV2 = this.a;
        if (iPoiSearchV2 != null) {
            iPoiSearchV2.setBound(poiSearchV2$SearchBound);
        }
    }

    public void setOnPoiSearchListener(PoiSearchV2$OnPoiSearchListener poiSearchV2$OnPoiSearchListener) {
        IPoiSearchV2 iPoiSearchV2 = this.a;
        if (iPoiSearchV2 != null) {
            iPoiSearchV2.setOnPoiSearchListener(poiSearchV2$OnPoiSearchListener);
        }
    }

    public void setQuery(PoiSearchV2$Query poiSearchV2$Query) {
        IPoiSearchV2 iPoiSearchV2 = this.a;
        if (iPoiSearchV2 != null) {
            iPoiSearchV2.setQuery(poiSearchV2$Query);
        }
    }
}
