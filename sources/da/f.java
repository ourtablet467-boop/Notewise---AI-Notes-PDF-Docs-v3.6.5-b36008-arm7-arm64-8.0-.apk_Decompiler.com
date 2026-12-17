package da;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import n2.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends Binder implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16671a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void H(Parcel parcel) {
        int i11 = ea.c.f18017a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(q.g(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    public abstract boolean G(int i11, Parcel parcel);

    public abstract boolean I(int i11, Parcel parcel, Parcel parcel2);

    public abstract boolean J(int i11, Parcel parcel, Parcel parcel2);

    public abstract boolean K(int i11, Parcel parcel);

    public boolean L(int i11, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int i11 = this.f16671a;
        return this;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0196 */
    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTransact(int r11, android.os.Parcel r12, android.os.Parcel r13, int r14) throws android.os.RemoteException {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: da.f.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
    }

    public f(String str, int i11) {
        this.f16671a = i11;
        switch (i11) {
            case 1:
                attachInterface(this, str);
                break;
            case 2:
                attachInterface(this, str);
                break;
            case 3:
                attachInterface(this, str);
                break;
            case 4:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }
}
