package hb;

import android.view.View;
import io.realm.RealmFieldType;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import v0.f1;
import v0.s1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f22193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f22194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f22195e;

    public h(String str, int i11) {
        this.f22191a = 0;
        this.f22192b = 0;
        this.f22193c = str;
        this.f22194d = new long[i11];
        this.f22195e = new long[0];
    }

    public void a(String str, RealmFieldType realmFieldType, boolean z5, boolean z11, boolean z12) {
        long jNativeCreatePersistedProperty = Property.nativeCreatePersistedProperty(str, "", Property.a(realmFieldType, z12), z5, z11);
        long[] jArr = (long[]) this.f22194d;
        int i11 = this.f22191a;
        jArr[i11] = jNativeCreatePersistedProperty;
        this.f22191a = i11 + 1;
    }

    public void b(String str, RealmFieldType realmFieldType) {
        long jNativeCreatePersistedProperty = Property.nativeCreatePersistedProperty(str, "", Property.a(realmFieldType, false), false, false);
        long[] jArr = (long[]) this.f22194d;
        int i11 = this.f22191a;
        jArr[i11] = jNativeCreatePersistedProperty;
        this.f22191a = i11 + 1;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public OsObjectSchemaInfo c() {
        if (this.f22191a == -1 || this.f22192b == -1) {
            throw new IllegalStateException("'OsObjectSchemaInfo.build()' has been called before on this object.");
        }
        OsObjectSchemaInfo osObjectSchemaInfo = new OsObjectSchemaInfo((String) this.f22193c);
        OsObjectSchemaInfo.nativeAddProperties(osObjectSchemaInfo.f23691b, (long[]) this.f22194d, (long[]) this.f22195e);
        this.f22191a = -1;
        this.f22192b = -1;
        return osObjectSchemaInfo;
    }

    public void d(s1 s1Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f1 f1Var = (f1) it.next();
            if ((f1Var.f41819a.c() & 8) != 0) {
                ((View) this.f22194d).setTranslationY(bb.a.c(this.f22192b, f1Var.f41819a.b(), 0));
                break;
            }
        }
    }

    public h() {
        this.f22191a = 1;
        this.f22192b = -1;
        this.f22194d = new ArrayList();
        this.f22195e = new ArrayList();
    }

    public h(h hVar) {
        this.f22191a = 1;
        this.f22192b = -1;
        this.f22192b = hVar.f22192b;
        this.f22193c = (Boolean) hVar.f22193c;
        this.f22194d = new ArrayList((ArrayList) hVar.f22194d);
        this.f22195e = new ArrayList((ArrayList) hVar.f22195e);
        this.f22191a = hVar.f22191a;
    }

    public h(View view) {
        this.f22195e = new int[2];
        this.f22194d = view;
    }
}
