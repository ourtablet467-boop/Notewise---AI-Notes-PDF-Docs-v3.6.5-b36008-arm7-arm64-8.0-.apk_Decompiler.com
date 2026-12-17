package xb;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends c1.b {
    public static final Parcelable.Creator<o> CREATOR = new bc.b(15);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f45207d;

    public o(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f45207d = parcel.readBundle(classLoader == null ? o.class.getClassLoader() : classLoader);
    }

    @Override // c1.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeBundle(this.f45207d);
    }
}
