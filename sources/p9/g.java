package p9;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends q9.a {
    public static final Parcelable.Creator<g> CREATOR = new n9.r(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34484c;

    public g(int i11, String str) {
        this.f34483b = i11;
        this.f34484c = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return gVar.f34483b == this.f34483b && e0.k(gVar.f34484c, this.f34484c);
    }

    public final int hashCode() {
        return this.f34483b;
    }

    public final String toString() {
        int i11 = this.f34483b;
        int length = String.valueOf(i11).length();
        String str = this.f34484c;
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(str).length());
        sb2.append(i11);
        sb2.append(":");
        sb2.append(str);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f34483b);
        tf.h(parcel, 2, this.f34484c);
        tf.n(iM, parcel);
    }
}
