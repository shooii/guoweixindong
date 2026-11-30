package com.huawei.hms.api;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.huawei.hms.common.internal.AutoLifecycleFragment;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.support.api.entity.auth.PermissionInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant$KeyAndValue;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSBIInitializer;
import com.huawei.hms.utils.ResourceLoaderUtil;
import defpackage.xm5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class HuaweiApiClient$Builder {
    private final Context a;
    private final List<Scope> b = new ArrayList();
    private final List<PermissionInfo> c = new ArrayList();
    private final Map<Api<?>, Api$ApiOptions> d = new HashMap();
    private HuaweiApiClient$OnConnectionFailedListener e;
    private HuaweiApiClient$ConnectionCallbacks f;
    private int g;
    private Activity h;

    public HuaweiApiClient$Builder(Context context) throws NullPointerException {
        Checker.checkNonNull(context, "context must not be null.");
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.g = -1;
        ResourceLoaderUtil.setmContext(applicationContext);
        a(context);
    }

    private void a(HuaweiApiClient huaweiApiClient) {
        AutoLifecycleFragment.getInstance(this.h).startAutoMange(this.g, huaweiApiClient);
    }

    public HuaweiApiClient$Builder addApi(Api<? extends Api$ApiOptions$NotRequiredOptions> api) {
        this.d.put(api, null);
        if (HuaweiApiAvailability.HMS_API_NAME_GAME.equals(api.getApiName())) {
            HiAnalyticsUtil.getInstance().onEvent(this.a.getApplicationContext(), HiAnalyticsConstant$KeyAndValue.GAME_INIT_KEY, HiAnalyticsConstant.REPORT_VAL_SEPARATOR + System.currentTimeMillis());
        }
        return this;
    }

    public <O extends Api$ApiOptions$HasOptions> HuaweiApiClient$Builder addApiWithScope(Api<O> api, O o, Scope... scopeArr) {
        Checker.checkNonNull(api, "Api must not be null");
        Checker.checkNonNull(o, "Null options are not permitted for this Api");
        Checker.checkNonNull(scopeArr, "Scopes must not be null");
        this.d.put(api, o);
        if (api.getOptions() != null) {
            this.b.addAll(api.getOptions().getScopeList(o));
            this.c.addAll(api.getOptions().getPermissionInfoList(o));
        }
        this.b.addAll(new ArrayList(Arrays.asList(scopeArr)));
        return this;
    }

    public HuaweiApiClient$Builder addConnectionCallbacks(HuaweiApiClient$ConnectionCallbacks huaweiApiClient$ConnectionCallbacks) {
        Checker.checkNonNull(huaweiApiClient$ConnectionCallbacks, "listener must not be null.");
        this.f = huaweiApiClient$ConnectionCallbacks;
        return this;
    }

    public HuaweiApiClient$Builder addOnConnectionFailedListener(HuaweiApiClient$OnConnectionFailedListener huaweiApiClient$OnConnectionFailedListener) {
        Checker.checkNonNull(huaweiApiClient$OnConnectionFailedListener, "listener must not be null.");
        this.e = huaweiApiClient$OnConnectionFailedListener;
        return this;
    }

    public HuaweiApiClient$Builder addScope(Scope scope) {
        Checker.checkNonNull(scope, "scope must not be null.");
        this.b.add(scope);
        return this;
    }

    public HuaweiApiClient$Builder allowLifeCycleManagement(Activity activity, int i, HuaweiApiClient$OnConnectionFailedListener huaweiApiClient$OnConnectionFailedListener) {
        if (i < 0) {
            xm5.a("allowLifeCycleManagement id should be positive");
            return null;
        }
        this.g = i;
        this.h = (Activity) Preconditions.checkNotNull(activity, "activity must not be Null.");
        return this;
    }

    public HuaweiApiClient build() {
        addApi(new Api<>("Core.API"));
        HuaweiApiClientImpl huaweiApiClientImpl = new HuaweiApiClientImpl(this.a);
        huaweiApiClientImpl.setScopes(this.b);
        huaweiApiClientImpl.setPermissionInfos(this.c);
        huaweiApiClientImpl.setApiMap(this.d);
        huaweiApiClientImpl.setConnectionCallbacks(this.f);
        huaweiApiClientImpl.setConnectionFailedListener(this.e);
        huaweiApiClientImpl.setAutoLifecycleClientId(this.g);
        if (this.g >= 0) {
            a(huaweiApiClientImpl);
        }
        return huaweiApiClientImpl;
    }

    private void a(Context context) {
        HMSBIInitializer.getInstance(context).initBI();
    }

    public HuaweiApiClient$Builder applyDefaultAccount() {
        return this;
    }

    public HuaweiApiClient$Builder allowLifeCycleManagement(Activity activity, HuaweiApiClient$OnConnectionFailedListener huaweiApiClient$OnConnectionFailedListener) {
        return allowLifeCycleManagement(activity, 0, huaweiApiClient$OnConnectionFailedListener);
    }

    public HuaweiApiClient$Builder setAccountName(String str) {
        return this;
    }

    public HuaweiApiClient$Builder setHandler(Handler handler) {
        return this;
    }

    public HuaweiApiClient$Builder setPopupsGravity(int i) {
        return this;
    }

    public HuaweiApiClient$Builder setViewForPopups(View view) {
        return this;
    }

    public <O extends Api$ApiOptions$HasOptions> HuaweiApiClient$Builder addApi(Api<O> api, O o) {
        Checker.checkNonNull(api, "Api must not be null");
        Checker.checkNonNull(o, "Null options are not permitted for this Api");
        this.d.put(api, o);
        if (api.getOptions() != null) {
            this.b.addAll(api.getOptions().getScopeList(o));
            this.c.addAll(api.getOptions().getPermissionInfoList(o));
        }
        return this;
    }

    public HuaweiApiClient$Builder addApiWithScope(Api<? extends Api$ApiOptions$NotRequiredOptions> api, Scope... scopeArr) {
        Checker.checkNonNull(api, "Api must not be null");
        Checker.checkNonNull(scopeArr, "Scopes must not be null");
        this.d.put(api, null);
        this.b.addAll(new ArrayList(Arrays.asList(scopeArr)));
        return this;
    }
}
