package com.huawei.agconnect.core.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$NameNotFoundException;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.huawei.agconnect.core.Service;
import com.huawei.agconnect.core.ServiceDiscovery;
import com.huawei.agconnect.core.ServiceRegistrar;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map$Entry;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c {
    private final Context a;

    public c(Context context) {
        this.a = context;
    }

    private <T extends ServiceRegistrar> T a(String str) {
        StringBuilder sb;
        String string;
        try {
            Class<?> cls = Class.forName(str);
            if (ServiceRegistrar.class.isAssignableFrom(cls)) {
                return (T) Class.forName(str).newInstance();
            }
            Log.e("AGC_Registrar", cls + " must extends from ServiceRegistrar.");
            return null;
        } catch (ClassNotFoundException e) {
            string = "Can not found service class, " + e.getMessage();
            Log.e("AGC_Registrar", string);
            return null;
        } catch (IllegalAccessException e2) {
            e = e2;
            sb = new StringBuilder("instantiate service class exception ");
            sb.append(e.getLocalizedMessage());
            string = sb.toString();
            Log.e("AGC_Registrar", string);
            return null;
        } catch (InstantiationException e3) {
            e = e3;
            sb = new StringBuilder("instantiate service class exception ");
            sb.append(e.getLocalizedMessage());
            string = sb.toString();
            Log.e("AGC_Registrar", string);
            return null;
        }
    }

    private List<String> b() {
        int i;
        String strConcat;
        ArrayList arrayList = new ArrayList();
        Bundle bundleC = c();
        if (bundleC != null) {
            HashMap map = new HashMap(10);
            Iterator<String> it = bundleC.keySet().iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if ("com.huawei.agconnect.core.ServiceRegistrar".equals(bundleC.getString(next))) {
                    String[] strArrSplit = next.split(":");
                    if (strArrSplit.length == 2) {
                        try {
                            map.put(strArrSplit[0], Integer.valueOf(strArrSplit[1]));
                        } catch (NumberFormatException e) {
                            strConcat = "registrar configuration format error:" + e.getMessage();
                            Log.e("AGC_Registrar", strConcat);
                        }
                    } else if (strArrSplit.length == 1) {
                        map.put(strArrSplit[0], 1000);
                    } else {
                        strConcat = "registrar configuration error, ".concat(next);
                        Log.e("AGC_Registrar", strConcat);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(map.entrySet());
            Collections.sort(arrayList2, new c$a(null));
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList.add(((Map$Entry) obj).getKey());
            }
        }
        return arrayList;
    }

    private Bundle c() {
        PackageManager packageManager = this.a.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        try {
            ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(this.a, (Class<?>) ServiceDiscovery.class), bc.d);
            if (serviceInfo != null) {
                return serviceInfo.metaData;
            }
            Log.e("AGC_Registrar", "Can not found ServiceDiscovery service.");
            return null;
        } catch (PackageManager$NameNotFoundException e) {
            Log.e("AGC_Registrar", "get ServiceDiscovery exception." + e.getLocalizedMessage());
        }
    }

    public List<Service> a() {
        List<String> listB = b();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = listB.iterator();
        while (it.hasNext()) {
            ServiceRegistrar serviceRegistrarA = a(it.next());
            if (serviceRegistrarA != null) {
                serviceRegistrarA.initialize(this.a);
                List<Service> services = serviceRegistrarA.getServices(this.a);
                if (services != null) {
                    arrayList.addAll(services);
                }
            }
        }
        arrayList.size();
        return arrayList;
    }
}
