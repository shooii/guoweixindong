package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ImMergerElem implements Serializable {
    private static final long serialVersionUID = 1;
    private List<String> abstractList;
    private List<ImChatModel> models;

    public List<String> getAbstractList() {
        return this.abstractList;
    }

    public List<ImChatModel> getModels() {
        return this.models;
    }

    public void setAbstractList(List<String> list) {
        this.abstractList = list;
    }

    public void setModels(List<ImChatModel> list) {
        this.models = list;
    }
}
