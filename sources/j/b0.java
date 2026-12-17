package j;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f24225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Method f24227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f24228e;

    public b0(View view, String str) {
        this.f24225b = view;
        this.f24226c = str;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f24227d != null) {
            break;
        }
        View view2 = this.f24225b;
        Context context = view2.getContext();
        while (true) {
            Context context2 = context;
            String str2 = this.f24226c;
            if (context2 == null) {
                int id2 = view2.getId();
                if (id2 == -1) {
                    str = "";
                } else {
                    str = " with id '" + view2.getContext().getResources().getResourceEntryName(id2) + "'";
                }
                StringBuilder sbO = df.f.o("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                sbO.append(view2.getClass());
                sbO.append(str);
                throw new IllegalStateException(sbO.toString());
            }
            try {
                if (!context2.isRestricted() && (method = context2.getClass().getMethod(str2, View.class)) != null) {
                    this.f24227d = method;
                    this.f24228e = context2;
                    break;
                }
            } catch (NoSuchMethodException unused) {
            }
            context = context2 instanceof ContextWrapper ? ((ContextWrapper) context2).getBaseContext() : null;
        }
        try {
            this.f24227d.invoke(this.f24228e, view);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e10);
        } catch (InvocationTargetException e11) {
            throw new IllegalStateException("Could not execute method for android:onClick", e11);
        }
    }
}
