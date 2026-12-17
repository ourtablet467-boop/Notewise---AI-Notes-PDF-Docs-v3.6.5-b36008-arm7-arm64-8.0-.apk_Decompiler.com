package va;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.j6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends j6 implements d0 {
    @Override // va.d0
    public final void E(List list) {
        Parcel parcelM = M();
        parcelM.writeTypedList(list);
        P(parcelM);
    }
}
