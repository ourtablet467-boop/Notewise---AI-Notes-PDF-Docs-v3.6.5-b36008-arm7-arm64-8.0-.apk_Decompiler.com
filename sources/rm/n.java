package rm;

import android.os.Parcel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends g {
    public static final m CREATOR = new m();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f38325d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(LinkedHashMap mutableData) {
        super(mutableData);
        Intrinsics.checkNotNullParameter(mutableData, "mutableData");
        this.f38325d = mutableData;
    }

    @Override // rm.g, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // rm.g
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(n.class, obj != null ? obj.getClass() : null) || !super.equals(obj)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.tonyodev.fetch2core.MutableExtras");
        return Intrinsics.areEqual(this.f38325d, ((n) obj).f38325d);
    }

    @Override // rm.g
    public final int hashCode() {
        return this.f38325d.hashCode() + (this.f38313b.hashCode() * 31);
    }

    @Override // rm.g
    public final String toString() {
        return a();
    }

    @Override // rm.g, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(new HashMap(this.f38325d));
    }
}
