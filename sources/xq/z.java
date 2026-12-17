package xq;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f45559a = new HashMap();

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public static z a(Bundle bundle) {
        z zVar = new z();
        if (!df.f.t(bundle, z.class, "note_id")) {
            throw new IllegalArgumentException("Required argument \"note_id\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("note_id");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"note_id\" is marked as non-null but was passed a null value.");
        }
        HashMap map = zVar.f45559a;
        map.put("note_id", string);
        if (!bundle.containsKey("page_id")) {
            throw new IllegalArgumentException("Required argument \"page_id\" is missing and does not have an android:defaultValue");
        }
        map.put("page_id", bundle.getString("page_id"));
        if (!bundle.containsKey("search_keyword")) {
            throw new IllegalArgumentException("Required argument \"search_keyword\" is missing and does not have an android:defaultValue");
        }
        map.put("search_keyword", bundle.getString("search_keyword"));
        return zVar;
    }

    public final String b() {
        return (String) this.f45559a.get("note_id");
    }

    public final String c() {
        return (String) this.f45559a.get("page_id");
    }

    public final String d() {
        return (String) this.f45559a.get("search_keyword");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z.class != obj.getClass()) {
            return false;
        }
        z zVar = (z) obj;
        HashMap map = zVar.f45559a;
        HashMap map2 = this.f45559a;
        if (map2.containsKey("note_id") != map.containsKey("note_id")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(zVar.b())) {
                return false;
            }
            if (map2.containsKey("page_id") != map.containsKey("page_id")) {
                return false;
            }
            if (c() != null) {
                if (!c().equals(zVar.c())) {
                    return false;
                }
                if (map2.containsKey("search_keyword") != map.containsKey("search_keyword")) {
                    return false;
                }
                if (d() != null) {
                    if (!d().equals(zVar.d())) {
                        return false;
                    }
                    return true;
                }
                if (zVar.d() != null) {
                    return false;
                }
                return true;
            }
            if (zVar.c() != null) {
                return false;
            }
            if (map2.containsKey("search_keyword") != map.containsKey("search_keyword")) {
                return false;
            }
            if (d() != null) {
                if (!d().equals(zVar.d())) {
                    return false;
                }
                return true;
            }
            if (zVar.d() != null) {
                return false;
            }
            return true;
        }
        if (zVar.b() != null) {
            return false;
        }
        if (map2.containsKey("page_id") != map.containsKey("page_id")) {
            return false;
        }
        if (c() != null) {
            if (!c().equals(zVar.c())) {
                return false;
            }
            if (map2.containsKey("search_keyword") != map.containsKey("search_keyword")) {
                return false;
            }
            if (d() != null) {
                if (!d().equals(zVar.d())) {
                    return false;
                }
                return true;
            }
            if (zVar.d() != null) {
                return false;
            }
            return true;
        }
        if (zVar.c() != null) {
            return false;
        }
        if (map2.containsKey("search_keyword") != map.containsKey("search_keyword")) {
            return false;
        }
        if (d() != null) {
            if (!d().equals(zVar.d())) {
                return false;
            }
            return true;
        }
        if (zVar.d() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((((b() != null ? b().hashCode() : 0) + 31) * 31) + (c() != null ? c().hashCode() : 0)) * 31;
        if (d() != null) {
            iHashCode = d().hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    public final String toString() {
        return "NoteActivityArgs{noteId=" + b() + ", pageId=" + c() + ", searchKeyword=" + d() + "}";
    }
}
