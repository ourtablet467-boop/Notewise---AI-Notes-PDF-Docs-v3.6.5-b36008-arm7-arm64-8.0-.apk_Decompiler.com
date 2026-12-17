package da;

import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.l0;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.common.api.o;
import com.google.android.gms.tasks.TaskCompletionSource;
import la.y5;
import org.json.JSONException;
import p9.e0;
import p9.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16665b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f16666c;

    public a(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", 0);
        this.f16666c = revocationBoundService;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // da.f
    public final boolean J(int i11, Parcel parcel, Parcel parcel2) {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        String strE;
        int i12 = this.f16665b;
        Object obj = this.f16666c;
        int i13 = 1;
        int i14 = 0;
        switch (i12) {
            case 0:
                if (i11 != 1) {
                    return false;
                }
                Status status = (Status) g.a(parcel, Status.CREATOR);
                i9.g gVar = (i9.g) g.a(parcel, i9.g.CREATOR);
                g.c(parcel);
                y5.a(status, gVar, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i11 != 1) {
                    if (i11 != 2) {
                        return false;
                    }
                    M();
                    k9.i.z(revocationBoundService).B();
                    return true;
                }
                M();
                k9.b bVarA = k9.b.a(revocationBoundService);
                GoogleSignInAccount googleSignInAccountB = bVarA.b();
                GoogleSignInOptions googleSignInOptionsG = GoogleSignInOptions.f4615l;
                if (googleSignInAccountB != null) {
                    String strE2 = bVarA.e("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(strE2) && (strE = bVarA.e(k9.b.f("googleSignInOptions", strE2))) != null) {
                        try {
                            googleSignInOptionsG = GoogleSignInOptions.g(strE);
                        } catch (JSONException unused) {
                            googleSignInOptionsG = null;
                        }
                    }
                    googleSignInOptionsG = null;
                }
                GoogleSignInOptions googleSignInOptions = googleSignInOptionsG;
                e0.g(googleSignInOptions);
                j9.a aVar = new j9.a(revocationBoundService, null, h9.a.f22149a, googleSignInOptions, new com.google.android.gms.common.api.h(new vf.b(6), Looper.getMainLooper()));
                int i15 = 27;
                Context context = aVar.f4672a;
                l0 l0Var = aVar.f4680i;
                if (googleSignInAccountB == null) {
                    boolean z5 = aVar.d() == 3;
                    k9.h.f26183a.a("Signing out", new Object[0]);
                    k9.h.b(context);
                    if (z5) {
                        m mVar = new m(l0Var);
                        mVar.f(Status.f4648f);
                        basePendingResult = mVar;
                    } else {
                        k9.g gVar2 = new k9.g(l0Var, i14);
                        l0Var.a(gVar2);
                        basePendingResult = gVar2;
                    }
                    ff.f fVar = new ff.f(i15);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                    basePendingResult.a(new w(basePendingResult, taskCompletionSource, fVar));
                    taskCompletionSource.getTask();
                    return true;
                }
                boolean z11 = aVar.d() == 3;
                k9.h.f26183a.a("Revoking access", new Object[0]);
                String strE3 = k9.b.a(context).e("refreshToken");
                k9.h.b(context);
                if (!z11) {
                    k9.g gVar3 = new k9.g(l0Var, i13);
                    l0Var.a(gVar3);
                    basePendingResult2 = gVar3;
                } else if (strE3 == null) {
                    l00.a aVar2 = k9.c.f26167d;
                    Status status2 = new Status(4, null, null, null);
                    e0.a("Status code must not be SUCCESS", !status2.g());
                    o oVar = new o(status2);
                    oVar.f(status2);
                    basePendingResult2 = oVar;
                } else {
                    k9.c cVar = new k9.c(strE3);
                    new Thread(cVar).start();
                    basePendingResult2 = cVar.f26169c;
                }
                ff.f fVar2 = new ff.f(i15);
                TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                basePendingResult2.a(new w(basePendingResult2, taskCompletionSource2, fVar2));
                taskCompletionSource2.getTask();
                return true;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void M() {
        if (w9.b.d((RevocationBoundService) this.f16666c, Binder.getCallingUid())) {
            return;
        }
        int callingUid = Binder.getCallingUid();
        StringBuilder sb2 = new StringBuilder(String.valueOf(callingUid).length() + 41);
        sb2.append("Calling UID ");
        sb2.append(callingUid);
        sb2.append(" is not Google Play services.");
        throw new SecurityException(sb2.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", 0);
        this.f16666c = taskCompletionSource;
    }
}
