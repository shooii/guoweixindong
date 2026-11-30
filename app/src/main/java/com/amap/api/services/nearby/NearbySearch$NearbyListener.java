package com.amap.api.services.nearby;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface NearbySearch$NearbyListener {
    void onNearbyInfoSearched(NearbySearchResult nearbySearchResult, int i);

    void onNearbyInfoUploaded(int i);

    void onUserInfoCleared(int i);
}
