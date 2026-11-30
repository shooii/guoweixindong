package com.amap.api.maps2d;

import com.amap.api.interfaces.MapCameraMessage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class CameraUpdate {
    private MapCameraMessage a;

    public CameraUpdate(MapCameraMessage mapCameraMessage) {
        this.a = mapCameraMessage;
    }

    public MapCameraMessage getCameraUpdateFactoryDelegate() {
        return this.a;
    }
}
