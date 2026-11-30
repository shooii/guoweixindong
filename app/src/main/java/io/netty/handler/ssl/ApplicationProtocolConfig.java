package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ApplicationProtocolConfig {
    public static final ApplicationProtocolConfig DISABLED = new ApplicationProtocolConfig();
    private final ApplicationProtocolConfig$Protocol protocol;
    private final ApplicationProtocolConfig$SelectedListenerFailureBehavior selectedBehavior;
    private final ApplicationProtocolConfig$SelectorFailureBehavior selectorBehavior;
    private final List<String> supportedProtocols;

    private ApplicationProtocolConfig(ApplicationProtocolConfig$Protocol applicationProtocolConfig$Protocol, ApplicationProtocolConfig$SelectorFailureBehavior applicationProtocolConfig$SelectorFailureBehavior, ApplicationProtocolConfig$SelectedListenerFailureBehavior applicationProtocolConfig$SelectedListenerFailureBehavior, List<String> list) {
        this.supportedProtocols = Collections.unmodifiableList((List) ObjectUtil.checkNotNull(list, "supportedProtocols"));
        this.protocol = (ApplicationProtocolConfig$Protocol) ObjectUtil.checkNotNull(applicationProtocolConfig$Protocol, "protocol");
        this.selectorBehavior = (ApplicationProtocolConfig$SelectorFailureBehavior) ObjectUtil.checkNotNull(applicationProtocolConfig$SelectorFailureBehavior, "selectorBehavior");
        this.selectedBehavior = (ApplicationProtocolConfig$SelectedListenerFailureBehavior) ObjectUtil.checkNotNull(applicationProtocolConfig$SelectedListenerFailureBehavior, "selectedBehavior");
        ApplicationProtocolConfig$Protocol applicationProtocolConfig$Protocol2 = ApplicationProtocolConfig$Protocol.NONE;
        if (applicationProtocolConfig$Protocol != applicationProtocolConfig$Protocol2) {
            ObjectUtil.checkNonEmpty(list, "supportedProtocols");
            return;
        }
        throw new IllegalArgumentException("protocol (" + applicationProtocolConfig$Protocol2 + ") must not be " + applicationProtocolConfig$Protocol2 + '.');
    }

    public ApplicationProtocolConfig$Protocol protocol() {
        return this.protocol;
    }

    public ApplicationProtocolConfig$SelectedListenerFailureBehavior selectedListenerFailureBehavior() {
        return this.selectedBehavior;
    }

    public ApplicationProtocolConfig$SelectorFailureBehavior selectorFailureBehavior() {
        return this.selectorBehavior;
    }

    public List<String> supportedProtocols() {
        return this.supportedProtocols;
    }

    public ApplicationProtocolConfig(ApplicationProtocolConfig$Protocol applicationProtocolConfig$Protocol, ApplicationProtocolConfig$SelectorFailureBehavior applicationProtocolConfig$SelectorFailureBehavior, ApplicationProtocolConfig$SelectedListenerFailureBehavior applicationProtocolConfig$SelectedListenerFailureBehavior, String... strArr) {
        this(applicationProtocolConfig$Protocol, applicationProtocolConfig$SelectorFailureBehavior, applicationProtocolConfig$SelectedListenerFailureBehavior, ApplicationProtocolUtil.toList(strArr));
    }

    public ApplicationProtocolConfig(ApplicationProtocolConfig$Protocol applicationProtocolConfig$Protocol, ApplicationProtocolConfig$SelectorFailureBehavior applicationProtocolConfig$SelectorFailureBehavior, ApplicationProtocolConfig$SelectedListenerFailureBehavior applicationProtocolConfig$SelectedListenerFailureBehavior, Iterable<String> iterable) {
        this(applicationProtocolConfig$Protocol, applicationProtocolConfig$SelectorFailureBehavior, applicationProtocolConfig$SelectedListenerFailureBehavior, ApplicationProtocolUtil.toList(iterable));
    }

    private ApplicationProtocolConfig() {
        this.supportedProtocols = Collections.EMPTY_LIST;
        this.protocol = ApplicationProtocolConfig$Protocol.NONE;
        this.selectorBehavior = ApplicationProtocolConfig$SelectorFailureBehavior.CHOOSE_MY_LAST_PROTOCOL;
        this.selectedBehavior = ApplicationProtocolConfig$SelectedListenerFailureBehavior.ACCEPT;
    }
}
