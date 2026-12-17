package tm;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f40453a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final um.a G(List list) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.vivo.penalgoengine.IAlgoService");
            parcelObtain.writeTypedList(list);
            parcelObtain.writeInt(1);
            this.f40453a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            um.a aVarCreateFromParcel = parcelObtain2.readInt() != 0 ? um.a.CREATOR.createFromParcel(parcelObtain2) : null;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return aVarCreateFromParcel;
        } catch (Throwable th2) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th2;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f40453a;
    }
}
