package com.amap.api.services.route;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RouteSearchV2$NewEnergy {
    private String a;
    private RouteSearchV2$CustomCostMode b;
    private float c = -1.0f;
    private float d = -1.0f;
    private float e = 1.5f;
    private float f = 100.0f;
    private float g = BitmapDescriptorFactory.HUE_RED;

    public String buildParam() {
        StringBuilder sb = new StringBuilder();
        if (this.a != null) {
            sb.append("&key=");
            sb.append(this.a);
        }
        if (this.b != null) {
            sb.append("&custom_cost_mode=");
            sb.append(this.b.toJson());
        }
        if (this.c > BitmapDescriptorFactory.HUE_RED) {
            sb.append("&max_vehicle_charge=");
            sb.append(this.c);
        }
        if (this.d > BitmapDescriptorFactory.HUE_RED) {
            sb.append("&vehicle_charge=");
            sb.append(this.d);
        }
        sb.append("&load=");
        sb.append(this.e);
        sb.append("&leaving_percent=");
        sb.append(this.f);
        sb.append("&arriving_percent=");
        sb.append(this.g);
        return sb.toString();
    }

    public float getArrivingPercent() {
        return this.g;
    }

    public RouteSearchV2$CustomCostMode getCustomCostMode() {
        return this.b;
    }

    public String getKey() {
        return this.a;
    }

    public float getLeavingPercent() {
        return this.f;
    }

    public float getLoad() {
        return this.e;
    }

    public float getMaxVehicleCharge() {
        return this.c;
    }

    public float getVehicleCharge() {
        return this.d;
    }

    public void setArrivingPercent(float f) {
        this.g = f;
    }

    public void setCustomCostMode(RouteSearchV2$CustomCostMode routeSearchV2$CustomCostMode) {
        this.b = routeSearchV2$CustomCostMode;
    }

    public void setKey(String str) {
        this.a = str;
    }

    public void setLeavingPercent(float f) {
        this.f = f;
    }

    public void setLoad(float f) {
        this.e = f;
    }

    public void setMaxVehicleCharge(float f) {
        this.c = f;
    }

    public void setVehicleCharge(float f) {
        this.d = f;
    }
}
