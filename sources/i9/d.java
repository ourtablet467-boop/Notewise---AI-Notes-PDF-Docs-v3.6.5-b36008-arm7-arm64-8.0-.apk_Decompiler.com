package i9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends q9.a {
    public static final Parcelable.Creator<d> CREATOR = new g.i(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f23201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f23202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23203d;

    public d(String str, boolean z5, byte[] bArr) {
        if (z5) {
            e0.g(bArr);
            e0.g(str);
        }
        this.f23201b = z5;
        this.f23202c = bArr;
        this.f23203d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f23201b == dVar.f23201b && Arrays.equals(this.f23202c, dVar.f23202c) && Objects.equals(this.f23203d, dVar.f23203d);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f23202c) + (Objects.hash(Boolean.valueOf(this.f23201b), this.f23203d) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f23201b ? 1 : 0);
        tf.b(parcel, 2, this.f23202c);
        tf.h(parcel, 3, this.f23203d);
        tf.n(iM, parcel);
    }
}
