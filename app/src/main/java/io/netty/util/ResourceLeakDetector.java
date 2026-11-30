package io.netty.util;

import defpackage.gx3;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ResourceLeakDetector<T> {
    private static final ResourceLeakDetector$Level DEFAULT_LEVEL;
    private static final int DEFAULT_SAMPLING_INTERVAL = 128;
    private static final int DEFAULT_TARGET_RECORDS = 4;
    private static final String PROP_LEVEL = "io.netty.leakDetection.level";
    private static final String PROP_LEVEL_OLD = "io.netty.leakDetectionLevel";
    private static final String PROP_SAMPLING_INTERVAL = "io.netty.leakDetection.samplingInterval";
    private static final String PROP_TARGET_RECORDS = "io.netty.leakDetection.targetRecords";
    static final int SAMPLING_INTERVAL;
    private static final int TARGET_RECORDS;
    private static final AtomicReference<String[]> excludedMethods;
    private static ResourceLeakDetector$Level level;
    private static final InternalLogger logger;
    private final Set<ResourceLeakDetector$DefaultResourceLeak<?>> allLeaks;
    private final ReferenceQueue<Object> refQueue;
    private final Set<String> reportedLeaks;
    private final String resourceType;
    private final int samplingInterval;

    static {
        ResourceLeakDetector$Level resourceLeakDetector$Level = ResourceLeakDetector$Level.SIMPLE;
        DEFAULT_LEVEL = resourceLeakDetector$Level;
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) ResourceLeakDetector.class);
        logger = internalLoggerFactory;
        boolean z = false;
        if (SystemPropertyUtil.get("io.netty.noResourceLeakDetection") != null) {
            z = SystemPropertyUtil.getBoolean("io.netty.noResourceLeakDetection", false);
            internalLoggerFactory.debug("-Dio.netty.noResourceLeakDetection: {}", Boolean.valueOf(z));
            internalLoggerFactory.warn("-Dio.netty.noResourceLeakDetection is deprecated. Use '-D{}={}' instead.", PROP_LEVEL, resourceLeakDetector$Level.name().toLowerCase());
        }
        if (z) {
            resourceLeakDetector$Level = ResourceLeakDetector$Level.DISABLED;
        }
        ResourceLeakDetector$Level level2 = ResourceLeakDetector$Level.parseLevel(SystemPropertyUtil.get(PROP_LEVEL, SystemPropertyUtil.get(PROP_LEVEL_OLD, resourceLeakDetector$Level.name())));
        int i = SystemPropertyUtil.getInt(PROP_TARGET_RECORDS, 4);
        TARGET_RECORDS = i;
        SAMPLING_INTERVAL = SystemPropertyUtil.getInt(PROP_SAMPLING_INTERVAL, 128);
        level = level2;
        if (internalLoggerFactory.isDebugEnabled()) {
            internalLoggerFactory.debug("-D{}: {}", PROP_LEVEL, level2.name().toLowerCase());
            internalLoggerFactory.debug("-D{}: {}", PROP_TARGET_RECORDS, Integer.valueOf(i));
        }
        excludedMethods = new AtomicReference<>(EmptyArrays.EMPTY_STRINGS);
    }

    @Deprecated
    public ResourceLeakDetector(String str, int i, long j) {
        this.allLeaks = Collections.newSetFromMap(new ConcurrentHashMap());
        this.refQueue = new ReferenceQueue<>();
        this.reportedLeaks = Collections.newSetFromMap(new ConcurrentHashMap());
        this.resourceType = (String) ObjectUtil.checkNotNull(str, "resourceType");
        this.samplingInterval = i;
    }

    public static /* synthetic */ ResourceLeakDetector$Level access$000() {
        return DEFAULT_LEVEL;
    }

    public static /* synthetic */ int access$200() {
        return TARGET_RECORDS;
    }

    public static /* synthetic */ AtomicReference access$600() {
        return excludedMethods;
    }

    public static void addExclusions(Class cls, String... strArr) {
        String[] strArr2;
        String[] strArr3;
        HashSet hashSet = new HashSet(Arrays.asList(strArr));
        Method[] declaredMethods = cls.getDeclaredMethods();
        int length = declaredMethods.length;
        for (int i = 0; i < length && (!hashSet.remove(declaredMethods[i].getName()) || !hashSet.isEmpty()); i++) {
        }
        if (!hashSet.isEmpty()) {
            StringBuilder sb = new StringBuilder("Can't find '");
            sb.append(hashSet);
            qn5.a(sb, "' in ", cls.getName());
            return;
        }
        do {
            strArr2 = excludedMethods.get();
            strArr3 = (String[]) Arrays.copyOf(strArr2, strArr2.length + (strArr.length * 2));
            for (int i2 = 0; i2 < strArr.length; i2++) {
                int i3 = i2 * 2;
                strArr3[strArr2.length + i3] = cls.getName();
                strArr3[strArr2.length + i3 + 1] = strArr[i2];
            }
        } while (!gx3.a(excludedMethods, strArr2, strArr3));
    }

    private void clearRefQueue() {
        while (true) {
            ResourceLeakDetector$DefaultResourceLeak resourceLeakDetector$DefaultResourceLeak = (ResourceLeakDetector$DefaultResourceLeak) this.refQueue.poll();
            if (resourceLeakDetector$DefaultResourceLeak == null) {
                return;
            } else {
                resourceLeakDetector$DefaultResourceLeak.dispose();
            }
        }
    }

    public static ResourceLeakDetector$Level getLevel() {
        return level;
    }

    public static boolean isEnabled() {
        return getLevel().ordinal() > ResourceLeakDetector$Level.DISABLED.ordinal();
    }

    private void reportLeak() {
        if (!needReport()) {
            clearRefQueue();
            return;
        }
        while (true) {
            ResourceLeakDetector$DefaultResourceLeak resourceLeakDetector$DefaultResourceLeak = (ResourceLeakDetector$DefaultResourceLeak) this.refQueue.poll();
            if (resourceLeakDetector$DefaultResourceLeak == null) {
                return;
            }
            if (resourceLeakDetector$DefaultResourceLeak.dispose()) {
                String reportAndClearRecords = resourceLeakDetector$DefaultResourceLeak.getReportAndClearRecords();
                if (this.reportedLeaks.add(reportAndClearRecords)) {
                    boolean zIsEmpty = reportAndClearRecords.isEmpty();
                    String str = this.resourceType;
                    if (zIsEmpty) {
                        reportUntracedLeak(str);
                    } else {
                        reportTracedLeak(str, reportAndClearRecords);
                    }
                }
            }
        }
    }

    @Deprecated
    public static void setEnabled(boolean z) {
        setLevel(z ? ResourceLeakDetector$Level.SIMPLE : ResourceLeakDetector$Level.DISABLED);
    }

    public static void setLevel(ResourceLeakDetector$Level resourceLeakDetector$Level) {
        level = (ResourceLeakDetector$Level) ObjectUtil.checkNotNull(resourceLeakDetector$Level, "level");
    }

    private ResourceLeakDetector$DefaultResourceLeak track0(T t) {
        ResourceLeakDetector$Level resourceLeakDetector$Level = level;
        if (resourceLeakDetector$Level == ResourceLeakDetector$Level.DISABLED) {
            return null;
        }
        if (resourceLeakDetector$Level.ordinal() >= ResourceLeakDetector$Level.PARANOID.ordinal()) {
            reportLeak();
            return new ResourceLeakDetector$DefaultResourceLeak(t, this.refQueue, this.allLeaks, getInitialHint(this.resourceType));
        }
        if (PlatformDependent.threadLocalRandom().nextInt(this.samplingInterval) != 0) {
            return null;
        }
        reportLeak();
        return new ResourceLeakDetector$DefaultResourceLeak(t, this.refQueue, this.allLeaks, getInitialHint(this.resourceType));
    }

    public Object getInitialHint(String str) {
        return null;
    }

    public boolean needReport() {
        return logger.isErrorEnabled();
    }

    @Deprecated
    public final ResourceLeak open(T t) {
        return track0(t);
    }

    public void reportTracedLeak(String str, String str2) {
        logger.error("LEAK: {}.release() was not called before it's garbage-collected. See https://netty.io/wiki/reference-counted-objects.html for more information.{}", str, str2);
    }

    public void reportUntracedLeak(String str) {
        logger.error("LEAK: {}.release() was not called before it's garbage-collected. Enable advanced leak reporting to find out where the leak occurred. To enable advanced leak reporting, specify the JVM option '-D{}={}' or call {}.setLevel() See https://netty.io/wiki/reference-counted-objects.html for more information.", str, PROP_LEVEL, ResourceLeakDetector$Level.ADVANCED.name().toLowerCase(), StringUtil.simpleClassName(this));
    }

    public final ResourceLeakTracker<T> track(T t) {
        return track0(t);
    }

    @Deprecated
    public void reportInstancesLeak(String str) {
    }

    @Deprecated
    public ResourceLeakDetector(String str) {
        this(str, 128, Long.MAX_VALUE);
    }

    @Deprecated
    public ResourceLeakDetector(Class<?> cls, int i, long j) {
        this(cls, i);
    }

    public ResourceLeakDetector(Class<?> cls, int i) {
        this(StringUtil.simpleClassName(cls), i, Long.MAX_VALUE);
    }

    @Deprecated
    public ResourceLeakDetector(Class<?> cls) {
        this(StringUtil.simpleClassName(cls));
    }
}
