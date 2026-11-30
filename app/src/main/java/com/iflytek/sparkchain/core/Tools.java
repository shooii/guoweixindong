package com.iflytek.sparkchain.core;

import defpackage.ch5;
import defpackage.dj5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Tools {
    private ArrayList<dj5> pluginList;

    public Tools(dj5[] dj5VarArr) {
        ArrayList<dj5> arrayList = new ArrayList<>();
        this.pluginList = arrayList;
        arrayList.addAll(Arrays.asList(dj5VarArr));
    }

    public Tools append(Tools tools) {
        this.pluginList.addAll(tools.getAllPlugin());
        return this;
    }

    public ArrayList<dj5> getAllPlugin() {
        return this.pluginList;
    }

    public dj5 getPlugin(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Iterator<dj5> it = this.pluginList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        ch5.a(it.next());
        throw null;
    }

    public String toString() {
        JSONArray jSONArray = new JSONArray();
        Iterator<dj5> it = this.pluginList.iterator();
        if (!it.hasNext()) {
            return jSONArray.toString();
        }
        ch5.a(it.next());
        new JSONObject();
        throw null;
    }

    public Tools append(dj5 dj5Var) {
        this.pluginList.add(dj5Var);
        return this;
    }

    public Tools append(dj5[] dj5VarArr) {
        this.pluginList.addAll(Arrays.asList(dj5VarArr));
        return this;
    }

    public Tools() {
        this.pluginList = new ArrayList<>();
    }
}
