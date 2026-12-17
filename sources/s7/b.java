package s7;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import com.huawei.hms.network.embedded.c4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f39002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f39003c;

    public /* synthetic */ b(int i11, Object obj, Object obj2) {
        this.f39001a = i11;
        this.f39003c = obj;
        this.f39002b = obj2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // s7.r
    public final boolean a(Object obj) {
        switch (this.f39001a) {
            case 0:
                Uri uri = (Uri) obj;
                boolean z5 = false;
                if ("file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0))) {
                    z5 = true;
                }
                return z5;
            case 1:
                break;
            case 2:
                ArrayList arrayList = (ArrayList) this.f39003c;
                int size = arrayList.size();
                boolean z11 = false;
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    if (((r) obj2).a(obj)) {
                        z11 = true;
                        break;
                    }
                }
                return z11;
            case 3:
                break;
            default:
                Uri uri2 = (Uri) obj;
                return "android.resource".equals(uri2.getScheme()) && ((Context) this.f39003c).getPackageName().equals(uri2.getAuthority());
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, s7.a] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, s7.f] */
    @Override // s7.r
    public final q b(Object obj, int i11, int i12, m7.i iVar) {
        q qVarB;
        Uri uri;
        switch (this.f39001a) {
            case 0:
                Uri uri2 = (Uri) obj;
                return new q(new h8.d(uri2), this.f39002b.z((AssetManager) this.f39003c, uri2.toString().substring(22)));
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) iVar.c(x7.f.f45104b);
                return new q(new h8.d(num), new e(theme, theme != null ? theme.getResources() : ((Context) this.f39003c).getResources(), this.f39002b, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) this.f39003c;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                q qVar = null;
                m7.e eVar = null;
                for (int i13 = 0; i13 < size; i13++) {
                    r rVar = (r) arrayList.get(i13);
                    if (rVar.a(obj) && (qVarB = rVar.b(obj, i11, i12, iVar)) != null) {
                        eVar = qVarB.f39042a;
                        arrayList2.add(qVarB.f39044c);
                    }
                }
                if (!arrayList2.isEmpty() && eVar != null) {
                    qVar = new q(eVar, new v(arrayList2, (u0.c) this.f39002b));
                }
                return qVar;
            case 3:
                Integer num2 = (Integer) obj;
                try {
                    uri = Uri.parse("android.resource://" + ((Resources) this.f39002b).getResourcePackageName(num2.intValue()) + c4.f11942n + num2);
                    break;
                } catch (Resources.NotFoundException unused) {
                    Log.isLoggable("ResourceLoader", 5);
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((r) this.f39003c).b(uri, i11, i12, iVar);
            default:
                Uri uri3 = (Uri) obj;
                r rVar2 = (r) this.f39002b;
                List<String> pathSegments = uri3.getPathSegments();
                q qVarB2 = null;
                if (pathSegments.size() == 1) {
                    try {
                        int i14 = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (i14 != 0) {
                            qVarB2 = rVar2.b(Integer.valueOf(i14), i11, i12, iVar);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            uri3.toString();
                        }
                        return qVarB2;
                    } catch (NumberFormatException unused2) {
                        if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Objects.toString(uri3);
                            return qVarB2;
                        }
                    }
                } else if (pathSegments.size() == 2) {
                    List<String> pathSegments2 = uri3.getPathSegments();
                    String str = pathSegments2.get(0);
                    String str2 = pathSegments2.get(1);
                    Context context = (Context) this.f39003c;
                    int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
                    if (identifier != 0) {
                        return rVar2.b(Integer.valueOf(identifier), i11, i12, iVar);
                    }
                    if (Log.isLoggable("ResourceUriLoader", 5)) {
                        uri3.toString();
                        return null;
                    }
                } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                    uri3.toString();
                }
                return qVarB2;
        }
    }

    public String toString() {
        switch (this.f39001a) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.f39003c).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public b(Resources resources, r rVar) {
        this.f39001a = 3;
        this.f39002b = resources;
        this.f39003c = rVar;
    }

    public b(Context context, f fVar) {
        this.f39001a = 1;
        this.f39003c = context.getApplicationContext();
        this.f39002b = fVar;
    }

    public b(Context context, r rVar) {
        this.f39001a = 4;
        this.f39003c = context.getApplicationContext();
        this.f39002b = rVar;
    }
}
