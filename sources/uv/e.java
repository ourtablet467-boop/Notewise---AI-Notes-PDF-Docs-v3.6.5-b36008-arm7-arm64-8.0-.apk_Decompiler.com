package uv;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f41636a = new HashMap();

    public final int a() {
        return ((Integer) this.f41636a.get("anchor_view_id")).intValue();
    }

    public final String b() {
        return (String) this.f41636a.get("stable_anchor_view_tag");
    }

    public final int c() {
        return ((Integer) this.f41636a.get("tool_type")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        HashMap map = eVar.f41636a;
        HashMap map2 = this.f41636a;
        if (map2.containsKey("anchor_view_id") == map.containsKey("anchor_view_id") && a() == eVar.a() && map2.containsKey("stable_anchor_view_tag") == map.containsKey("stable_anchor_view_tag")) {
            if (b() == null) {
                if (eVar.b() != null) {
                    return false;
                }
                return map2.containsKey("tool_type") == map.containsKey("tool_type");
            }
            if (!b().equals(eVar.b())) {
                return false;
            }
            if (map2.containsKey("tool_type") == map.containsKey("tool_type") && c() == eVar.c()) {
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return c() + ((((a() + 31) * 31) + (b() != null ? b().hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "SketchToolDialogFragmentArgs{anchorViewId=" + a() + ", stableAnchorViewTag=" + b() + ", toolType=" + c() + "}";
    }
}
