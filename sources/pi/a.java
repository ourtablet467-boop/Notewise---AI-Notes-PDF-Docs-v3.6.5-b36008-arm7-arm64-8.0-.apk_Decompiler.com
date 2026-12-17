package pi;

import com.onesignal.common.IVU.hoJsJDhUUYm;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p40.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements ri.a {
    public static final C0123a Companion = new C0123a(null);
    public static final String ID = "IamFetchReadyCondition";
    private final String key;

    /* JADX INFO: renamed from: pi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class C0123a {
        public /* synthetic */ C0123a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0123a() {
        }
    }

    public a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
    }

    @Override // ri.a
    public String getId() {
        return ID;
    }

    @Override // ri.a
    public boolean isMet(Map<String, ? extends Map<ri.b, b>> indexedTokens) {
        Intrinsics.checkNotNullParameter(indexedTokens, "indexedTokens");
        Map<ri.b, b> map = indexedTokens.get(this.key);
        if (map != null && map.get(qi.a.USER) != null) {
            return true;
        }
        return false;
    }

    @Override // ri.a
    public b getRywData(Map<String, ? extends Map<ri.b, b>> indexedTokens) {
        Intrinsics.checkNotNullParameter(indexedTokens, "indexedTokens");
        Map<ri.b, b> map = indexedTokens.get(this.key);
        Object next = null;
        if (map == null) {
            return null;
        }
        b[] bVarArr = {map.get(qi.a.USER), map.get(qi.a.SUBSCRIPTION)};
        Intrinsics.checkNotNullParameter(bVarArr, hoJsJDhUUYm.oTlbbDgxvSf);
        Iterator it = i.p(bVarArr).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                String rywToken = ((b) next).getRywToken();
                if (rywToken == null) {
                    rywToken = "";
                }
                do {
                    Object next2 = it.next();
                    String rywToken2 = ((b) next2).getRywToken();
                    if (rywToken2 == null) {
                        rywToken2 = "";
                    }
                    if (rywToken.compareTo(rywToken2) < 0) {
                        next = next2;
                        rywToken = rywToken2;
                    }
                } while (it.hasNext());
            }
        }
        return (b) next;
    }
}
