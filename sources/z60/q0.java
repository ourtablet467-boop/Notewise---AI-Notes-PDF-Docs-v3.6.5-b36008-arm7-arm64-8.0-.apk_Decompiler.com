package z60;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.scilab.forge.jlatexmath.ParseException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f47644f = new HashMap(300);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f47645g = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f47646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Method f47647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f47649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f47650e;

    public q0(int i11) {
        this.f47649d = false;
        this.f47646a = null;
        this.f47647b = null;
        this.f47648c = i11;
    }

    public Object a(f2 f2Var, String[] strArr) {
        try {
            return this.f47647b.invoke(this.f47646a, f2Var, strArr);
        } catch (IllegalAccessException e10) {
            StringBuilder sb2 = new StringBuilder("Problem with command ");
            sb2.append(strArr[0]);
            sb2.append(" at position ");
            sb2.append(f2Var.f47529e);
            sb2.append(":");
            sb2.append((f2Var.f47527c - f2Var.f47530f) - 1);
            sb2.append("\n");
            throw new ParseException(sb2.toString(), e10);
        } catch (IllegalArgumentException e11) {
            StringBuilder sb3 = new StringBuilder("Problem with command ");
            sb3.append(strArr[0]);
            sb3.append(" at position ");
            sb3.append(f2Var.f47529e);
            sb3.append(":");
            sb3.append((f2Var.f47527c - f2Var.f47530f) - 1);
            sb3.append("\n");
            throw new ParseException(sb3.toString(), e11);
        } catch (InvocationTargetException e12) {
            Throwable cause = e12.getCause();
            StringBuilder sb4 = new StringBuilder("Problem with command ");
            sb4.append(strArr[0]);
            sb4.append(" at position ");
            sb4.append(f2Var.f47529e);
            sb4.append(":");
            sb4.append((f2Var.f47527c - f2Var.f47530f) - 1);
            sb4.append("\n");
            sb4.append(cause.getMessage());
            throw new ParseException(sb4.toString());
        }
    }

    public q0(float f10) {
        this.f47649d = false;
        int i11 = (int) f10;
        Class<?>[] clsArr = {f2.class, String[].class};
        try {
            HashMap map = f47645g;
            Object objNewInstance = map.get("org.scilab.forge.jlatexmath.NewCommandMacro");
            if (objNewInstance == null) {
                objNewInstance = y0.class.getConstructor(null).newInstance(null);
                map.put("org.scilab.forge.jlatexmath.NewCommandMacro", objNewInstance);
            }
            this.f47646a = objNewInstance;
            this.f47647b = objNewInstance.getClass().getDeclaredMethod("executeMacro", clsArr);
            this.f47648c = i11;
        } catch (Exception e10) {
            System.err.println("Cannot load package org.scilab.forge.jlatexmath.NewCommandMacro:");
            System.err.println(e10.toString());
        }
    }
}
