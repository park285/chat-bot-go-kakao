package com.kakao.talk.db.model;

import Sz0.t;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kakao.talk.db.model.a, reason: from toString */
/* JADX INFO: compiled from: FriendExtField.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0001\u0017BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0017\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\n\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b\r\u0010\u001eR\u0011\u0010'\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011¨\u0006)"}, d2 = {"Lcom/kakao/talk/db/model/a;", "", "Lorg/json/JSONObject;", "jsonObject", "", "friendCount", "", "hasCoupon", "", "verificationType", "isBotRunning", "Lorg/json/JSONArray;", "tags", "isWritable", "<init>", "(Lorg/json/JSONObject;IZLjava/lang/String;ZLorg/json/JSONArray;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lorg/json/JSONObject;", "b", "I", "getFriendCount", "c", "Z", "()Z", "d", "Ljava/lang/String;", "e", "f", "Lorg/json/JSONArray;", "getTags", "()Lorg/json/JSONArray;", "g", "jSONString", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FriendExtField {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final JSONObject jsonObject;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int friendCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean hasCoupon;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String verificationType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isBotRunning;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final JSONArray tags;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isWritable;

    /* JADX INFO: renamed from: com.kakao.talk.db.model.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: FriendExtField.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/db/model/a$a;", "", "<init>", "()V", "", "jsonString", "Lcom/kakao/talk/db/model/a;", "a", "(Ljava/lang/String;)Lcom/kakao/talk/db/model/a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v11 */
        /* JADX WARN: Type inference failed for: r9v8 */
        /* JADX WARN: Type inference failed for: r9v9, types: [boolean, int] */
        public final FriendExtField a(String jsonString) {
            Object objB;
            ?? r9;
            boolean z;
            try {
                Result.Companion companion = Result.D;
                objB = Result.b((jsonString == null || jsonString.length() == 0) ? new JSONObject() : new JSONObject(jsonString));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            Result.e(objB);
            JSONObject jSONObject = new JSONObject();
            if (Result.g(objB)) {
                objB = jSONObject;
            }
            JSONObject jSONObject2 = (JSONObject) objB;
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("profileBot");
            if (jSONObjectOptJSONObject != null && t.n(jSONObjectOptJSONObject.optString("status"), "R") && jSONObjectOptJSONObject.optBoolean("is_bot_builder", false)) {
                z = true;
                r9 = 0;
            } else {
                r9 = 0;
                z = false;
            }
            int iOptInt = jSONObject2.optInt("friendsCount", r9);
            boolean zOptBoolean = jSONObject2.optBoolean("hasCoupon", r9);
            String strOptString = jSONObject2.optString("verificationType", new String());
            Intrinsics.i(strOptString, "optString(...)");
            return new FriendExtField(jSONObject2, iOptInt, zOptBoolean, strOptString, z, jSONObject2.optJSONArray("tags"), (jSONObject2.has("writable") && jSONObject2.optBoolean("writable", r9)) ? 1 : r9);
        }

        public Companion() {
        }
    }

    public FriendExtField(JSONObject jSONObject, int i2, boolean z, String str, boolean z2, JSONArray jSONArray, boolean z3) {
        Intrinsics.j(jSONObject, "jsonObject");
        Intrinsics.j(str, "verificationType");
        this.jsonObject = jSONObject;
        this.friendCount = i2;
        this.hasCoupon = z;
        this.verificationType = str;
        this.isBotRunning = z2;
        this.tags = jSONArray;
        this.isWritable = z3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getHasCoupon() {
        return this.hasCoupon;
    }

    public final String b() {
        String string = this.jsonObject.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getVerificationType() {
        return this.verificationType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FriendExtField)) {
            return false;
        }
        FriendExtField friendExtField = (FriendExtField) other;
        return Intrinsics.e(this.jsonObject, friendExtField.jsonObject) && this.friendCount == friendExtField.friendCount && this.hasCoupon == friendExtField.hasCoupon && Intrinsics.e(this.verificationType, friendExtField.verificationType) && this.isBotRunning == friendExtField.isBotRunning && Intrinsics.e(this.tags, friendExtField.tags) && this.isWritable == friendExtField.isWritable;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.jsonObject.hashCode() * 31) + Integer.hashCode(this.friendCount)) * 31) + Boolean.hashCode(this.hasCoupon)) * 31) + this.verificationType.hashCode()) * 31) + Boolean.hashCode(this.isBotRunning)) * 31;
        JSONArray jSONArray = this.tags;
        return ((iHashCode + (jSONArray == null ? 0 : jSONArray.hashCode())) * 31) + Boolean.hashCode(this.isWritable);
    }

    public String toString() {
        return "FriendExtField(jsonObject=" + this.jsonObject + ", friendCount=" + this.friendCount + ", hasCoupon=" + this.hasCoupon + ", verificationType=" + this.verificationType + ", isBotRunning=" + this.isBotRunning + ", tags=" + this.tags + ", isWritable=" + this.isWritable + ")";
    }
}
