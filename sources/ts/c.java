package ts;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f40513a = new HashMap();

    public final int a() {
        return ((Integer) this.f40513a.get("anchor_view_id")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f40513a.containsKey("anchor_view_id") == cVar.f40513a.containsKey("anchor_view_id") && a() == cVar.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return a() + 31;
    }

    public final String toString() {
        return "NoteAddContentDialogFragmentArgs{anchorViewId=" + a() + "}";
    }
}
