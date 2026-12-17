package b00;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import b8.n;
import com.yygg.note.app.NoteApplication;
import la.j6;
import oa.ja;
import oa.wd;
import s1.c0;
import s1.e0;
import t2.s;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements d00.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2056b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2057c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile d00.a f2058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2059e;

    public f(s sVar) {
        this.f2059e = sVar;
    }

    public static final Context d(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    public vm.f a() {
        c0 c0Var = (c0) this.f2059e;
        e0 e0Var = c0Var.f38613w;
        if ((e0Var == null ? null : e0Var.f38644f) == null) {
            throw new NullPointerException("Hilt Fragments must be attached before creating the component.");
        }
        j6.a((e0Var == null ? null : e0Var.f38644f) instanceof d00.b, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", (e0Var == null ? null : e0Var.f38644f).getClass());
        e0 e0Var2 = c0Var.f38613w;
        vm.b bVar = (vm.b) ((g) ja.a(g.class, e0Var2 != null ? e0Var2.f38644f : null));
        return new vm.f(bVar.f43270a, bVar.f43271b, bVar.f43272c);
    }

    @Override // d00.b
    public final Object b() {
        switch (this.f2056b) {
            case 0:
                if (((vm.h) this.f2058d) == null) {
                    synchronized (this.f2057c) {
                        try {
                            if (((vm.h) this.f2058d) == null) {
                                this.f2058d = new vm.h(new n((NoteApplication) ((s) this.f2059e).f39673c));
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return (vm.h) this.f2058d;
            case 1:
                if (((vm.f) this.f2058d) == null) {
                    synchronized (this.f2057c) {
                        try {
                            if (((vm.f) this.f2058d) == null) {
                                this.f2058d = a();
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                }
                return (vm.f) this.f2058d;
            default:
                if (((vm.i) this.f2058d) == null) {
                    synchronized (this.f2057c) {
                        try {
                            if (((vm.i) this.f2058d) == null) {
                                this.f2058d = c();
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                        break;
                    }
                }
                return (vm.i) this.f2058d;
        }
    }

    public vm.i c() {
        View view = (View) this.f2059e;
        Context context = view.getContext();
        while ((context instanceof ContextWrapper) && !d00.b.class.isInstance(context)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        Application applicationA = wd.a(context.getApplicationContext());
        Object obj = context;
        if (context == applicationA) {
            j6.a(false, "%s, Hilt view cannot be created using the application context. Use a Hilt Fragment or Activity context.", view.getClass());
            obj = null;
        }
        if (obj instanceof d00.b) {
            vm.b bVar = (vm.b) ((i) ja.a(i.class, (d00.b) obj));
            vm.h hVar = bVar.f43270a;
            vm.d dVar = bVar.f43271b;
            view.getClass();
            return new vm.i(hVar, dVar);
        }
        throw new IllegalStateException(view.getClass() + ", Hilt view must be attached to an @AndroidEntryPoint Fragment or Activity.");
    }

    public f(c0 c0Var) {
        this.f2059e = c0Var;
    }

    public f(View view) {
        this.f2059e = view;
    }
}
