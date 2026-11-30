package com.amap.api.services.route;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RouteSearchV2$CustomCostMode {
    private List<RouteSearchV2$SpeedCost> a;
    private RouteSearchV2$CurveCost b;
    private RouteSearchV2$SlopeCost c;
    private float d;
    private RouteSearchV2$TransCost e;
    private float f;
    private RouteSearchV2$PowerTrainLoss g;

    public float getAuxCost() {
        return this.d;
    }

    public RouteSearchV2$CurveCost getCurveCost() {
        return this.b;
    }

    public float getFerryCost() {
        return this.f;
    }

    public RouteSearchV2$PowerTrainLoss getPowerTrainLosses() {
        return this.g;
    }

    public RouteSearchV2$SlopeCost getSlopeCost() {
        return this.c;
    }

    public List<RouteSearchV2$SpeedCost> getSpeedCosts() {
        return this.a;
    }

    public RouteSearchV2$TransCost getTransCost() {
        return this.e;
    }

    public void setAuxCost(float f) {
        this.d = f;
    }

    public void setCurveCost(RouteSearchV2$CurveCost routeSearchV2$CurveCost) {
        this.b = routeSearchV2$CurveCost;
    }

    public void setFerryCost(float f) {
        this.f = f;
    }

    public void setPowerTrainLosses(RouteSearchV2$PowerTrainLoss routeSearchV2$PowerTrainLoss) {
        this.g = routeSearchV2$PowerTrainLoss;
    }

    public void setSlopeCost(RouteSearchV2$SlopeCost routeSearchV2$SlopeCost) {
        this.c = routeSearchV2$SlopeCost;
    }

    public void setSpeedCosts(List<RouteSearchV2$SpeedCost> list) {
        this.a = list;
    }

    public void setTransCost(RouteSearchV2$TransCost routeSearchV2$TransCost) {
        this.e = routeSearchV2$TransCost;
    }

    public String toJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            List<RouteSearchV2$SpeedCost> list = this.a;
            if (list != null) {
                for (RouteSearchV2$SpeedCost routeSearchV2$SpeedCost : list) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("speed", routeSearchV2$SpeedCost.getSpeed());
                    jSONObject2.put("value", routeSearchV2$SpeedCost.getValue());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("speed_cost", jSONArray);
            }
            if (this.b != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("access", this.b.getAccess());
                jSONObject3.put("value", this.b.getValue());
                jSONObject.put("curve_cost", jSONObject3);
            }
            if (this.c != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("up", this.c.getUp());
                jSONObject4.put("down", this.c.getDown());
                jSONObject.put("slope_cost", jSONObject4);
            }
            jSONObject.put("aux_cost", this.d);
            if (this.e != null) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("access", this.e.getAccess());
                jSONObject5.put("decess", this.e.getDecess());
                jSONObject.put("trans_cost", jSONObject5);
            }
            jSONObject.put("ferry_cost", this.f);
            if (this.g != null) {
                JSONArray jSONArray2 = new JSONArray();
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("powerdemand", this.g.getPowerDemand());
                jSONObject6.put("value", this.g.getPowerDemandValue());
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("speed", this.g.getSpeed());
                jSONObject7.put("value", this.g.getSpeedValue());
                jSONArray2.put(jSONObject6);
                jSONArray2.put(jSONObject7);
                jSONObject.put("powertrain_loss", jSONArray2);
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
