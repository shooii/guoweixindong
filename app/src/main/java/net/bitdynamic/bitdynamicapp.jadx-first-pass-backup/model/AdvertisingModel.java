package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AdvertisingModel implements Serializable {
    public static final String INNER_LINK_WARRANTY = "20";
    public static final String LINK_TYPE_INNER = "20";
    public static final String LINK_TYPE_LINK = "10";
    private Date advertisingBeginDate;
    private Date advertisingEndDate;
    private String advertisingId;
    private String advertisingImage;
    private String advertisingLink;
    private String linkType;

    public Date getAdvertisingBeginDate() {
        return this.advertisingBeginDate;
    }

    public Date getAdvertisingEndDate() {
        return this.advertisingEndDate;
    }

    public String getAdvertisingId() {
        return this.advertisingId;
    }

    public String getAdvertisingImage() {
        return this.advertisingImage;
    }

    public String getAdvertisingLink() {
        return this.advertisingLink;
    }

    public String getLinkType() {
        return this.linkType;
    }

    public void setAdvertisingBeginDate(Date date) {
        this.advertisingBeginDate = date;
    }

    public void setAdvertisingEndDate(Date date) {
        this.advertisingEndDate = date;
    }

    public void setAdvertisingId(String str) {
        this.advertisingId = str;
    }

    public void setAdvertisingImage(String str) {
        this.advertisingImage = str;
    }

    public void setAdvertisingLink(String str) {
        this.advertisingLink = str;
    }

    public void setLinkType(String str) {
        this.linkType = str;
    }

    public String toString() {
        return "AdvertisingModel{advertisingId='" + this.advertisingId + "', advertisingBeginDate=" + this.advertisingBeginDate + ", advertisingEndDate=" + this.advertisingEndDate + ", advertisingImage='" + this.advertisingImage + "', advertisingLink='" + this.advertisingLink + "', linkType='" + this.linkType + "'}";
    }
}
