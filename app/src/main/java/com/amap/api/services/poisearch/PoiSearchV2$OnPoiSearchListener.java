package com.amap.api.services.poisearch;

import com.amap.api.services.core.PoiItemV2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface PoiSearchV2$OnPoiSearchListener {
    void onPoiItemSearched(PoiItemV2 poiItemV2, int i);

    void onPoiSearched(PoiResultV2 poiResultV2, int i);
}
