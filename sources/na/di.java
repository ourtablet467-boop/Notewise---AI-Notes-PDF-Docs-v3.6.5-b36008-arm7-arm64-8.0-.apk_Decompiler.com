package na;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class di implements fi, IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f30110a;

    public di(IBinder iBinder) {
        this.f30110a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f30110a;
    }
}
