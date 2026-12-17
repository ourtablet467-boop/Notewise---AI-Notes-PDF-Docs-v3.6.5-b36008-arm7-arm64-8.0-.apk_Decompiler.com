package y5;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import w.e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f45940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f45941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f45942c;

    public a(e eVar, e eVar2, e eVar3) {
        this.f45940a = eVar;
        this.f45941b = eVar2;
        this.f45942c = eVar3;
    }

    public abstract b a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        e eVar = this.f45942c;
        Class<?> cls2 = (Class) eVar.get(name);
        if (cls2 == null) {
            cls2 = Class.forName(xt.c.e(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
            eVar.put(cls.getName(), cls2);
        }
        return cls2;
    }

    public final Method c(String str) throws NoSuchMethodException {
        e eVar = this.f45940a;
        Method declaredMethod = (Method) eVar.get(str);
        if (declaredMethod == null) {
            System.currentTimeMillis();
            declaredMethod = Class.forName(str, true, a.class.getClassLoader()).getDeclaredMethod("read", a.class);
            eVar.put(str, declaredMethod);
        }
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        e eVar = this.f45941b;
        Method declaredMethod = (Method) eVar.get(name);
        if (declaredMethod == null) {
            Class clsB = b(cls);
            System.currentTimeMillis();
            declaredMethod = clsB.getDeclaredMethod("write", cls, a.class);
            eVar.put(cls.getName(), declaredMethod);
        }
        return declaredMethod;
    }

    public abstract boolean e(int i11);

    public final int f(int i11, int i12) {
        return !e(i12) ? i11 : ((b) this).f45944e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i11) {
        if (!e(i11)) {
            return parcelable;
        }
        return ((b) this).f45944e.readParcelable(b.class.getClassLoader());
    }

    /* JADX WARN: Unreachable blocks removed: 5, instructions: 5 */
    public final c h() {
        String string = ((b) this).f45944e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (c) c(string).invoke(null, a());
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e12);
        } catch (InvocationTargetException e13) {
            if (e13.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e13.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e13);
        }
    }

    public abstract void i(int i11);

    public final void j(int i11, int i12) {
        i(i12);
        ((b) this).f45944e.writeInt(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 6, instructions: 6 */
    public final void k(c cVar) {
        if (cVar == null) {
            ((b) this).f45944e.writeString(null);
            return;
        }
        try {
            ((b) this).f45944e.writeString(b(cVar.getClass()).getName());
            b bVarA = a();
            try {
                d(cVar.getClass()).invoke(null, cVar, bVarA);
                Parcel parcel = bVarA.f45944e;
                int i11 = bVarA.f45948i;
                if (i11 >= 0) {
                    int i12 = bVarA.f45943d.get(i11);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i12);
                    parcel.writeInt(iDataPosition - i12);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e12);
            } catch (InvocationTargetException e13) {
                if (!(e13.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e13);
                }
                throw ((RuntimeException) e13.getCause());
            }
        } catch (ClassNotFoundException e14) {
            throw new RuntimeException(cVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e14);
        }
    }
}
