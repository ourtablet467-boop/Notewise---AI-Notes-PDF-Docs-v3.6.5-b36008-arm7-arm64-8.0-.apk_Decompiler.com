package k8;

import com.google.android.gms.internal.measurement.oc;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f25985a;

    @Override // k8.e
    public final boolean a(x0 x0Var) {
        Iterator it = this.f25985a.iterator();
        while (it.hasNext()) {
            if (oc.i((n) it.next(), x0Var)) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return "not(" + this.f25985a + ")";
    }
}
