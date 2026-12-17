package va;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s extends q9.a implements Iterable {
    public static final Parcelable.Creator<s> CREATOR = new s1.c1(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f42843b;

    public s(Bundle bundle) {
        this.f42843b = bundle;
    }

    public final Object g(String str) {
        return this.f42843b.get(str);
    }

    public final Double h() {
        return Double.valueOf(this.f42843b.getDouble("value"));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ie.c(this);
    }

    public final String l() {
        return this.f42843b.getString("currency");
    }

    public final Bundle m() {
        return new Bundle(this.f42843b);
    }

    public final String toString() {
        return this.f42843b.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.a(parcel, 2, m());
        tf.n(iM, parcel);
    }
}
