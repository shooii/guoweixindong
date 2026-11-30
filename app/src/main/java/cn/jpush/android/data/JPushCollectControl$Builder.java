package cn.jpush.android.data;

import com.amap.api.services.core.AMapException;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JPushCollectControl$Builder {
    private Set<Integer> mEnableDatas = new HashSet();
    private Set<Integer> mDisableDatas = new HashSet();

    public static /* synthetic */ Set access$000(JPushCollectControl$Builder jPushCollectControl$Builder) {
        return jPushCollectControl$Builder.mDisableDatas;
    }

    public static /* synthetic */ Set access$100(JPushCollectControl$Builder jPushCollectControl$Builder) {
        return jPushCollectControl$Builder.mEnableDatas;
    }

    private void disable(int i) {
        this.mEnableDatas.remove(Integer.valueOf(i));
        this.mDisableDatas.add(Integer.valueOf(i));
    }

    private void enable(int i) {
        this.mDisableDatas.remove(Integer.valueOf(i));
        this.mEnableDatas.add(Integer.valueOf(i));
    }

    private void set(boolean z, int i) {
        if (z) {
            enable(i);
        } else {
            disable(i);
        }
    }

    public JPushCollectControl$Builder bssid(boolean z) {
        set(z, AMapException.CODE_AMAP_INVALID_USER_DOMAIN);
        if (!z) {
            wifi(false);
        }
        return this;
    }

    public JPushCollectControl build() {
        return new JPushCollectControl(this);
    }

    public JPushCollectControl$Builder cell(boolean z) {
        set(z, AMapException.CODE_AMAP_INVALID_USER_SCODE);
        return this;
    }

    public JPushCollectControl$Builder imei(boolean z) {
        set(z, 1003);
        return this;
    }

    public JPushCollectControl$Builder imsi(boolean z) {
        set(z, 1010);
        return this;
    }

    public JPushCollectControl$Builder mac(boolean z) {
        set(z, AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT);
        return this;
    }

    public JPushCollectControl$Builder ssid(boolean z) {
        set(z, AMapException.CODE_AMAP_INVALID_USER_IP);
        if (!z) {
            wifi(false);
        }
        return this;
    }

    public JPushCollectControl$Builder wifi(boolean z) {
        set(z, 1012);
        return this;
    }
}
