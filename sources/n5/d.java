package n5;

import android.os.Bundle;
import androidx.lifecycle.k;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.tonyodev.fetch2.database.xo.vkdmqDzoxZk;
import cy.ppZw.ESQJm;
import j.g;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import na.ac;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o5.b f29768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f29769b;

    public d(o5.b impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f29768a = impl;
    }

    public final Bundle a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(key, "key");
        o5.b bVar = this.f29768a;
        if (!bVar.f31528g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle source = bVar.f31527f;
        if (source == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleC = source.containsKey(key) ? ac.c(source, key) : null;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(key, "key");
        source.remove(key);
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.isEmpty()) {
            bVar.f31527f = null;
        }
        return bundleC;
    }

    public final void d() {
        Intrinsics.checkNotNullParameter(k.class, "clazz");
        if (!this.f29768a.f31529h) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        g gVar = this.f29769b;
        if (gVar == null) {
            gVar = new g(this);
        }
        this.f29769b = gVar;
        try {
            k.class.getDeclaredConstructor(null);
            g gVar2 = this.f29769b;
            if (gVar2 != null) {
                String className = k.class.getName();
                Intrinsics.checkNotNullExpressionValue(className, "getName(...)");
                Intrinsics.checkNotNullParameter(className, "className");
                ((LinkedHashSet) gVar2.f24272b).add(className);
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }

    public final c b() {
        c cVar;
        Intrinsics.checkNotNullParameter("androidx.lifecycle.internal.SavedStateHandlesProvider", ESQJm.hMgGEvSwaWAivb);
        o5.b bVar = this.f29768a;
        Intrinsics.checkNotNullParameter("androidx.lifecycle.internal.SavedStateHandlesProvider", SubscriberAttributeKt.JSON_NAME_KEY);
        synchronized (bVar.f31524c) {
            Iterator it = bVar.f31525d.entrySet().iterator();
            do {
                cVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                c cVar2 = (c) entry.getValue();
                if (Intrinsics.areEqual(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    cVar = cVar2;
                }
            } while (cVar == null);
        }
        return cVar;
    }

    public final void c(String key, c provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        o5.b bVar = this.f29768a;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, vkdmqDzoxZk.iKUHesDKPvrmKG);
        synchronized (bVar.f31524c) {
            if (bVar.f31525d.containsKey(key)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            bVar.f31525d.put(key, provider);
        }
    }
}
