package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import es.wMBu.UeRcSHE;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43431a;

    public y(int i11) {
        HashMap map = new HashMap();
        this.f43431a = map;
        map.put("anchor_view_id", Integer.valueOf(i11));
    }

    public final int a() {
        return ((Integer) this.f43431a.get("anchor_view_id")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y.class != obj.getClass()) {
            return false;
        }
        y yVar = (y) obj;
        HashMap map = this.f43431a;
        String str = UeRcSHE.ylkW;
        if (map.containsKey(str) == yVar.f43431a.containsKey(str) && a() == yVar.a()) {
            return true;
        }
        return false;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_tag_list_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43431a;
        if (map.containsKey("anchor_view_id")) {
            bundle.putInt("anchor_view_id", ((Integer) map.get("anchor_view_id")).intValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return ((a() + 31) * 31) + R.id.open_tag_list_dialog;
    }

    public final String toString() {
        return "OpenTagListDialog(actionId=2131363333){anchorViewId=" + a() + "}";
    }
}
