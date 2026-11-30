package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MessageHeaderModel implements MessageItem {
    private String localDate;

    public MessageHeaderModel(String str) {
        this.localDate = str;
    }

    public String getLocalDate() {
        return this.localDate;
    }

    public String toString() {
        return "MessageHeaderModel{localDate='" + this.localDate + "'}";
    }
}
