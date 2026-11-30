package com.amap.api.services.interfaces;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch$OnPoiSearchListener;
import com.amap.api.services.poisearch.PoiSearch$Query;
import com.amap.api.services.poisearch.PoiSearch$SearchBound;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface IPoiSearch {
    PoiSearch$SearchBound getBound();

    String getLanguage();

    PoiSearch$Query getQuery();

    PoiResult searchPOI() throws AMapException;

    void searchPOIAsyn();

    PoiItem searchPOIId(String str) throws AMapException;

    void searchPOIIdAsyn(String str);

    void setBound(PoiSearch$SearchBound poiSearch$SearchBound);

    void setLanguage(String str);

    void setOnPoiSearchListener(PoiSearch$OnPoiSearchListener poiSearch$OnPoiSearchListener);

    void setQuery(PoiSearch$Query poiSearch$Query);
}
