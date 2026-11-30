package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class NodeInfoModel implements Serializable {
    private NodeServiceModel asrService;
    private String configName;
    private int idx;
    private NodeServiceModel translateService;
    private NodeServiceModel ttsService;

    public NodeServiceModel getAsrService() {
        return this.asrService;
    }

    public String getConfigName() {
        return this.configName;
    }

    public int getIdx() {
        return this.idx;
    }

    public NodeServiceModel getTranslateService() {
        return this.translateService;
    }

    public NodeServiceModel getTtsService() {
        return this.ttsService;
    }

    public void setAsrService(NodeServiceModel nodeServiceModel) {
        this.asrService = nodeServiceModel;
    }

    public void setConfigName(String str) {
        this.configName = str;
    }

    public void setIdx(int i) {
        this.idx = i;
    }

    public void setTranslateService(NodeServiceModel nodeServiceModel) {
        this.translateService = nodeServiceModel;
    }

    public void setTtsService(NodeServiceModel nodeServiceModel) {
        this.ttsService = nodeServiceModel;
    }

    public String toString() {
        return "NodeInfoModel{configName='" + this.configName + "', asrService=" + this.asrService + ", ttsService=" + this.ttsService + ", translateService=" + this.translateService + ", idx=" + this.idx + '}';
    }
}
