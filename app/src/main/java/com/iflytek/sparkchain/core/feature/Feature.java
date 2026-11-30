package com.iflytek.sparkchain.core.feature;

import com.iflytek.sparkchain.core.AiHelper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Feature {
    private static final String TAG = "Feature";
    private FeatureCallbacks cbs;
    private int sessionId;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();

    public Feature() {
        this.sid = 0;
        this.sid = featureCreate();
    }

    public static /* synthetic */ void access$000(Feature feature, int i) {
        feature.featureDestroy(i);
    }

    private native int featureCreate();

    private native void featureDestroy(int i);

    private native int nFeatureDelete(int i, String str, int i2);

    private native int nFeatureRegister(int i, byte[] bArr, String str, String str2, int i2);

    private native int nFeatureUpdate(int i, byte[] bArr, String str, String str2, int i2);

    public int featureDelete(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return nFeatureDelete(this.sid, str, iIncrementAndGet);
    }

    public void featureErrorCallback(Feature$FeatureError feature$FeatureError, int i) {
        FeatureCallbacks featureCallbacks = this.cbs;
        if (featureCallbacks != null) {
            featureCallbacks.onError(feature$FeatureError, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public int featureRegister(byte[] bArr, String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return nFeatureRegister(this.sid, bArr, str, str2, iIncrementAndGet);
    }

    public void featureResultCallback(Feature$FeatureResult feature$FeatureResult, int i) {
        FeatureCallbacks featureCallbacks = this.cbs;
        if (featureCallbacks != null) {
            featureCallbacks.onResult(feature$FeatureResult, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public int featureUpdate(byte[] bArr, String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return nFeatureUpdate(this.sid, bArr, str, str2, iIncrementAndGet);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new Feature$1(this, this.sid), 1000L);
    }

    public void registerCallbacks(FeatureCallbacks featureCallbacks) {
        this.cbs = featureCallbacks;
    }
}
