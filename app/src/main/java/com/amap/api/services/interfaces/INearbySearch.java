package com.amap.api.services.interfaces;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.nearby.NearbySearch$NearbyListener;
import com.amap.api.services.nearby.NearbySearch$NearbyQuery;
import com.amap.api.services.nearby.NearbySearchResult;
import com.amap.api.services.nearby.UploadInfo;
import com.amap.api.services.nearby.UploadInfoCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface INearbySearch {
    void addNearbyListener(NearbySearch$NearbyListener nearbySearch$NearbyListener);

    void clearUserInfoAsyn();

    void destroy();

    void removeNearbyListener(NearbySearch$NearbyListener nearbySearch$NearbyListener);

    NearbySearchResult searchNearbyInfo(NearbySearch$NearbyQuery nearbySearch$NearbyQuery) throws AMapException;

    void searchNearbyInfoAsyn(NearbySearch$NearbyQuery nearbySearch$NearbyQuery);

    void setUserID(String str);

    void startUploadNearbyInfoAuto(UploadInfoCallback uploadInfoCallback, int i);

    void stopUploadNearbyInfoAuto();

    void uploadNearbyInfoAsyn(UploadInfo uploadInfo);
}
