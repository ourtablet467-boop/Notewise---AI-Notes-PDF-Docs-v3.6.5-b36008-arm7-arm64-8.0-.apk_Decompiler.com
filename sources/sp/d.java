package sp;

import android.os.Bundle;
import java.util.Arrays;
import java.util.HashMap;
import lr.JO.FNWFiOIt;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f39365a = new HashMap();

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public static d a(Bundle bundle) {
        d dVar = new d();
        if (!df.f.t(bundle, d.class, "note_ids")) {
            throw new IllegalArgumentException("Required argument \"note_ids\" is missing and does not have an android:defaultValue");
        }
        String[] stringArray = bundle.getStringArray("note_ids");
        if (stringArray == null) {
            throw new IllegalArgumentException("Argument \"note_ids\" is marked as non-null but was passed a null value.");
        }
        HashMap map = dVar.f39365a;
        map.put("note_ids", stringArray);
        if (!bundle.containsKey("folder_ids")) {
            throw new IllegalArgumentException("Required argument \"folder_ids\" is missing and does not have an android:defaultValue");
        }
        String[] stringArray2 = bundle.getStringArray("folder_ids");
        if (stringArray2 == null) {
            throw new IllegalArgumentException("Argument \"folder_ids\" is marked as non-null but was passed a null value.");
        }
        map.put("folder_ids", stringArray2);
        return dVar;
    }

    public final String[] b() {
        return (String[]) this.f39365a.get("folder_ids");
    }

    public final String[] c() {
        return (String[]) this.f39365a.get("note_ids");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        HashMap map = dVar.f39365a;
        HashMap map2 = this.f39365a;
        if (map2.containsKey("note_ids") != map.containsKey("note_ids")) {
            return false;
        }
        if (c() != null) {
            if (!c().equals(dVar.c())) {
                return false;
            }
            if (map2.containsKey("folder_ids") != map.containsKey("folder_ids")) {
                return false;
            }
            if (b() != null) {
                if (!b().equals(dVar.b())) {
                    return false;
                }
                return true;
            }
            if (dVar.b() != null) {
                return false;
            }
            return true;
        }
        if (dVar.c() != null) {
            return false;
        }
        if (map2.containsKey("folder_ids") != map.containsKey("folder_ids")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(dVar.b())) {
                return false;
            }
            return true;
        }
        if (dVar.b() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(b()) + ((Arrays.hashCode(c()) + 31) * 31);
    }

    public final String toString() {
        return "BulkExportDialogFragmentArgs{noteIds=" + c() + FNWFiOIt.qdw + b() + "}";
    }
}
