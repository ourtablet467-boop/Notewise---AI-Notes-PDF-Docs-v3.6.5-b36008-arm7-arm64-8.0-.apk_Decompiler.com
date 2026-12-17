package na;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class jg {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            rc.r rVar = (rc.r) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", rVar.f38023a);
            bundle.putLong("event_timestamp", rVar.f38024b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
