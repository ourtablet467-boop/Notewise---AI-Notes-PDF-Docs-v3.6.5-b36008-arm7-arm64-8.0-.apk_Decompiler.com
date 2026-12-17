package c60;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p40.s;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f4101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f4103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f4104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f4105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f4106g;

    public a(String serialName) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f4100a = serialName;
        this.f4101b = s.f34277b;
        this.f4102c = new ArrayList();
        this.f4103d = new HashSet();
        this.f4104e = new ArrayList();
        this.f4105f = new ArrayList();
        this.f4106g = new ArrayList();
    }

    public static void a(a aVar, String elementName, f descriptor) {
        aVar.getClass();
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        s annotations = s.f34277b;
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        if (!aVar.f4103d.add(elementName)) {
            StringBuilder sbO = df.f.o("Element with name '", elementName, "' is already registered in ");
            sbO.append(aVar.f4100a);
            throw new IllegalArgumentException(sbO.toString().toString());
        }
        aVar.f4102c.add(elementName);
        aVar.f4104e.add(descriptor);
        aVar.f4105f.add(annotations);
        aVar.f4106g.add(false);
    }
}
