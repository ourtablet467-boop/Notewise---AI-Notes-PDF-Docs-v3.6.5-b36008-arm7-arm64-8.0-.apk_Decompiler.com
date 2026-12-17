package yd;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pm.a f46228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f46229b;

    public j(pm.a aVar, ee.d dVar) {
        this.f46228a = aVar;
        this.f46229b = new i(dVar);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String a(String str) {
        i iVar = this.f46229b;
        synchronized (iVar) {
            try {
                if (Objects.equals(iVar.f46226b, str)) {
                    return iVar.f46227c;
                }
                ee.d dVar = iVar.f46225a;
                ee.a aVar = i.f46223d;
                File file = new File((File) dVar.f18073e, str);
                file.mkdirs();
                List listI = ee.d.i(file.listFiles(aVar));
                return listI.isEmpty() ? null : ((File) Collections.min(listI, i.f46224e)).getName().substring(4);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(String str) {
        i iVar = this.f46229b;
        synchronized (iVar) {
            try {
                if (!Objects.equals(iVar.f46226b, str)) {
                    ee.d dVar = iVar.f46225a;
                    String str2 = iVar.f46227c;
                    if (str != null && str2 != null) {
                        try {
                            dVar.d(str, "aqs.".concat(str2)).createNewFile();
                        } catch (IOException unused) {
                        }
                    }
                    iVar.f46226b = str;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
