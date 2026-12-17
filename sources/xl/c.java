package xl;

import com.onesignal.common.j;
import com.onesignal.user.internal.i;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p40.p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private final zl.b _fallbackPushSub;
    private final List<zl.e> collection;

    /* JADX WARN: Multi-variable type inference failed */
    public c(List<? extends zl.e> collection, zl.b _fallbackPushSub) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(_fallbackPushSub, "_fallbackPushSub");
        this.collection = collection;
        this._fallbackPushSub = _fallbackPushSub;
    }

    public final zl.a getByEmail(String email) throws NoSuchAlgorithmException {
        Object next;
        String address;
        Intrinsics.checkNotNullParameter(email, "email");
        String strHash = j.INSTANCE.hash(email);
        Iterator<T> it = getEmails().iterator();
        do {
            if (it.hasNext()) {
                next = it.next();
                zl.e eVar = (zl.a) next;
                Intrinsics.checkNotNull(eVar, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
                address = ((i) eVar).getModel().getAddress();
                if (!Intrinsics.areEqual(address, email)) {
                }
            } else {
                next = null;
            }
            break;
        } while (!Intrinsics.areEqual(address, strHash));
        return (zl.a) next;
    }

    public final zl.d getBySMS(String sms) throws NoSuchAlgorithmException {
        Object next;
        String address;
        Intrinsics.checkNotNullParameter(sms, "sms");
        String strHash = j.INSTANCE.hash(sms);
        Iterator<T> it = getSmss().iterator();
        do {
            if (it.hasNext()) {
                next = it.next();
                zl.e eVar = (zl.d) next;
                Intrinsics.checkNotNull(eVar, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
                address = ((i) eVar).getModel().getAddress();
                if (!Intrinsics.areEqual(address, sms)) {
                }
            } else {
                next = null;
            }
            break;
        } while (!Intrinsics.areEqual(address, strHash));
        return (zl.d) next;
    }

    public final List<zl.e> getCollection() {
        return this.collection;
    }

    public final List<zl.a> getEmails() {
        List<zl.e> list = this.collection;
        ArrayList arrayList = new ArrayList();
        while (true) {
            for (Object obj : list) {
                if (obj instanceof zl.a) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
    }

    public final zl.b getPush() {
        List<zl.e> list = this.collection;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                Object next = it.next();
                if (next instanceof zl.b) {
                    arrayList.add(next);
                }
            }
        }
        zl.b bVar = (zl.b) p.y(arrayList);
        if (bVar == null) {
            bVar = this._fallbackPushSub;
        }
        return bVar;
    }

    public final List<zl.d> getSmss() {
        List<zl.e> list = this.collection;
        ArrayList arrayList = new ArrayList();
        while (true) {
            for (Object obj : list) {
                if (obj instanceof zl.d) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
    }
}
