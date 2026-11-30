package com.iflytek.sparkchain.core.imageTrans;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ImageTrans {
    private static final String TAG = "ImageTrans";
    private ImageTransCallbacks cbs;
    private HashMap<Integer, Object> contextMap;
    private String mFromLanguage;
    private String mOcrLanguage;
    private int mReturnType;
    private String mToLanguage;
    protected int sid;
    private AtomicInteger usrTagId;

    public ImageTrans() {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        this.mOcrLanguage = "ch_en";
        this.mFromLanguage = "cn";
        this.mToLanguage = "en";
        this.mReturnType = 0;
        this.sid = create("", "", "");
    }

    private native int imageTransArun(int i, byte[] bArr, String str, int i2);

    private native int imageTransCreate(String str, String str2, String str3);

    private native void imageTransDestroy(int i);

    private native void setImageTransFromLanguage(int i, String str);

    private native void setImageTransOcrLanguage(int i, String str);

    private native void setImageTransReturnType(int i, int i2);

    private native void setImageTransToLanguage(int i, String str);

    public int arun(byte[] bArr, String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return imageTransArun(this.sid, bArr, str, iIncrementAndGet);
    }

    public int create(String str, String str2, String str3) {
        return imageTransCreate(str, str2, str3);
    }

    public void finalize() throws Throwable {
        super.finalize();
        imageTransDestroy(this.sid);
    }

    public void fromLanguage(String str) {
        this.mFromLanguage = str;
        setImageTransFromLanguage(this.sid, str);
    }

    public void imageTransErrorCallback(ImageTrans$ImageTransError imageTrans$ImageTransError, int i) {
        ImageTransCallbacks imageTransCallbacks = this.cbs;
        if (imageTransCallbacks != null) {
            imageTransCallbacks.onError(imageTrans$ImageTransError, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void imageTransResultCallback(ImageTrans$ImageTransResult imageTrans$ImageTransResult, int i) {
        ImageTransCallbacks imageTransCallbacks = this.cbs;
        if (imageTransCallbacks != null) {
            imageTransCallbacks.onResult(imageTrans$ImageTransResult, this.contextMap.get(Integer.valueOf(i)));
        }
        if (imageTrans$ImageTransResult.getStatus() == 3) {
            this.contextMap.remove(Integer.valueOf(i));
        }
    }

    public void ocrLanguage(String str) {
        this.mOcrLanguage = str;
        setImageTransOcrLanguage(this.sid, str);
    }

    public void registerCallbacks(ImageTransCallbacks imageTransCallbacks) {
        this.cbs = imageTransCallbacks;
    }

    public void returnType(int i) {
        this.mReturnType = i;
        setImageTransReturnType(this.sid, i);
    }

    public void toLanguage(String str) {
        this.mToLanguage = str;
        setImageTransToLanguage(this.sid, str);
    }

    public ImageTrans(String str, String str2, String str3) {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        this.mReturnType = 0;
        this.mOcrLanguage = str;
        this.mFromLanguage = str2;
        this.mToLanguage = str3;
        this.sid = create(str, str2, str3);
    }
}
