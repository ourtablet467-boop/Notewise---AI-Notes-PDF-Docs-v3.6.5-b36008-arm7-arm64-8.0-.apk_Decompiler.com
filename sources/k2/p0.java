package k2;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements Comparable, Parcelable {
    public static final Parcelable.Creator<p0> CREATOR = new m(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25569d;

    static {
        n2.d0.F(0);
        n2.d0.F(1);
        n2.d0.F(2);
    }

    public p0() {
        this.f25567b = -1;
        this.f25568c = -1;
        this.f25569d = -1;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        p0 p0Var = (p0) obj;
        int i11 = this.f25567b - p0Var.f25567b;
        if (i11 == 0 && (i11 = this.f25568c - p0Var.f25568c) == 0) {
            i11 = this.f25569d - p0Var.f25569d;
        }
        return i11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p0.class == obj.getClass()) {
            p0 p0Var = (p0) obj;
            if (this.f25567b == p0Var.f25567b && this.f25568c == p0Var.f25568c && this.f25569d == p0Var.f25569d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f25567b * 31) + this.f25568c) * 31) + this.f25569d;
    }

    public final String toString() {
        return this.f25567b + "." + this.f25568c + "." + this.f25569d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f25567b);
        parcel.writeInt(this.f25568c);
        parcel.writeInt(this.f25569d);
    }

    public p0(Parcel parcel) {
        this.f25567b = parcel.readInt();
        this.f25568c = parcel.readInt();
        this.f25569d = parcel.readInt();
    }
}
