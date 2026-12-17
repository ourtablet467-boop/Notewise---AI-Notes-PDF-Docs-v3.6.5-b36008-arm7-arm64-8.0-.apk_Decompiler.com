package g5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y1 implements Parcelable {
    public static final Parcelable.Creator<y1> CREATOR = new g.i(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f20262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20263e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f20260b + ", mGapDir=" + this.f20261c + ", mHasUnwantedGapAfter=" + this.f20263e + ", mGapPerSpan=" + Arrays.toString(this.f20262d) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f20260b);
        parcel.writeInt(this.f20261c);
        parcel.writeInt(this.f20263e ? 1 : 0);
        int[] iArr = this.f20262d;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f20262d);
        }
    }
}
