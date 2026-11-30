package com.amap.api.services.poisearch;

import com.amap.api.services.core.PoiItem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface PoiSearch$OnPoiSearchListener {
    void onPoiItemSearched(PoiItem poiItem, int i);

    void onPoiSearched(PoiResult poiResult, int i);
}
