package com.huawei.agconnect.core;

import com.huawei.agconnect.annotation.AutoCreated;
import com.huawei.agconnect.annotation.SharedInstance;
import com.huawei.agconnect.annotation.Singleton;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Service {
    private final Class<?> a;
    private final Class<?> b;
    private final Object c;
    private boolean d;
    private boolean e;
    private boolean f;

    private Service(Class<?> cls, Class<?> cls2) {
        this.a = cls;
        this.b = cls2;
        this.c = null;
    }

    public static /* synthetic */ boolean a(Service service, boolean z) {
        service.d = z;
        return z;
    }

    public static /* synthetic */ boolean b(Service service, boolean z) {
        service.e = z;
        return z;
    }

    public static Service$Builder builder(Class<?> cls) {
        return new Service$Builder().setInterface(cls).setClass(cls).isSingleton(cls.isAnnotationPresent(Singleton.class)).isSharedInstance(cls.isAnnotationPresent(SharedInstance.class)).isAutoCreated(cls.isAnnotationPresent(AutoCreated.class));
    }

    public static /* synthetic */ boolean c(Service service, boolean z) {
        service.f = z;
        return z;
    }

    public Object getInstance() {
        return this.c;
    }

    public Class<?> getInterface() {
        return this.a;
    }

    public Class<?> getType() {
        return this.b;
    }

    public boolean isAutoCreated() {
        return this.f;
    }

    public boolean isSharedInstance() {
        return this.e;
    }

    public boolean isSingleton() {
        return this.d;
    }

    public /* synthetic */ Service(Class cls, Class cls2, Service$1 service$1) {
        this((Class<?>) cls, (Class<?>) cls2);
    }

    private Service(Class<?> cls, Object obj) {
        this.a = cls;
        this.b = null;
        this.c = obj;
    }

    public /* synthetic */ Service(Class cls, Object obj, Service$1 service$1) {
        this((Class<?>) cls, obj);
    }

    public static Service$Builder builder(Class<?> cls, Class<?> cls2) {
        return new Service$Builder().setInterface(cls).setClass(cls2).isSingleton(cls2.isAnnotationPresent(Singleton.class)).isSharedInstance(cls2.isAnnotationPresent(SharedInstance.class)).isAutoCreated(cls2.isAnnotationPresent(AutoCreated.class));
    }

    public static Service$Builder builder(Class<?> cls, Object obj) {
        return new Service$Builder().setInterface(cls).setObject(obj).isSingleton(true).isSharedInstance(cls.isAnnotationPresent(SharedInstance.class)).isAutoCreated(cls.isAnnotationPresent(AutoCreated.class));
    }
}
