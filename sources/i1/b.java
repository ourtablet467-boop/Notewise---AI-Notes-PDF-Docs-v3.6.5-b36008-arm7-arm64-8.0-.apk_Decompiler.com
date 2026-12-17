package i1;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.q;
import com.onesignal.inAppMessages.internal.prompt.impl.zGo.sFYok;
import j1.h;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import na.rc;
import na.sc;
import o40.l;
import p40.p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f22873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f22874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f22875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f22877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set f22878f;

    public b(Context context, String sharedPreferencesName, Set keysToMigrate, q shouldRunMigration, h migrate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesName, "sharedPreferencesName");
        Intrinsics.checkNotNullParameter(keysToMigrate, "keysToMigrate");
        Intrinsics.checkNotNullParameter(shouldRunMigration, "shouldRunMigration");
        Intrinsics.checkNotNullParameter(migrate, "migrate");
        a60.b bVar = new a60.b(4, sharedPreferencesName, (Object) context);
        this.f22873a = shouldRunMigration;
        this.f22874b = migrate;
        this.f22875c = context;
        this.f22876d = sharedPreferencesName;
        this.f22877e = rc.b(bVar);
        this.f22878f = keysToMigrate == c.f22879a ? null : p.W(keysToMigrate);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Object obj, v40.c cVar) throws Throwable {
        a aVar;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i11 = aVar.f22872d;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f22872d = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        Object objInvoke = aVar.f22870b;
        u40.a aVar2 = u40.a.f40975b;
        int i12 = aVar.f22872d;
        boolean z5 = true;
        if (i12 == 0) {
            sc.b(objInvoke);
            aVar.f22872d = 1;
            objInvoke = this.f22873a.invoke(obj, aVar);
            if (objInvoke == aVar2) {
                return aVar2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Boolean.FALSE;
        }
        l lVar = this.f22877e;
        Set set = this.f22878f;
        if (set != null) {
            SharedPreferences sharedPreferences = (SharedPreferences) lVar.getValue();
            if (!set.isEmpty()) {
                Iterator it = set.iterator();
                do {
                    if (!it.hasNext()) {
                        z5 = false;
                        break;
                    }
                } while (!sharedPreferences.contains((String) it.next()));
            } else {
                z5 = false;
                break;
            }
        } else {
            Map<String, ?> all = ((SharedPreferences) lVar.getValue()).getAll();
            Intrinsics.checkNotNullExpressionValue(all, sFYok.lQibZVR);
            if (all.isEmpty()) {
                z5 = false;
                break;
            }
        }
        return Boolean.valueOf(z5);
    }
}
