package lb;

import a2.b;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import g.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends View.BaseSavedState {
    public static final Parcelable.Creator<a> CREATOR = new i(27);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27626b;

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("MaterialCheckBox.SavedState{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" CheckedState=");
        int i11 = this.f27626b;
        if (i11 != 1) {
            str = i11 != 2 ? "unchecked" : "indeterminate";
        } else {
            str = "checked";
        }
        return b.k(sb2, str, "}");
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeValue(Integer.valueOf(this.f27626b));
    }
}
