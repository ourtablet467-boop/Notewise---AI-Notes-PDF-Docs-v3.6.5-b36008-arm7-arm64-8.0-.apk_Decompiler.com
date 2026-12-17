package hp;

import android.os.Bundle;
import com.yygg.note.app.R;
import gt.ZllD.AZrwAcPg;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f22462a;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public v(String[] strArr, String[] strArr2) {
        HashMap map = new HashMap();
        this.f22462a = map;
        if (strArr == null) {
            throw new IllegalArgumentException("Argument \"note_ids\" is marked as non-null but was passed a null value.");
        }
        map.put("note_ids", strArr);
        if (strArr2 == null) {
            throw new IllegalArgumentException("Argument \"folder_ids\" is marked as non-null but was passed a null value.");
        }
        map.put("folder_ids", strArr2);
    }

    public final String[] a() {
        return (String[]) this.f22462a.get("folder_ids");
    }

    public final String[] b() {
        return (String[]) this.f22462a.get("note_ids");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    public final boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj == null || v.class != obj.getClass()) {
            return false;
        }
        v vVar = (v) obj;
        HashMap map = vVar.f22462a;
        HashMap map2 = this.f22462a;
        if (map2.containsKey("note_ids") != map.containsKey("note_ids")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(vVar.b())) {
                return false;
            }
            str = AZrwAcPg.ZOXIZzz;
            if (map2.containsKey(str) != map.containsKey(str)) {
                return false;
            }
            if (a() != null) {
                if (!a().equals(vVar.a())) {
                    return false;
                }
                return true;
            }
            if (vVar.a() != null) {
                return false;
            }
            return true;
        }
        if (vVar.b() != null) {
            return false;
        }
        str = AZrwAcPg.ZOXIZzz;
        if (map2.containsKey(str) != map.containsKey(str)) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(vVar.a())) {
                return false;
            }
            return true;
        }
        if (vVar.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.home_to_bulk_export_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f22462a;
        if (map.containsKey("note_ids")) {
            bundle.putStringArray("note_ids", (String[]) map.get("note_ids"));
        }
        if (map.containsKey("folder_ids")) {
            bundle.putStringArray("folder_ids", (String[]) map.get("folder_ids"));
        }
        return bundle;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(a()) + ((Arrays.hashCode(b()) + 31) * 31)) * 31) + R.id.home_to_bulk_export_dialog;
    }

    public final String toString() {
        return "HomeToBulkExportDialog(actionId=2131362743){noteIds=" + b() + ", folderIds=" + a() + "}";
    }
}
