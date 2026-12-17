package hh;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import g.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new i(6);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f22237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22238c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public e(Uri uri, int i11) {
        if (uri == null) {
            throw new NullPointerException("Null uri");
        }
        this.f22237b = uri;
        this.f22238c = i11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f22237b.equals(eVar.f22237b) && this.f22238c == eVar.f22238c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f22237b.hashCode() ^ 1000003) * 1000003) ^ this.f22238c;
    }

    public final String toString() {
        String string = this.f22237b.toString();
        int length = string.length();
        int i11 = this.f22238c;
        StringBuilder sb2 = new StringBuilder(length + 20 + String.valueOf(i11).length() + 1);
        sb2.append("Pdf{uri=");
        sb2.append(string);
        sb2.append(", pageCount=");
        sb2.append(i11);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f22237b, i11);
        parcel.writeInt(this.f22238c);
    }
}
