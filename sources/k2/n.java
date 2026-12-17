package k2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Parcelable {
    public static final Parcelable.Creator<n> CREATOR = new m(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UUID f25550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f25552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f25553f;

    public n(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.f25550c = uuid;
        this.f25551d = str;
        str2.getClass();
        this.f25552e = i0.o(str2);
        this.f25553f = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        n nVar = (n) obj;
        return Objects.equals(this.f25551d, nVar.f25551d) && Objects.equals(this.f25552e, nVar.f25552e) && Objects.equals(this.f25550c, nVar.f25550c) && Arrays.equals(this.f25553f, nVar.f25553f);
    }

    public final int hashCode() {
        if (this.f25549b == 0) {
            int iHashCode = this.f25550c.hashCode() * 31;
            String str = this.f25551d;
            this.f25549b = Arrays.hashCode(this.f25553f) + a.T((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f25552e);
        }
        return this.f25549b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        UUID uuid = this.f25550c;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f25551d);
        parcel.writeString(this.f25552e);
        parcel.writeByteArray(this.f25553f);
    }

    public n(Parcel parcel) {
        this.f25550c = new UUID(parcel.readLong(), parcel.readLong());
        this.f25551d = parcel.readString();
        String string = parcel.readString();
        String str = n2.d0.f29648a;
        this.f25552e = string;
        this.f25553f = parcel.createByteArray();
    }
}
