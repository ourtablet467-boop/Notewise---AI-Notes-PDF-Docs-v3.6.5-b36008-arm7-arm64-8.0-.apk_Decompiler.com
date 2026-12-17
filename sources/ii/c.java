package ii;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Parcel;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Binder implements ni.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f23372a;

    public c(d dVar) {
        this.f23372a = dVar;
        attachInterface(this, "com.xiaomi.touchservice.pencilengine.IPencilEngineCallback");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 != 1) {
            if (i11 != 1598968902) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            parcel2.writeString("com.xiaomi.touchservice.pencilengine.IPencilEngineCallback");
            return true;
        }
        parcel.enforceInterface("com.xiaomi.touchservice.pencilengine.IPencilEngineCallback");
        int i13 = parcel.readInt();
        int i14 = parcel.readInt();
        int i15 = parcel.readInt();
        if (i13 == 0) {
            Message messageObtainMessage = this.f23372a.f23383b.obtainMessage(1);
            Bundle bundle = new Bundle();
            bundle.putInt(RemoteMessageConst.Notification.COLOR, i15);
            bundle.putInt("color_space", i14);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }
        parcel2.writeNoException();
        return true;
    }
}
