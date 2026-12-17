package jc;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends c1.b {
    public static final Parcelable.Creator<a0> CREATOR = new bc.b(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f24979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24980e;

    public a0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f24979d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        boolean z5 = true;
        if (parcel.readInt() != 1) {
            z5 = false;
        }
        this.f24980e = z5;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f24979d) + "}";
    }

    @Override // c1.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        TextUtils.writeToParcel(this.f24979d, parcel, i11);
        parcel.writeInt(this.f24980e ? 1 : 0);
    }
}
