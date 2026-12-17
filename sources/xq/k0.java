package xq;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f45402a;

    public k0(int i11, String str, int i12) {
        HashMap map = new HashMap();
        this.f45402a = map;
        map.put("anchor_view_id", Integer.valueOf(i11));
        map.put("stable_anchor_view_tag", str);
        map.put("tool_type", Integer.valueOf(i12));
    }

    public final int a() {
        return ((Integer) this.f45402a.get("anchor_view_id")).intValue();
    }

    public final String b() {
        return (String) this.f45402a.get("stable_anchor_view_tag");
    }

    public final int c() {
        return ((Integer) this.f45402a.get("tool_type")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k0.class != obj.getClass()) {
            return false;
        }
        k0 k0Var = (k0) obj;
        HashMap map = k0Var.f45402a;
        HashMap map2 = this.f45402a;
        if (map2.containsKey("anchor_view_id") == map.containsKey("anchor_view_id") && a() == k0Var.a() && map2.containsKey("stable_anchor_view_tag") == map.containsKey("stable_anchor_view_tag")) {
            if (b() == null) {
                if (k0Var.b() != null) {
                    return false;
                }
                return map2.containsKey("tool_type") == map.containsKey("tool_type");
            }
            if (!b().equals(k0Var.b())) {
                return false;
            }
            if (map2.containsKey("tool_type") == map.containsKey("tool_type") && c() == k0Var.c()) {
            }
            return false;
        }
        return false;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.note_open_tool_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f45402a;
        if (map.containsKey("anchor_view_id")) {
            bundle.putInt("anchor_view_id", ((Integer) map.get("anchor_view_id")).intValue());
        }
        if (map.containsKey("stable_anchor_view_tag")) {
            bundle.putString("stable_anchor_view_tag", (String) map.get("stable_anchor_view_tag"));
        }
        if (map.containsKey("tool_type")) {
            bundle.putInt("tool_type", ((Integer) map.get("tool_type")).intValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return ((c() + ((((a() + 31) * 31) + (b() != null ? b().hashCode() : 0)) * 31)) * 31) + R.id.note_open_tool_dialog;
    }

    public final String toString() {
        return "NoteOpenToolDialog(actionId=2131363163){anchorViewId=" + a() + ", stableAnchorViewTag=" + b() + ", toolType=" + c() + "}";
    }
}
