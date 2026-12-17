package h00;

import com.google.common.base.VerifyException;
import gt.ZllD.AZrwAcPg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w4 implements b5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f00.a f21467a = new f00.a("io.grpc.internal.GrpcAttributes.securityLevel");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f00.a f21468b = new f00.a("io.grpc.internal.GrpcAttributes.clientEagAttrs");

    public static z1 n() {
        return t3.f21428f == null ? new t3() : new c7.d(20);
    }

    public static Set o(String str, Map map) {
        f00.j1 j1VarValueOf;
        List listC = u1.c(str, map);
        if (listC == null) {
            return null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(f00.j1.class);
        for (Object obj : listC) {
            if (obj instanceof Double) {
                Double d11 = (Double) obj;
                int iIntValue = d11.intValue();
                tc.b.z(obj, "Status code %s is not integral", ((double) iIntValue) == d11.doubleValue());
                j1VarValueOf = f00.k1.c(iIntValue).f18825a;
                tc.b.z(obj, "Status code %s is not valid", j1VarValueOf.f18809b == d11.intValue());
            } else {
                if (!(obj instanceof String)) {
                    throw new VerifyException("Can not convert status code " + obj + " to Status.Code, because its type is " + obj.getClass());
                }
                try {
                    j1VarValueOf = f00.j1.valueOf((String) obj);
                } catch (IllegalArgumentException e10) {
                    throw new VerifyException("Status code " + obj + " is not valid", e10);
                }
            }
            enumSetNoneOf.add(j1VarValueOf);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }

    public static f00.b1 t(List list, f00.o0 o0Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u4 u4Var = (u4) it.next();
            String str = u4Var.f21443a;
            f00.n0 n0VarB = o0Var.b(str);
            if (n0VarB != null) {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(w4.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                f00.b1 b1VarC = n0VarB.c(u4Var.f21444b);
                return b1VarC.f18742a != null ? b1VarC : new f00.b1(new v4(n0VarB, b1VarC.f18743b));
            }
            arrayList.add(str);
        }
        return new f00.b1(f00.k1.f18816g.g("None of " + arrayList + " specified by Service Config are available."));
    }

    public static List u(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            if (map.size() != 1) {
                throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
            }
            String str = (String) ((Map.Entry) map.entrySet().iterator().next()).getKey();
            arrayList.add(new u4(str, u1.g(str, map)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // h00.b5
    public void c(f00.j jVar) {
        ((b) this).f20936d.c(jVar);
    }

    @Override // h00.b5
    public void flush() {
        x0 x0Var = ((b) this).f20936d;
        if (x0Var.isClosed()) {
            return;
        }
        x0Var.flush();
    }

    @Override // h00.b5
    public void g(int i11) {
        i00.i iVar = ((i00.j) this).f22807n;
        iVar.getClass();
        p30.b.b();
        com.google.android.gms.common.api.internal.g0 g0Var = new com.google.android.gms.common.api.internal.g0(i11, 4, iVar);
        synchronized (iVar.f22799w) {
            g0Var.run();
        }
    }

    @Override // h00.b5
    public void k(m00.a aVar) {
        try {
            if (!((b) this).f20936d.isClosed()) {
                ((b) this).f20936d.d(aVar);
            }
        } finally {
            b1.b(aVar);
        }
    }

    @Override // h00.b5
    public void m() {
        i00.i iVar = ((i00.j) this).f22807n;
        z2 z2Var = iVar.f20910d;
        z2Var.f21502b = iVar;
        iVar.f20907a = z2Var;
    }

    public abstract int q();

    public abstract boolean r(t4 t4Var);

    public abstract void s(t4 t4Var);

    public static List p(Map map) {
        String strH;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            List listC = u1.c("loadBalancingConfig", map);
            if (listC == null) {
                listC = null;
            } else {
                u1.a(listC);
            }
            arrayList.addAll(listC);
        }
        if (arrayList.isEmpty() && (strH = u1.h(AZrwAcPg.xcSLIzLk, map)) != null) {
            arrayList.add(Collections.singletonMap(strH.toLowerCase(Locale.ROOT), Collections.EMPTY_MAP));
        }
        return Collections.unmodifiableList(arrayList);
    }
}
