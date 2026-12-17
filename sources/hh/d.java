package hh;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import g.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new i(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f22235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22236c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public d(Uri uri, String str) {
        if (uri == null) {
            throw new NullPointerException("Null imageUri");
        }
        this.f22235b = uri;
        this.f22236c = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = dVar.f22236c;
            if (this.f22235b.equals(dVar.f22235b)) {
                String str2 = this.f22236c;
                if (str2 == null) {
                    if (str == null) {
                    }
                } else if (!str2.equals(str)) {
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f22235b.hashCode() ^ 1000003;
        String str = this.f22236c;
        return (iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String string = this.f22235b.toString();
        int length = string.length();
        String str = this.f22236c;
        StringBuilder sb2 = new StringBuilder(length + 34 + String.valueOf(str).length() + 1);
        a2.b.q(sb2, "Page{imageUri=", string, ", originalImageHash=", str);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f22235b, i11);
        String str = this.f22236c;
        if (str == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str);
        }
    }
}
