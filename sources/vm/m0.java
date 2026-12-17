package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43409a;

    public m0(int i11) {
        HashMap map = new HashMap();
        this.f43409a = map;
        map.put("anchor_view_id", Integer.valueOf(i11));
    }

    public final int a() {
        return ((Integer) this.f43409a.get("anchor_view_id")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m0.class != obj.getClass()) {
            return false;
        }
        m0 m0Var = (m0) obj;
        if (this.f43409a.containsKey("anchor_view_id") == m0Var.f43409a.containsKey("anchor_view_id") && a() == m0Var.a()) {
            return true;
        }
        return false;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_note_context_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43409a;
        if (map.containsKey("anchor_view_id")) {
            bundle.putInt("anchor_view_id", ((Integer) map.get("anchor_view_id")).intValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return ((a() + 31) * 31) + R.id.open_note_context_dialog;
    }

    public final String toString() {
        return "OpenNoteContextDialog(actionId=2131363287){anchorViewId=" + a() + "}";
    }
}
