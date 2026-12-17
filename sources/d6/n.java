package d6;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n extends View.BaseSavedState {
    public static final Parcelable.Creator<n> CREATOR = new bc.b(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f16590d;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f16588b);
        parcel.writeInt(this.f16589c);
        parcel.writeParcelable(this.f16590d, i11);
    }
}
