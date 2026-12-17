package ey;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f18689a = new HashMap();

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static l a(Bundle bundle) {
        l lVar = new l();
        if (!df.f.t(bundle, l.class, "params")) {
            throw new IllegalArgumentException("Required argument \"params\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("params");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"params\" is marked as non-null but was passed a null value.");
        }
        lVar.f18689a.put("params", string);
        return lVar;
    }

    public final String b() {
        return (String) this.f18689a.get("params");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f18689a.containsKey("params") != lVar.f18689a.containsKey("params")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(lVar.b())) {
                return false;
            }
            return true;
        }
        if (lVar.b() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + (b() != null ? b().hashCode() : 0);
    }

    public final String toString() {
        return "UnlockPremiumFeatureDialogFragmentArgs{params=" + b() + "}";
    }
}
