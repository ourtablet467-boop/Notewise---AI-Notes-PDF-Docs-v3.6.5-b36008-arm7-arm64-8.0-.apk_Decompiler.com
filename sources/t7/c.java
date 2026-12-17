package t7;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.l;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import m7.i;
import s7.q;
import s7.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f40106l = {"_data"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f40107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f40108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f40109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f40110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f40111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f40112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f40113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Class f40114i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f40115j;
    public volatile com.bumptech.glide.load.data.d k;

    public c(Context context, r rVar, r rVar2, Uri uri, int i11, int i12, i iVar, Class cls) {
        this.f40107b = context.getApplicationContext();
        this.f40108c = rVar;
        this.f40109d = rVar2;
        this.f40110e = uri;
        this.f40111f = i11;
        this.f40112g = i12;
        this.f40113h = iVar;
        this.f40114i = cls;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        return this.f40114i;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        com.bumptech.glide.load.data.d dVar = this.k;
        if (dVar != null) {
            dVar.b();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final com.bumptech.glide.load.data.d c() throws Throwable {
        q qVarB;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        Context context = this.f40107b;
        i iVar = this.f40113h;
        int i11 = this.f40112g;
        int i12 = this.f40111f;
        if (zIsExternalStorageLegacy) {
            Uri uri = this.f40110e;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, f40106l, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            qVarB = this.f40108c.b(file, i12, i11, iVar);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            int i13 = Build.VERSION.SDK_INT;
            r rVar = this.f40109d;
            Uri requireOriginal = this.f40110e;
            if (i13 < 30) {
                if (e.b.c(requireOriginal)) {
                    Iterator<String> it = requireOriginal.getPathSegments().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String next = it.next();
                            if (next == null || !next.startsWith("picker")) {
                            }
                        }
                    }
                }
                if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                    requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
                }
                qVarB = rVar.b(requireOriginal, i12, i11, iVar);
            }
            qVarB = rVar.b(requireOriginal, i12, i11, iVar);
        }
        if (qVarB != null) {
            return qVarB.f39044c;
        }
        return null;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        this.f40115j = true;
        com.bumptech.glide.load.data.d dVar = this.k;
        if (dVar != null) {
            dVar.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final int d() {
        return 1;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(l lVar, com.bumptech.glide.load.data.c cVar) throws Throwable {
        try {
            com.bumptech.glide.load.data.d dVarC = c();
            if (dVarC == null) {
                cVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f40110e));
            } else {
                this.k = dVarC;
                if (this.f40115j) {
                    cancel();
                } else {
                    dVarC.e(lVar, cVar);
                }
            }
        } catch (FileNotFoundException e10) {
            cVar.c(e10);
        }
    }
}
