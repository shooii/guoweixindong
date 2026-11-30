package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ImQuoteElem implements Serializable {
    private static final long serialVersionUID = 1;
    private ImChatModel quoteModel;
    private String text;

    public ImChatModel getQuoteModel() {
        return this.quoteModel;
    }

    public String getText() {
        return this.text;
    }

    public void setQuoteModel(ImChatModel imChatModel) {
        this.quoteModel = imChatModel;
    }

    public void setText(String str) {
        this.text = str;
    }
}
