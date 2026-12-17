package h5;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.MultiInstanceInvalidationService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n extends Binder implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f21920a;

    public n(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f21920a = multiInstanceInvalidationService;
        attachInterface(this, i.f21896j);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        h callback;
        h callback2;
        String str = i.f21896j;
        if (i11 >= 1 && i11 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i11 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        h hVar = null;
        if (i11 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                callback = hVar;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(h.f21892i);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof h)) {
                    g gVar = new g();
                    gVar.f21882a = strongBinder;
                    callback = gVar;
                } else {
                    callback = (h) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            Intrinsics.checkNotNullParameter(callback, "callback");
            int i13 = 0;
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.f21920a;
                synchronized (multiInstanceInvalidationService.f1282d) {
                    try {
                        int i14 = multiInstanceInvalidationService.f1280b + 1;
                        multiInstanceInvalidationService.f1280b = i14;
                        if (multiInstanceInvalidationService.f1282d.register(callback, Integer.valueOf(i14))) {
                            multiInstanceInvalidationService.f1281c.put(Integer.valueOf(i14), string);
                            i13 = i14;
                        } else {
                            multiInstanceInvalidationService.f1280b--;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i13);
            return true;
        }
        if (i11 == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 == null) {
                callback2 = hVar;
            } else {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(h.f21892i);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof h)) {
                    g gVar2 = new g();
                    gVar2.f21882a = strongBinder2;
                    callback2 = gVar2;
                } else {
                    callback2 = (h) iInterfaceQueryLocalInterface2;
                }
            }
            int i15 = parcel.readInt();
            Intrinsics.checkNotNullParameter(callback2, "callback");
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.f21920a;
            synchronized (multiInstanceInvalidationService2.f1282d) {
                try {
                    multiInstanceInvalidationService2.f1282d.unregister(callback2);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            parcel2.writeNoException();
            return true;
        }
        if (i11 != 3) {
            return super.onTransact(i11, parcel, parcel2, i12);
        }
        int i16 = parcel.readInt();
        String[] tables = parcel.createStringArray();
        Intrinsics.checkNotNullParameter(tables, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.f21920a;
        synchronized (multiInstanceInvalidationService3.f1282d) {
            try {
                String str2 = (String) multiInstanceInvalidationService3.f1281c.get(Integer.valueOf(i16));
                if (str2 != null) {
                    int iBeginBroadcast = multiInstanceInvalidationService3.f1282d.beginBroadcast();
                    for (int i17 = 0; i17 < iBeginBroadcast; i17++) {
                        try {
                            Object broadcastCookie = multiInstanceInvalidationService3.f1282d.getBroadcastCookie(i17);
                            Intrinsics.checkNotNull(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                            Integer num = (Integer) broadcastCookie;
                            int iIntValue = num.intValue();
                            String str3 = (String) multiInstanceInvalidationService3.f1281c.get(num);
                            if (i16 != iIntValue) {
                                if (Intrinsics.areEqual(str2, str3)) {
                                    try {
                                        ((h) multiInstanceInvalidationService3.f1282d.getBroadcastItem(i17)).g(tables);
                                    } catch (RemoteException unused) {
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            multiInstanceInvalidationService3.f1282d.finishBroadcast();
                            throw th4;
                        }
                    }
                    multiInstanceInvalidationService3.f1282d.finishBroadcast();
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return true;
    }
}
