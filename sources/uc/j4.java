package uc;

import java.io.Serializable;
import java.util.Map;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class j4 extends x implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SortedMap f41227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b5 f41228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient i4 f41229e;

    public j4(SortedMap sortedMap, b5 b5Var) {
        this.f41227c = sortedMap;
        this.f41228d = b5Var;
    }

    public final Object b(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        SortedMap sortedMap = this.f41227c;
        Map map = (Map) sortedMap.get(obj);
        if (map == null) {
            map = (Map) this.f41228d.get();
            sortedMap.put(obj, map);
        }
        return map.put(obj2, obj3);
    }

    public Map c(Object obj) {
        return new l4(this, obj);
    }

    @Override // uc.x
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public SortedMap a() {
        i4 i4Var = this.f41229e;
        if (i4Var == null) {
            i4Var = new i4(this);
            this.f41229e = i4Var;
        }
        return i4Var;
    }
}
