package hc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import c1.b;
import w.k;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new bc.b(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f22196d;

    public a(Parcelable parcelable) {
        super(parcelable);
        this.f22196d = new k(0);
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f22196d + "}";
    }

    @Override // c1.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        k kVar = this.f22196d;
        int i12 = kVar.f43706d;
        parcel.writeInt(i12);
        String[] strArr = new String[i12];
        Bundle[] bundleArr = new Bundle[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            strArr[i13] = (String) kVar.g(i13);
            bundleArr[i13] = (Bundle) kVar.k(i13);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i11 = parcel.readInt();
        String[] strArr = new String[i11];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i11];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f22196d = new k(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            this.f22196d.put(strArr[i12], bundleArr[i12]);
        }
    }
}
