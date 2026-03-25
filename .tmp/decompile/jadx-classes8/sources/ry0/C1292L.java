package ry0;

import Ry0.k;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.w;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: renamed from: Xp.L, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RevisionInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0018"}, d2 = {"LXp/L;", "", "Lkotlinx/serialization/json/JsonObject;", "jsonObject", "b", "(Lkotlinx/serialization/json/JsonObject;)Lkotlinx/serialization/json/JsonObject;", "", "key", "Lkotlinx/serialization/json/JsonPrimitive;", "f", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;", "g", "(Lkotlinx/serialization/json/JsonObject;)Ljava/lang/String;", "", "e", "(Lkotlinx/serialization/json/JsonObject;)I", "other", "", "c", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/Object;)Z", "a", "Lkotlinx/serialization/json/JsonObject;", "d", "type", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class C1292L {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonObject jsonObject;

    public /* synthetic */ C1292L(JsonObject jsonObject) {
        this.jsonObject = jsonObject;
    }

    public static final /* synthetic */ C1292L a(JsonObject jsonObject) {
        return new C1292L(jsonObject);
    }

    public static JsonObject b(JsonObject jsonObject) {
        Intrinsics.j(jsonObject, "jsonObject");
        return jsonObject;
    }

    public static boolean c(JsonObject jsonObject, Object obj) {
        return (obj instanceof C1292L) && Intrinsics.e(jsonObject, ((C1292L) obj).getJsonObject());
    }

    public static final int d(JsonObject jsonObject) {
        Integer numL;
        JsonPrimitive jsonPrimitiveF = f(jsonObject, "type");
        if (jsonPrimitiveF == null || (numL = k.l(jsonPrimitiveF)) == null) {
            return 0;
        }
        return numL.intValue();
    }

    public static int e(JsonObject jsonObject) {
        return jsonObject.hashCode();
    }

    public static final JsonPrimitive f(JsonObject jsonObject, String str) {
        try {
            return k.p((JsonElement) w.k(jsonObject, str));
        } catch (IllegalArgumentException | NoSuchElementException unused) {
            return null;
        }
    }

    public static String g(JsonObject jsonObject) {
        return "RevisionInfo(jsonObject=" + jsonObject + ")";
    }

    public boolean equals(Object obj) {
        return c(this.jsonObject, obj);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ JsonObject getJsonObject() {
        return this.jsonObject;
    }

    public int hashCode() {
        return e(this.jsonObject);
    }

    public String toString() {
        return g(this.jsonObject);
    }
}
