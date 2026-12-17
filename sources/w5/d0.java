package w5;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f43870b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43869a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f43871c = new ArrayList();

    public d0(View view) {
        this.f43870b = view;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d0) {
            d0 d0Var = (d0) obj;
            if (this.f43870b == d0Var.f43870b && this.f43869a.equals(d0Var.f43869a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f43869a.hashCode() + (this.f43870b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbD = z.d.d("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbD.append(this.f43870b);
        sbD.append("\n");
        String strC = xt.c.c(sbD.toString(), "    values:");
        HashMap map = this.f43869a;
        for (String str : map.keySet()) {
            strC = strC + "    " + str + ": " + map.get(str) + "\n";
        }
        return strC;
    }
}
