package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.widget.AbsListView;
import android.widget.AbsListView.OnScrollListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceListActivity$c implements AbsListView.OnScrollListener {
    public final /* synthetic */ DeviceListActivity a;

    public DeviceListActivity$c(DeviceListActivity deviceListActivity) {
        this.a = deviceListActivity;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        DeviceListActivity.Z0(this.a, i != 0);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
