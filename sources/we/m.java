package we;

import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f44224c = new m(Collections.EMPTY_LIST);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static m m(String str) {
        if (str.contains("//")) {
            throw new IllegalArgumentException(df.f.l("Invalid path (", str, "). Paths must not contain // in them."));
        }
        String[] strArrSplit = str.split(AgentHeaderCreator.AGENT_DIVIDER);
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            if (!str2.isEmpty()) {
                arrayList.add(str2);
            }
        }
        return new m(arrayList);
    }

    @Override // we.e
    public final String c() {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (true) {
            List list = this.f44200b;
            if (i11 >= list.size()) {
                return sb2.toString();
            }
            if (i11 > 0) {
                sb2.append(AgentHeaderCreator.AGENT_DIVIDER);
            }
            sb2.append((String) list.get(i11));
            i11++;
        }
    }

    @Override // we.e
    public final e e(List list) {
        return new m(list);
    }
}
