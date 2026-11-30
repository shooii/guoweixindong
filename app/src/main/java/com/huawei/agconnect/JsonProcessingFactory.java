package com.huawei.agconnect;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class JsonProcessingFactory {
    private static final Map<String, JsonProcessingFactory$JsonProcessor> PROCESSOR_MAP = new HashMap();

    public static Map<String, JsonProcessingFactory$JsonProcessor> getProcessors() {
        return PROCESSOR_MAP;
    }

    public static void registerProcessor(String str, JsonProcessingFactory$JsonProcessor jsonProcessingFactory$JsonProcessor) {
        PROCESSOR_MAP.put(str, jsonProcessingFactory$JsonProcessor);
    }
}
