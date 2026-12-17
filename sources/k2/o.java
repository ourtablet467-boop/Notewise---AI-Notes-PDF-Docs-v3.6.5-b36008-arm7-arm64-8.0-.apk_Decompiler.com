package k2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Comparator, Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new m(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n[] f25563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25566e;

    public o(String str, ArrayList arrayList) {
        this(str, false, (n[]) arrayList.toArray(new n[0]));
    }

    public final o a(String str) {
        return Objects.equals(this.f25565d, str) ? this : new o(str, false, this.f25563b);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        n nVar = (n) obj;
        n nVar2 = (n) obj2;
        UUID uuid = i.f25524a;
        if (uuid.equals(nVar.f25550c)) {
            return uuid.equals(nVar2.f25550c) ? 0 : 1;
        }
        return nVar.f25550c.compareTo(nVar2.f25550c);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (Objects.equals(this.f25565d, oVar.f25565d) && Arrays.equals(this.f25563b, oVar.f25563b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f25564c == 0) {
            String str = this.f25565d;
            this.f25564c = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f25563b);
        }
        return this.f25564c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f25565d);
        parcel.writeTypedArray(this.f25563b, 0);
    }

    public o(String str, boolean z5, n... nVarArr) {
        this.f25565d = str;
        nVarArr = z5 ? (n[]) nVarArr.clone() : nVarArr;
        this.f25563b = nVarArr;
        this.f25566e = nVarArr.length;
        Arrays.sort(nVarArr, this);
    }

    public o(Parcel parcel) {
        this.f25565d = parcel.readString();
        n[] nVarArr = (n[]) parcel.createTypedArray(n.CREATOR);
        String str = n2.d0.f29648a;
        this.f25563b = nVarArr;
        this.f25566e = nVarArr.length;
    }
}
