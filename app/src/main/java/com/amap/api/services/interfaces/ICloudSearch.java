package com.amap.api.services.interfaces;

import com.amap.api.services.cloud.CloudSearch$OnCloudSearchListener;
import com.amap.api.services.cloud.CloudSearch$Query;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface ICloudSearch {
    void searchCloudAsyn(CloudSearch$Query cloudSearch$Query);

    void searchCloudDetailAsyn(String str, String str2);

    void setOnCloudSearchListener(CloudSearch$OnCloudSearchListener cloudSearch$OnCloudSearchListener);
}
