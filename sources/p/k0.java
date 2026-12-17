package p;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends View.BaseSavedState {
    public static final Parcelable.Creator<k0> CREATOR = new n9.r(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33849b;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeByte(this.f33849b ? (byte) 1 : (byte) 0);
    }
}
