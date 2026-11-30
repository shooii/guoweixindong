package com.iflytek.sparkchain.core.imageTrans;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ImageTrans$ImageTransResult {
    private ImageTrans$BlockText[] blockText;
    private byte[] itsImage;
    private String itsOutput;
    private String sid;
    private int status;

    public ImageTrans$BlockText[] getBlockText() {
        return this.blockText;
    }

    public byte[] getItsImage() {
        return this.itsImage;
    }

    public String getItsOutput() {
        return this.itsOutput;
    }

    public String getSid() {
        return this.sid;
    }

    public int getStatus() {
        return this.status;
    }

    public void setBlockText(ImageTrans$BlockText[] imageTrans$BlockTextArr) {
        this.blockText = imageTrans$BlockTextArr;
    }

    public void setItsImage(byte[] bArr) {
        this.itsImage = bArr;
    }

    public void setItsOutput(String str) {
        this.itsOutput = str;
    }

    public void setSid(String str) {
        this.sid = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }
}
