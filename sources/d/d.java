package d;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new android.support.v4.media.a(24);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f16315b;

    public void a(int i11, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        synchronized (this) {
            try {
                if (this.f16315b == null) {
                    this.f16315b = new c(this);
                }
                parcel.writeStrongBinder(this.f16315b.asBinder());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
