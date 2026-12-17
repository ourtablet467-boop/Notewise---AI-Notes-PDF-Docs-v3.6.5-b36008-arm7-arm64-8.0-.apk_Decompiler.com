package na;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class xc {
    public static boolean a(com.google.android.gms.internal.mlkit_vision_digital_ink.h5 h5Var, Collection collection) {
        collection.getClass();
        if (collection instanceof oa.l) {
            collection = ((oa.l) collection).zza();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= h5Var.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= h5Var.remove(it.next());
            }
            return zRemove;
        }
        Iterator<E> it2 = h5Var.iterator();
        while (true) {
            while (it2.hasNext()) {
                if (collection.contains(it2.next())) {
                    it2.remove();
                    zRemove = true;
                }
            }
            return zRemove;
        }
    }
}
