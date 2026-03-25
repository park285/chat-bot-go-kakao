package ry0;

import IZ.I;
import Sz0.t;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;
import wM.a;

/* JADX INFO: renamed from: gs.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendVBoardField.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0015B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0007R(\u0010\u001b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u001a\u0010\u0005R(\u0010\u001c\u001a\u0004\u0018\u00010\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\u0005R(\u0010%\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lgs/c;", "", "", "jsonString", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "key", "value", "", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "Lorg/json/JSONObject;", "a", "Lorg/json/JSONObject;", "jsonObject", "b", "coverImageUrl", "setFullBackgroundImageUrl", "fullBackgroundImageUrl", "profileId", "d", "g", "LwM/a;", "action", "c", "()LwM/a;", "f", "(LwM/a;)V", "profileAction", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2542c {
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JSONObject jsonObject;

    public C2542c(String str) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b((str == null || str.length() == 0) ? new JSONObject() : new JSONObject(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
        this.jsonObject = (JSONObject) (Result.g(objB) ? new JSONObject() : objB);
    }

    public final String a() {
        Object objOpt = this.jsonObject.opt("coverImageUrl");
        if (objOpt instanceof String) {
            return (String) objOpt;
        }
        return null;
    }

    public final synchronized String b() {
        String string;
        string = this.jsonObject.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final a c() {
        Object objOpt = this.jsonObject.opt("profileAction");
        String str = objOpt instanceof String ? (String) objOpt : null;
        if (str != null) {
            return I.e(str);
        }
        return null;
    }

    public final String d() {
        return this.jsonObject.optString("profileId", new String());
    }

    public final synchronized void e(String key, String value) {
        try {
            this.jsonObject.put(key, value);
        } catch (JSONException unused) {
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.e(C2542c.class, other.getClass())) {
            return false;
        }
        return t.m(this.jsonObject.toString(), ((C2542c) other).jsonObject.toString());
    }

    public final void f(a aVar) {
        e("profileAction", aVar != null ? aVar.toString() : null);
    }

    public final void g(String str) {
        e("profileId", str);
    }

    public int hashCode() {
        return Objects.hash(this.jsonObject);
    }

    public String toString() {
        return "VBoardField : " + b();
    }
}
