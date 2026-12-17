package cj;

import com.onesignal.core.internal.http.impl.e;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface c {
    Object delete(String str, e eVar, t40.c<? super a> cVar);

    Object get(String str, e eVar, t40.c<? super a> cVar);

    Object patch(String str, JSONObject jSONObject, e eVar, t40.c<? super a> cVar);

    Object post(String str, JSONObject jSONObject, e eVar, t40.c<? super a> cVar);

    Object put(String str, JSONObject jSONObject, e eVar, t40.c<? super a> cVar);
}
