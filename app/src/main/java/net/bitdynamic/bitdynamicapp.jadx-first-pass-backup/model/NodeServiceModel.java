package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class NodeServiceModel implements Serializable {
    public static final String SERVICE_BIT_ARS = "150";
    public static final String SERVICE_DEEPSEEK = "120";
    public static final String SERVICE_GPT = "90";
    public static final String SERVICE_GPT_TRANS = "140";
    public static final String SERVICE_MS = "10";
    public static final String SERVICE_TENCENT = "70";
    public static final String SERVICE_XF1 = "20";
    public static final String SERVICE_XF2 = "30";
    public static final String SERVICE_XF_API = "80";
    private String nodeDesc;
    private String nodeEndpoint;
    private String nodeKey;
    private String nodeOther;
    private String nodeSecrest;
    private String serviceNode;

    public String getNodeDesc() {
        return this.nodeDesc;
    }

    public String getNodeEndpoint() {
        return this.nodeEndpoint;
    }

    public String getNodeKey() {
        return this.nodeKey;
    }

    public String getNodeOther() {
        return this.nodeOther;
    }

    public String getNodeSecrest() {
        return this.nodeSecrest;
    }

    public String getServiceNode() {
        return this.serviceNode;
    }

    public void setNodeDesc(String str) {
        this.nodeDesc = str;
    }

    public void setNodeEndpoint(String str) {
        this.nodeEndpoint = str;
    }

    public void setNodeKey(String str) {
        this.nodeKey = str;
    }

    public void setNodeOther(String str) {
        this.nodeOther = str;
    }

    public void setNodeSecrest(String str) {
        this.nodeSecrest = str;
    }

    public void setServiceNode(String str) {
        this.serviceNode = str;
    }

    public String toString() {
        return "NodeServiceModel{nodeDesc='" + this.nodeDesc + "', nodeEndpoint='" + this.nodeEndpoint + "', nodeKey='" + this.nodeKey + "', nodeSecrest='" + this.nodeSecrest + "', serviceNode='" + this.serviceNode + "', nodeOther='" + this.nodeOther + "'}";
    }
}
