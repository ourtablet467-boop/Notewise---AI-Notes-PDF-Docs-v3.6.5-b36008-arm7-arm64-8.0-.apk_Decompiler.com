package f9;

import android.os.Parcel;
import android.os.Parcelable;
import cy.ppZw.ESQJm;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new android.support.v4.media.a(27);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19159c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f19158b);
        parcel.writeInt(this.f19159c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SavedState{mAnchorPosition=");
        sb2.append(this.f19158b);
        sb2.append(ESQJm.xZryadsG);
        return k2.a.X(sb2, this.f19159c, '}');
    }
}
