package va;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o3 extends q9.a {
    public static final Parcelable.Creator<o3> CREATOR = new s1.c1(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f42771b;

    public o3(ArrayList arrayList) {
        this.f42771b = arrayList;
    }

    public static o3 g(m2... m2VarArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(m2VarArr[0].f42727b));
        return new o3(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        List list = this.f42771b;
        if (list != null) {
            int iM2 = tf.m(1, parcel);
            int size = list.size();
            parcel.writeInt(size);
            for (int i12 = 0; i12 < size; i12++) {
                parcel.writeInt(((Integer) list.get(i12)).intValue());
            }
            tf.n(iM2, parcel);
        }
        tf.n(iM, parcel);
    }
}
