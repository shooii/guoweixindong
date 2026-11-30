package io.netty.util;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory extends ResourceLeakDetectorFactory {
    private final Constructor<?> customClassConstructor;
    private final Constructor<?> obsoleteCustomClassConstructor;

    public ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory() {
        String str;
        try {
            str = SystemPropertyUtil.get("io.netty.customResourceLeakDetector");
        } catch (Throwable th) {
            ResourceLeakDetectorFactory.access$000().error("Could not access System property: io.netty.customResourceLeakDetector", th);
            str = null;
        }
        if (str == null) {
            this.customClassConstructor = null;
            this.obsoleteCustomClassConstructor = null;
        } else {
            this.obsoleteCustomClassConstructor = obsoleteCustomClassConstructor(str);
            this.customClassConstructor = customClassConstructor(str);
        }
    }

    private static Constructor<?> customClassConstructor(String str) {
        try {
            Class<?> cls = Class.forName(str, true, PlatformDependent.getSystemClassLoader());
            if (ResourceLeakDetector.class.isAssignableFrom(cls)) {
                return cls.getConstructor(Class.class, Integer.TYPE);
            }
            ResourceLeakDetectorFactory.access$000().error("Class {} does not inherit from ResourceLeakDetector.", str);
            return null;
        } catch (Throwable th) {
            ResourceLeakDetectorFactory.access$000().error("Could not load custom resource leak detector class provided: {}", str, th);
            return null;
        }
    }

    private static Constructor<?> obsoleteCustomClassConstructor(String str) {
        try {
            Class<?> cls = Class.forName(str, true, PlatformDependent.getSystemClassLoader());
            if (ResourceLeakDetector.class.isAssignableFrom(cls)) {
                return cls.getConstructor(Class.class, Integer.TYPE, Long.TYPE);
            }
            ResourceLeakDetectorFactory.access$000().error("Class {} does not inherit from ResourceLeakDetector.", str);
            return null;
        } catch (Throwable th) {
            ResourceLeakDetectorFactory.access$000().error("Could not load custom resource leak detector class provided: {}", str, th);
            return null;
        }
    }

    @Override // io.netty.util.ResourceLeakDetectorFactory
    public <T> ResourceLeakDetector<T> newResourceLeakDetector(Class<T> cls, int i, long j) {
        Constructor<?> constructor = this.obsoleteCustomClassConstructor;
        if (constructor != null) {
            try {
                ResourceLeakDetector<T> resourceLeakDetector = (ResourceLeakDetector) constructor.newInstance(cls, Integer.valueOf(i), Long.valueOf(j));
                ResourceLeakDetectorFactory.access$000().debug("Loaded custom ResourceLeakDetector: {}", this.obsoleteCustomClassConstructor.getDeclaringClass().getName());
                return resourceLeakDetector;
            } catch (Throwable th) {
                ResourceLeakDetectorFactory.access$000().error("Could not load custom resource leak detector provided: {} with the given resource: {}", this.obsoleteCustomClassConstructor.getDeclaringClass().getName(), cls, th);
            }
        }
        ResourceLeakDetector<T> resourceLeakDetector2 = new ResourceLeakDetector<>((Class<?>) cls, i, j);
        ResourceLeakDetectorFactory.access$000().debug("Loaded default ResourceLeakDetector: {}", resourceLeakDetector2);
        return resourceLeakDetector2;
    }

    @Override // io.netty.util.ResourceLeakDetectorFactory
    public <T> ResourceLeakDetector<T> newResourceLeakDetector(Class<T> cls, int i) {
        Constructor<?> constructor = this.customClassConstructor;
        if (constructor != null) {
            try {
                ResourceLeakDetector<T> resourceLeakDetector = (ResourceLeakDetector) constructor.newInstance(cls, Integer.valueOf(i));
                ResourceLeakDetectorFactory.access$000().debug("Loaded custom ResourceLeakDetector: {}", this.customClassConstructor.getDeclaringClass().getName());
                return resourceLeakDetector;
            } catch (Throwable th) {
                ResourceLeakDetectorFactory.access$000().error("Could not load custom resource leak detector provided: {} with the given resource: {}", this.customClassConstructor.getDeclaringClass().getName(), cls, th);
            }
        }
        ResourceLeakDetector<T> resourceLeakDetector2 = new ResourceLeakDetector<>(cls, i);
        ResourceLeakDetectorFactory.access$000().debug("Loaded default ResourceLeakDetector: {}", resourceLeakDetector2);
        return resourceLeakDetector2;
    }
}
