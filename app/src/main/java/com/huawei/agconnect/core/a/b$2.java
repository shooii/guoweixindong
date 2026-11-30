package com.huawei.agconnect.core.a;

import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.AGConnectOptions;
import com.huawei.agconnect.JsonProcessingFactory$JsonProcessor;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$2 implements JsonProcessingFactory$JsonProcessor {
    @Override // com.huawei.agconnect.JsonProcessingFactory$JsonProcessor
    public String processOption(AGConnectOptions aGConnectOptions) {
        String str;
        if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.CHINA)) {
            str = "/agcgw_all/CN_back";
        } else if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.RUSSIA)) {
            str = "/agcgw_all/RU_back";
        } else if (aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.GERMANY)) {
            str = "/agcgw_all/DE_back";
        } else {
            if (!aGConnectOptions.getRoutePolicy().equals(AGCRoutePolicy.SINGAPORE)) {
                return null;
            }
            str = "/agcgw_all/SG_back";
        }
        return aGConnectOptions.getString(str);
    }
}
