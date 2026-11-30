package com.amap.api.services.interfaces;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.poisearch.PoiResultV2;
import com.amap.api.services.poisearch.PoiSearchV2$OnPoiSearchListener;
import com.amap.api.services.poisearch.PoiSearchV2$Query;
import com.amap.api.services.poisearch.PoiSearchV2$SearchBound;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface IPoiSearchV2 {
    PoiSearchV2$SearchBound getBound();

    String getLanguage();

    PoiSearchV2$Query getQuery();

    PoiResultV2 searchPOI() throws AMapException;

    void searchPOIAsyn();

    PoiItemV2 searchPOIId(String str) throws AMapException;

    void searchPOIIdAsyn(String str);

    void setBound(PoiSearchV2$SearchBound poiSearchV2$SearchBound);

    void setLanguage(String str);

    void setOnPoiSearchListener(PoiSearchV2$OnPoiSearchListener poiSearchV2$OnPoiSearchListener);

    void setQuery(PoiSearchV2$Query poiSearchV2$Query);
}
