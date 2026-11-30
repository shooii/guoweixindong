package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import defpackage.b62;
import defpackage.kt1;
import defpackage.nd;
import java.util.List;
import java.util.Map$Entry;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$MediaBrowserImplBase implements MediaBrowserCompat$MediaBrowserImpl, MediaBrowserCompat$MediaBrowserServiceCallbackImpl {
    static final int CONNECT_STATE_CONNECTED = 3;
    static final int CONNECT_STATE_CONNECTING = 2;
    static final int CONNECT_STATE_DISCONNECTED = 1;
    static final int CONNECT_STATE_DISCONNECTING = 0;
    static final int CONNECT_STATE_SUSPENDED = 4;
    final MediaBrowserCompat$ConnectionCallback mCallback;
    Messenger mCallbacksMessenger;
    final Context mContext;
    private Bundle mExtras;
    private MediaSessionCompat$Token mMediaSessionToken;
    private Bundle mNotifyChildrenChangedOptions;
    final Bundle mRootHints;
    private String mRootId;
    MediaBrowserCompat$ServiceBinderWrapper mServiceBinderWrapper;
    final ComponentName mServiceComponent;
    MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection mServiceConnection;
    final MediaBrowserCompat$CallbackHandler mHandler = new MediaBrowserCompat$CallbackHandler(this);
    private final nd mSubscriptions = new nd();
    int mState = 1;

    public MediaBrowserCompat$MediaBrowserImplBase(Context context, ComponentName componentName, MediaBrowserCompat$ConnectionCallback mediaBrowserCompat$ConnectionCallback, Bundle bundle) {
        if (context == null) {
            xm5.a("context must not be null");
            throw null;
        }
        if (componentName == null) {
            xm5.a("service component must not be null");
            throw null;
        }
        if (mediaBrowserCompat$ConnectionCallback == null) {
            xm5.a("connection callback must not be null");
            throw null;
        }
        this.mContext = context;
        this.mServiceComponent = componentName;
        this.mCallback = mediaBrowserCompat$ConnectionCallback;
        this.mRootHints = bundle != null ? new Bundle(bundle) : null;
    }

    private static String getStateLabel(int i) {
        if (i == 0) {
            return "CONNECT_STATE_DISCONNECTING";
        }
        if (i == 1) {
            return "CONNECT_STATE_DISCONNECTED";
        }
        if (i == 2) {
            return "CONNECT_STATE_CONNECTING";
        }
        if (i == 3) {
            return "CONNECT_STATE_CONNECTED";
        }
        if (i == 4) {
            return "CONNECT_STATE_SUSPENDED";
        }
        return "UNKNOWN/" + i;
    }

    private boolean isCurrent(Messenger messenger, String str) {
        int i;
        if (this.mCallbacksMessenger == messenger && (i = this.mState) != 0 && i != 1) {
            return true;
        }
        int i2 = this.mState;
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        Objects.toString(this.mServiceComponent);
        Objects.toString(this.mCallbacksMessenger);
        toString();
        return false;
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void connect() {
        int i = this.mState;
        if (i != 0 && i != 1) {
            pz1.a("connect() called while neigther disconnecting nor disconnected (state=", getStateLabel(this.mState), ")");
        } else {
            this.mState = 2;
            this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplBase$1(this));
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void disconnect() {
        this.mState = 0;
        this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplBase$2(this));
    }

    public void dump() {
        Objects.toString(this.mServiceComponent);
        Objects.toString(this.mCallback);
        Objects.toString(this.mRootHints);
        getStateLabel(this.mState);
        Objects.toString(this.mServiceConnection);
        Objects.toString(this.mServiceBinderWrapper);
        Objects.toString(this.mCallbacksMessenger);
        Objects.toString(this.mMediaSessionToken);
    }

    public void forceCloseConnection() {
        MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection mediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection = this.mServiceConnection;
        if (mediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection != null) {
            this.mContext.unbindService(mediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection);
        }
        this.mState = 1;
        this.mServiceConnection = null;
        this.mServiceBinderWrapper = null;
        this.mCallbacksMessenger = null;
        this.mHandler.setCallbacksMessenger(null);
        this.mRootId = null;
        this.mMediaSessionToken = null;
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public Bundle getExtras() {
        if (isConnected()) {
            return this.mExtras;
        }
        pz1.a("getExtras() called while not connected (state=", getStateLabel(this.mState), ")");
        return null;
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void getItem(String str, MediaBrowserCompat$ItemCallback mediaBrowserCompat$ItemCallback) {
        if (TextUtils.isEmpty(str)) {
            xm5.a("mediaId is empty");
            return;
        }
        if (mediaBrowserCompat$ItemCallback == null) {
            xm5.a("cb is null");
            return;
        }
        if (!isConnected()) {
            this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplBase$3(this, mediaBrowserCompat$ItemCallback, str));
            return;
        }
        try {
            this.mServiceBinderWrapper.getMediaItem(str, new MediaBrowserCompat$ItemReceiver(str, mediaBrowserCompat$ItemCallback, this.mHandler), this.mCallbacksMessenger);
        } catch (RemoteException unused) {
            this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplBase$4(this, mediaBrowserCompat$ItemCallback, str));
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public Bundle getNotifyChildrenChangedOptions() {
        return this.mNotifyChildrenChangedOptions;
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public String getRoot() {
        if (isConnected()) {
            return this.mRootId;
        }
        pz1.a("getRoot() called while not connected(state=", getStateLabel(this.mState), ")");
        return null;
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public ComponentName getServiceComponent() {
        if (isConnected()) {
            return this.mServiceComponent;
        }
        b62.a("getServiceComponent() called while not connected (state=", this.mState, ")");
        return null;
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public MediaSessionCompat$Token getSessionToken() {
        if (isConnected()) {
            return this.mMediaSessionToken;
        }
        b62.a("getSessionToken() called while not connected(state=", this.mState, ")");
        return null;
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public boolean isConnected() {
        return this.mState == 3;
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserServiceCallbackImpl
    public void onConnectionFailed(Messenger messenger) {
        Log.e("MediaBrowserCompat", "onConnectFailed for " + this.mServiceComponent);
        if (isCurrent(messenger, "onConnectFailed")) {
            if (this.mState == 2) {
                forceCloseConnection();
                this.mCallback.onConnectionFailed();
            } else {
                Log.w("MediaBrowserCompat", "onConnect from service while mState=" + getStateLabel(this.mState) + "... ignoring");
            }
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserServiceCallbackImpl
    public void onLoadChildren(Messenger messenger, String str, List<MediaBrowserCompat$MediaItem> list, Bundle bundle, Bundle bundle2) {
        MediaBrowserCompat$SubscriptionCallback callback;
        if (isCurrent(messenger, "onLoadChildren")) {
            if (MediaBrowserCompat.DEBUG) {
                Objects.toString(this.mServiceComponent);
            }
            MediaBrowserCompat$Subscription mediaBrowserCompat$Subscription = (MediaBrowserCompat$Subscription) this.mSubscriptions.get(str);
            if (mediaBrowserCompat$Subscription == null || (callback = mediaBrowserCompat$Subscription.getCallback(bundle)) == null) {
                return;
            }
            if (bundle == null) {
                if (list == null) {
                    callback.onError(str);
                    return;
                }
                this.mNotifyChildrenChangedOptions = bundle2;
                callback.onChildrenLoaded(str, list);
                this.mNotifyChildrenChangedOptions = null;
                return;
            }
            if (list == null) {
                callback.onError(str, bundle);
                return;
            }
            this.mNotifyChildrenChangedOptions = bundle2;
            callback.onChildrenLoaded(str, list, bundle);
            this.mNotifyChildrenChangedOptions = null;
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserServiceCallbackImpl
    public void onServiceConnected(Messenger messenger, String str, MediaSessionCompat$Token mediaSessionCompat$Token, Bundle bundle) {
        if (isCurrent(messenger, "onConnect")) {
            if (this.mState != 2) {
                Log.w("MediaBrowserCompat", "onConnect from service while mState=" + getStateLabel(this.mState) + "... ignoring");
                return;
            }
            this.mRootId = str;
            this.mMediaSessionToken = mediaSessionCompat$Token;
            this.mExtras = bundle;
            this.mState = 3;
            if (MediaBrowserCompat.DEBUG) {
                dump();
            }
            this.mCallback.onConnected();
            try {
                for (Map$Entry map$Entry : this.mSubscriptions.entrySet()) {
                    String str2 = (String) map$Entry.getKey();
                    MediaBrowserCompat$Subscription mediaBrowserCompat$Subscription = (MediaBrowserCompat$Subscription) map$Entry.getValue();
                    List<MediaBrowserCompat$SubscriptionCallback> callbacks = mediaBrowserCompat$Subscription.getCallbacks();
                    List<Bundle> optionsList = mediaBrowserCompat$Subscription.getOptionsList();
                    for (int i = 0; i < callbacks.size(); i++) {
                        this.mServiceBinderWrapper.addSubscription(str2, callbacks.get(i).mToken, optionsList.get(i), this.mCallbacksMessenger);
                    }
                }
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void search(String str, Bundle bundle, MediaBrowserCompat$SearchCallback mediaBrowserCompat$SearchCallback) {
        if (!isConnected()) {
            pz1.a("search() called while not connected (state=", getStateLabel(this.mState), ")");
            return;
        }
        try {
            this.mServiceBinderWrapper.search(str, bundle, new MediaBrowserCompat$SearchResultReceiver(str, bundle, mediaBrowserCompat$SearchCallback, this.mHandler), this.mCallbacksMessenger);
        } catch (RemoteException unused) {
            this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplBase$5(this, mediaBrowserCompat$SearchCallback, str, bundle));
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void sendCustomAction(String str, Bundle bundle, MediaBrowserCompat$CustomActionCallback mediaBrowserCompat$CustomActionCallback) {
        if (!isConnected()) {
            kt1.a("Cannot send a custom action (", str, ") with extras ", bundle, " because the browser is not connected to the service.");
            return;
        }
        try {
            this.mServiceBinderWrapper.sendCustomAction(str, bundle, new MediaBrowserCompat$CustomActionResultReceiver(str, bundle, mediaBrowserCompat$CustomActionCallback, this.mHandler), this.mCallbacksMessenger);
        } catch (RemoteException unused) {
            Objects.toString(bundle);
            if (mediaBrowserCompat$CustomActionCallback != null) {
                this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplBase$6(this, mediaBrowserCompat$CustomActionCallback, str, bundle));
            }
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void subscribe(String str, Bundle bundle, MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback) {
        MediaBrowserCompat$Subscription mediaBrowserCompat$Subscription = (MediaBrowserCompat$Subscription) this.mSubscriptions.get(str);
        if (mediaBrowserCompat$Subscription == null) {
            mediaBrowserCompat$Subscription = new MediaBrowserCompat$Subscription();
            this.mSubscriptions.put(str, mediaBrowserCompat$Subscription);
        }
        Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        mediaBrowserCompat$Subscription.putCallback(bundle2, mediaBrowserCompat$SubscriptionCallback);
        if (isConnected()) {
            try {
                this.mServiceBinderWrapper.addSubscription(str, mediaBrowserCompat$SubscriptionCallback.mToken, bundle2, this.mCallbacksMessenger);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void unsubscribe(String str, MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback) {
        MediaBrowserCompat$Subscription mediaBrowserCompat$Subscription = (MediaBrowserCompat$Subscription) this.mSubscriptions.get(str);
        if (mediaBrowserCompat$Subscription == null) {
            return;
        }
        try {
            if (mediaBrowserCompat$SubscriptionCallback != null) {
                List<MediaBrowserCompat$SubscriptionCallback> callbacks = mediaBrowserCompat$Subscription.getCallbacks();
                List<Bundle> optionsList = mediaBrowserCompat$Subscription.getOptionsList();
                for (int size = callbacks.size() - 1; size >= 0; size--) {
                    if (callbacks.get(size) == mediaBrowserCompat$SubscriptionCallback) {
                        if (isConnected()) {
                            this.mServiceBinderWrapper.removeSubscription(str, mediaBrowserCompat$SubscriptionCallback.mToken, this.mCallbacksMessenger);
                        }
                        callbacks.remove(size);
                        optionsList.remove(size);
                    }
                }
            } else if (isConnected()) {
                this.mServiceBinderWrapper.removeSubscription(str, null, this.mCallbacksMessenger);
            }
        } catch (RemoteException unused) {
        }
        if (mediaBrowserCompat$Subscription.isEmpty() || mediaBrowserCompat$SubscriptionCallback == null) {
            this.mSubscriptions.remove(str);
        }
    }
}
