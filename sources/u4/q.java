package u4;

import androidx.lifecycle.g1;
import androidx.lifecycle.l1;
import com.huawei.hms.network.embedded.c4;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import na.tc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q extends g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f40928b = new LinkedHashMap();

    @Override // androidx.lifecycle.g1
    public final void onCleared() {
        LinkedHashMap linkedHashMap = this.f40928b;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((l1) it.next()).a();
        }
        linkedHashMap.clear();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NavControllerViewModel{");
        int iIdentityHashCode = System.identityHashCode(this);
        na.t0.a(16);
        sb2.append(tc.a(16, ((long) iIdentityHashCode) & 4294967295L));
        sb2.append("} ViewModelStores (");
        Iterator it = this.f40928b.keySet().iterator();
        while (true) {
            while (true) {
                if (!it.hasNext()) {
                    sb2.append(c4.f11940l);
                    String string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
                sb2.append((String) it.next());
                if (it.hasNext()) {
                    sb2.append(", ");
                }
            }
        }
    }
}
