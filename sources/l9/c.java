package l9;

import android.os.Parcel;
import android.os.Parcelable;
import g.i;
import java.util.ArrayList;
import java.util.Collections;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends q9.a {
    public static final Parcelable.Creator<c> CREATOR = new i(24);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f27254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27255c;

    public c(ArrayList arrayList, boolean z5) {
        int i11 = 0;
        if (z5) {
            boolean z11 = true;
            if (arrayList != null && !arrayList.isEmpty()) {
                z11 = false;
            }
            e0.i("retrieveAll was set to true but other constraint(s) was also provided: keys", z11);
        }
        this.f27255c = z5;
        this.f27254b = new ArrayList();
        if (arrayList != null) {
            int size = arrayList.size();
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                String str = (String) obj;
                e0.e(str, "Element in keys cannot be null or empty");
                this.f27254b.add(str);
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.i(parcel, 1, Collections.unmodifiableList(this.f27254b));
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f27255c ? 1 : 0);
        tf.n(iM, parcel);
    }
}
