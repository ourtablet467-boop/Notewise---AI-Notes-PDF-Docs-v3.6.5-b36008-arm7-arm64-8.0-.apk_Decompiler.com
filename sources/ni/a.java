package ni;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f30782a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int G(int i11, int i12) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.touchservice.pencilengine.IPencilEngine");
            parcelObtain.writeInt(i11);
            parcelObtain.writeInt(i12);
            if (!this.f30782a.transact(3, parcelObtain, parcelObtain2, 0)) {
                int i13 = b.f30783a;
            }
            parcelObtain2.readException();
            int i14 = parcelObtain2.readInt();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return i14;
        } catch (Throwable th2) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void H() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.touchservice.pencilengine.IPencilEngine");
            if (!this.f30782a.transact(2, parcelObtain, parcelObtain2, 0)) {
                int i11 = b.f30783a;
            }
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
        } catch (Throwable th2) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void I(d dVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.touchservice.pencilengine.IPencilEngine");
            parcelObtain.writeStrongBinder(dVar != null ? (ii.c) dVar : null);
            if (!this.f30782a.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i11 = b.f30783a;
            }
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
        } catch (Throwable th2) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void J(d dVar, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.xiaomi.touchservice.pencilengine.IPencilEngine");
            parcelObtain.writeStrongBinder(dVar != null ? (ii.c) dVar : null);
            parcelObtain.writeString(str);
            if (!this.f30782a.transact(4, parcelObtain, parcelObtain2, 0)) {
                int i11 = b.f30783a;
            }
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
        } catch (Throwable th2) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th2;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f30782a;
    }
}
