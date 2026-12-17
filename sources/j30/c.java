package j30;

import ae.r;
import hp.c1;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import w20.l;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f24686c = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f24687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f24688b;

    public c(List list, r rVar) {
        new l(f24686c);
        this.f24687a = list;
        List list2 = (List) list.stream().map(new c1(21)).collect(Collectors.toList());
        this.f24688b = list2;
        if (list2.size() == 0) {
            throw new IllegalStateException("Callback with no instruments is not allowed");
        }
        list.stream().flatMap(new c1(22)).findAny().isPresent();
    }

    public final String toString() {
        return "CallbackRegistration{instrumentDescriptors=" + this.f24688b + "}";
    }
}
