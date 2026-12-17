package is;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f24088a = new HashMap();

    public final int a() {
        return ((Integer) this.f24088a.get("anchor_view_id")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f24088a.containsKey("anchor_view_id") == bVar.f24088a.containsKey("anchor_view_id") && a() == bVar.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return a() + 31;
    }

    public final String toString() {
        return "NoteQuickSwitchDialogFragmentArgs{anchorViewId=" + a() + "}";
    }
}
