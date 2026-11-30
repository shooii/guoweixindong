package com.umeng.commonsdk.utils;

import java.util.Comparator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class JSONArraySortUtil implements Comparator<JSONObject> {
    private String mCompareKey;

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            return (int) (jSONObject.getLong(this.mCompareKey) - jSONObject2.getLong(this.mCompareKey));
        } catch (JSONException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void setCompareKey(String str) {
        this.mCompareKey = str;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(JSONObject jSONObject, JSONObject jSONObject2) {
        return compare2(jSONObject, jSONObject2);
    }
}
