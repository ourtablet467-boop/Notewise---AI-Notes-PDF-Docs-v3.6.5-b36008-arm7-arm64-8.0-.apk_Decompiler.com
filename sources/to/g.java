package to;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f40468a = new HashMap();

    public final int a() {
        return ((Integer) this.f40468a.get("setup_mode")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f40468a.containsKey("setup_mode") == gVar.f40468a.containsKey("setup_mode") && a() == gVar.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return a() + 31;
    }

    public final String toString() {
        return "FeatureSetupDialogFragmentArgs{setupMode=" + a() + "}";
    }
}
