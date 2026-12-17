package ea;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import la.y5;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends da.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f18020c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i11, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.blockstore.internal.IStoreBytesCallback", 1);
        this.f18019b = i11;
        switch (i11) {
            case 1:
                this.f18020c = taskCompletionSource;
                super("com.google.android.gms.auth.blockstore.internal.IRetrieveBytesCallback", 1);
                break;
            case 2:
                this.f18020c = taskCompletionSource;
                super("com.google.android.gms.auth.blockstore.internal.IDeleteBytesCallback", 1);
                break;
            default:
                this.f18020c = taskCompletionSource;
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // da.f
    public final boolean G(int i11, Parcel parcel) {
        switch (this.f18019b) {
            case 0:
                if (i11 != 1) {
                    return false;
                }
                Status status = (Status) c.a(parcel, Status.CREATOR);
                int i12 = parcel.readInt();
                da.f.H(parcel);
                y5.a(status, Integer.valueOf(i12), this.f18020c);
                return true;
            case 1:
                if (i11 == 1) {
                    parcel.createByteArray();
                    da.f.H(parcel);
                    throw new UnsupportedOperationException();
                }
                if (i11 != 2) {
                    return false;
                }
                Status status2 = (Status) c.a(parcel, Status.CREATOR);
                l9.e eVar = (l9.e) c.a(parcel, l9.e.CREATOR);
                da.f.H(parcel);
                y5.a(status2, eVar, this.f18020c);
                return true;
            default:
                boolean z5 = false;
                if (i11 == 1) {
                    Status status3 = (Status) c.a(parcel, Status.CREATOR);
                    if (parcel.readInt() != 0) {
                        z5 = true;
                    }
                    da.f.H(parcel);
                    y5.a(status3, Boolean.valueOf(z5), this.f18020c);
                    z5 = true;
                }
                return z5;
        }
    }
}
