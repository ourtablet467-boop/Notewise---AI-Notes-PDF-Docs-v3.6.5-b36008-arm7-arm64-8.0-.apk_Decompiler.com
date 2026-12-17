package ma;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l1 implements b1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l1 f28798c = new l1(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile l1 f28799d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28800b;

    public /* synthetic */ l1(int i11) {
        this.f28800b = i11;
    }

    @Override // ma.b1
    public Object zza() {
        switch (this.f28800b) {
            case 1:
                return new a1(true);
            case 2:
                return new LinkedHashMap();
            case 3:
                return new TreeMap();
            case 4:
                return new ConcurrentHashMap();
            case 5:
                return new ConcurrentSkipListMap();
            case 6:
                return new ArrayList();
            case 7:
                return new LinkedHashSet();
            case 8:
                return new TreeSet();
            default:
                return new ArrayDeque();
        }
    }
}
