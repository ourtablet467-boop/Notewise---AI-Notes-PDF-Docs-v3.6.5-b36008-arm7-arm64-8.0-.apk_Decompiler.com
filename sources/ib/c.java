package ib;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends c1.b {
    public static final Parcelable.Creator<c> CREATOR = new bc.b(9);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23280d;

    public c(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            c.class.getClassLoader();
        }
        boolean z5 = true;
        if (parcel.readInt() != 1) {
            z5 = false;
        }
        this.f23280d = z5;
    }

    @Override // c1.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f23280d ? 1 : 0);
    }
}
